package com.jr.creditos.controller;

import com.jr.creditos.entity.Credito;
import com.jr.creditos.service.CreditoServicePort;
import com.jr.creditos.messaging.ConsultaCreditoProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditos")
public class CreditoController {

    private final CreditoServicePort creditoService;

    @Autowired
    private ConsultaCreditoProducer creditoProducer; // injeta automaticamente

    public CreditoController(CreditoServicePort creditoService) {
        this.creditoService = creditoService;
    }

    /**
     * GET /api/creditos/{numeroNfse}
     */
    @GetMapping("/{numeroNfse}")
    public List<Credito> buscarPorNumeroNfse(@PathVariable String numeroNfse) {
        List<Credito> creditos = creditoService.buscarPorNumeroNfse(numeroNfse);

        //Envia evento para o Kafka
        creditoProducer.enviarEvento("Consulta realizada por NFS-e: " + numeroNfse);

        if (creditos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body(Collections.singletonMap("mensagem", "Nenhum crédito encontrado para essa NFS-e."));
        }

        return ResponseEntity.ok(creditos);
    }

    /**
     * GET /api/creditos/credito/{numeroCredito}
     */
    @GetMapping("/credito/{numeroCredito}")
    public List<Credito> buscarPorNumeroCredito(@PathVariable String numeroCredito) {
        List<Credito> creditos = creditoService.buscarPorNumeroCredito(numeroCredito);

        //Envia evento para o Kafka
        creditoProducer.enviarEvento("Consulta realizada por número de crédito: " + numeroCredito);

         if (creditos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body(Collections.singletonMap("mensagem", "Nenhum crédito encontrado com esse número."));
        }

        return ResponseEntity.ok(creditos);
    }
}
