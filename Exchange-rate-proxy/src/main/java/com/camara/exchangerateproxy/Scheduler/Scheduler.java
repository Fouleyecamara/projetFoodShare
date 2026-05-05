package com.camara.exchangerateproxy.Scheduler;

import com.camara.exchangerateproxy.Kafka.KafkaProducerService;
import com.camara.exchangerateproxy.Service.ExchangeRateService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class Scheduler {

    private final ExchangeRateService service;
    private final KafkaProducerService producer;

    public Scheduler(ExchangeRateService service, KafkaProducerService producer) {
        this.service = service;
        this.producer = producer;
    }

    @Scheduled(fixedRate = 60000)
    public void run() {
        String data = service.getRates();
        producer.send(data);
    }
}