package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.dto.FoodResponse;
import com.example.armitagethird.geladeira.service.FoodNameConflictException;
import com.example.armitagethird.geladeira.service.FoodNotFoundException;
import com.example.armitagethird.geladeira.service.FoodService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FoodController.class)
class FoodControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    FoodService foodService;

    @Test
    void postSemNomeDevolve400ENaoChamaOService() throws Exception {
        mockMvc.perform(post("/food")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"quantity": 1}
                                """))
                .andExpect(status().isBadRequest());

        verify(foodService, never()).save(any());
    }

    @Test
    void postInvalidoDevolveOErroNoFormatoProblemDetail() throws Exception {
        mockMvc.perform(post("/food")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"quantity": 1}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
    }

    @Test
    void getPorIdDevolveOAlimento() throws Exception {
        when(foodService.findById(1L)).thenReturn(new FoodResponse(1L, "Leite", null, 2));

        mockMvc.perform(get("/food/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Leite"));
    }

    @Test
    void getPorIdInexistenteDevolve404ComProblemDetail() throws Exception {
        when(foodService.findById(99L)).thenThrow(new FoodNotFoundException(99L));

        mockMvc.perform(get("/food/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.detail").value("Alimento 99 não encontrado"));
    }

    @Test
    void putValidoDevolveOAlimentoAtualizado() throws Exception {
        when(foodService.update(eq(1L), any())).thenReturn(new FoodResponse(1L, "Leite", null, 0));

        mockMvc.perform(put("/food/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Leite", "quantity": 0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantity").value(0));
    }

    @Test
    void putComQuantidadeNegativaDevolve400() throws Exception {
        mockMvc.perform(put("/food/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Leite", "quantity": -1}
                                """))
                .andExpect(status().isBadRequest());

        verify(foodService, never()).update(any(), any());
    }

    @Test
    void putComNomeDeOutroAlimentoDevolve409() throws Exception {
        when(foodService.update(eq(1L), any())).thenThrow(new FoodNameConflictException("Queijo"));

        mockMvc.perform(put("/food/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Queijo", "quantity": 1}
                                """))
                .andExpect(status().isConflict())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
    }

    @Test
    void violacaoDeRestricaoDoBancoDevolve409() throws Exception {
        when(foodService.save(any())).thenThrow(new DataIntegrityViolationException("ux_food_table_name_lower"));

        mockMvc.perform(post("/food")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Leite", "quantity": 1}
                                """))
                .andExpect(status().isConflict())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
    }

    @Test
    void deleteDevolve204() throws Exception {
        mockMvc.perform(delete("/food/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteInexistenteDevolve404() throws Exception {
        doThrow(new FoodNotFoundException(99L)).when(foodService).delete(99L);

        mockMvc.perform(delete("/food/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void postComQuantidadeZeroDevolve400ENaoChamaOService() throws Exception {
        mockMvc.perform(post("/food")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Leite", "quantity": 0}
                                """))
                .andExpect(status().isBadRequest());

        verify(foodService, never()).save(any());
    }
}
