package com.jr.creditos.service;

import com.jr.creditos.entity.Credito;
import java.util.List;

public interface CreditoServicePort {

    List<Credito> buscarPorNumeroNfse(String numeroNfse);

    List<Credito> buscarPorNumeroCredito(String numeroCredito);
	
}
