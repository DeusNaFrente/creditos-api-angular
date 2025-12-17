package com.jr.creditos.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class ConsultaCreditoProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;

     public ConsultaCreditoProducer(KafkaTemplate<String, String> kafkaTemplate,
                                   @Value("${kafka.topic.consultas}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void enviarEvento(String mensagem) {
        kafkaTemplate.send(topic, mensagem);
    }
}
