package com.camara.exchangerateproxy.Controller;
import com.camara.exchangerateproxy.Kafka.KafkaProducerService;
import com.camara.exchangerateproxy.Service.ExchangeRateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ExchangeController {

    private final ExchangeRateService service;
    private final KafkaProducerService producer;

    public ExchangeController(ExchangeRateService service, KafkaProducerService producer) {
        this.service = service;
        this.producer = producer;
    }

    @GetMapping("/rates")
    public String rates() {
        String data = service.getRates();
        producer.send(data);
        return data;
    }
}