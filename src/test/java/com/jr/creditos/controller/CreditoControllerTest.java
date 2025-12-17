package com.jr.creditos.controller;

import com.jr.creditos.service.CreditoServicePort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CreditoController.class)
class CreditoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CreditoServicePort creditoService;

    @Test
    void deveRetornarStatus200AoConsultarPorNfse() throws Exception {
        when(creditoService.buscarPorNumeroNfse("7891011"))
                .thenReturn(java.util.List.of());

        mockMvc.perform(get("/api/creditos/7891011"))
                .andExpect(status().isOk());
    }
}
