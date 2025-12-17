package com.jr.creditos.service;

import com.jr.creditos.entity.Credito;
import com.jr.creditos.repository.CreditoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreditoServiceImplTest {

    @Mock
    private CreditoRepository creditoRepository;

    @InjectMocks
    private CreditoServiceImpl creditoService;

    @Test
    void deveBuscarCreditosPorNumeroNfse() {
        Credito credito = new Credito();
        credito.setNumeroNfse("7891011");

        when(creditoRepository.findByNumeroNfse("7891011"))
                .thenReturn(List.of(credito));

        List<Credito> resultado = creditoService.buscarPorNumeroNfse("7891011");

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNumeroNfse()).isEqualTo("7891011");
    }
}
