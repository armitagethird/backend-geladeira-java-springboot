package com.example.armitagethird.geladeira.repository;

import com.example.armitagethird.geladeira.TestcontainersConfiguration;
import com.example.armitagethird.geladeira.model.Food;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
class FoodRepositoryTest {

    @Autowired
    FoodRepository foodRepository;

    @Test
    void findByNameIgnoreCaseAchaSemDiferenciarMaiusculas() {
        foodRepository.saveAndFlush(new Food("Leite", null, 1));

        assertTrue(foodRepository.findByNameIgnoreCase("LEITE").isPresent());
    }

    @Test
    void oBancoRecusaDoisAlimentosComOMesmoNomeEmMaiusculasDiferentes() {
        foodRepository.saveAndFlush(new Food("Leite", null, 1));

        assertThrows(DataIntegrityViolationException.class,
                () -> foodRepository.saveAndFlush(new Food("leite", null, 1)));
    }

    @Test
    void oBancoRecusaQuantidadeNegativa() {
        assertThrows(DataIntegrityViolationException.class,
                () -> foodRepository.saveAndFlush(new Food("Queijo", null, -1)));
    }
}
