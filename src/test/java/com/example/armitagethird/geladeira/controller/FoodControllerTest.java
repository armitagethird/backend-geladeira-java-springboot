package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.service.FoodService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
