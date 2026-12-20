package com.example.armitagethird.geladeira.service;

import com.example.armitagethird.geladeira.dto.FoodCreateRequest;
import com.example.armitagethird.geladeira.dto.FoodResponse;
import com.example.armitagethird.geladeira.dto.FoodUpdateRequest;
import com.example.armitagethird.geladeira.model.Food;
import com.example.armitagethird.geladeira.repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FoodServiceTest {

    private static final LocalDateTime DIA_10 = LocalDateTime.of(2026, 9, 10, 0, 0);

    @Mock
    FoodRepository foodRepository;

    @InjectMocks
    FoodService foodService;

    @Test
    void saveCriaUmAlimentoNovoQuandoONomeNaoExiste() {
        when(foodRepository.findByNameIgnoreCase("Leite")).thenReturn(Optional.empty());
        when(foodRepository.save(any(Food.class))).thenAnswer(chamada -> chamada.getArgument(0));

        FoodResponse resposta = foodService.save(new FoodCreateRequest("Leite", DIA_10, 2));

        assertEquals("Leite", resposta.name());
        assertEquals(2, resposta.quantity());
    }

    @Test
    void saveSomaAoAlimentoExistenteEmVezDeDuplicar() {
        Food existente = new Food("Leite", DIA_10, 2);
        when(foodRepository.findByNameIgnoreCase("leite")).thenReturn(Optional.of(existente));
        when(foodRepository.save(existente)).thenReturn(existente);

        FoodResponse resposta = foodService.save(new FoodCreateRequest("leite", null, 3));

        assertEquals(5, resposta.quantity());
        assertEquals("Leite", resposta.name());
    }

    @Test
    void findByIdLancaFoodNotFoundQuandoNaoExiste() {
        when(foodRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FoodNotFoundException.class, () -> foodService.findById(99L));
    }

    @Test
    void updateTrocaNomeValidadeEQuantidade() {
        Food leite = alimentoComId(1L, "Leite", DIA_10, 2);
        when(foodRepository.findById(1L)).thenReturn(Optional.of(leite));
        when(foodRepository.findByNameIgnoreCase("Leite desnatado")).thenReturn(Optional.empty());
        when(foodRepository.save(leite)).thenReturn(leite);

        FoodResponse resposta = foodService.update(1L, new FoodUpdateRequest("Leite desnatado", null, 0));

        assertEquals("Leite desnatado", resposta.name());
        assertEquals(0, resposta.quantity());
        assertEquals(null, resposta.expirationDate());
    }

    @Test
    void updatePermiteMudarSoAsMaiusculasDoProprioNome() {
        Food leite = alimentoComId(1L, "leite", DIA_10, 2);
        when(foodRepository.findById(1L)).thenReturn(Optional.of(leite));
        when(foodRepository.findByNameIgnoreCase("Leite")).thenReturn(Optional.of(leite));
        when(foodRepository.save(leite)).thenReturn(leite);

        FoodResponse resposta = foodService.update(1L, new FoodUpdateRequest("Leite", DIA_10, 2));

        assertEquals("Leite", resposta.name());
    }

    @Test
    void updateLancaConflitoQuandoOutroAlimentoJaUsaONome() {
        Food leite = alimentoComId(1L, "Leite", DIA_10, 2);
        Food queijo = alimentoComId(2L, "Queijo", DIA_10, 1);
        when(foodRepository.findById(1L)).thenReturn(Optional.of(leite));
        when(foodRepository.findByNameIgnoreCase("queijo")).thenReturn(Optional.of(queijo));

        assertThrows(FoodNameConflictException.class,
                () -> foodService.update(1L, new FoodUpdateRequest("queijo", DIA_10, 2)));
        verify(foodRepository, never()).save(any());
    }

    @Test
    void updateLancaFoodNotFoundQuandoNaoExiste() {
        when(foodRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FoodNotFoundException.class,
                () -> foodService.update(99L, new FoodUpdateRequest("Leite", null, 1)));
    }

    @Test
    void deleteLancaFoodNotFoundENaoApagaQuandoNaoExiste() {
        when(foodRepository.existsById(99L)).thenReturn(false);

        assertThrows(FoodNotFoundException.class, () -> foodService.delete(99L));
        verify(foodRepository, never()).deleteById(any());
    }

    /** O id é gerado pelo banco e não tem setter; no teste unitário ele é preenchido por reflexão. */
    private static Food alimentoComId(Long id, String name, LocalDateTime expirationDate, int quantity) {
        Food food = new Food(name, expirationDate, quantity);
        ReflectionTestUtils.setField(food, "id", id);
        return food;
    }
}
