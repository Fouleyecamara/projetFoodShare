package com.camara.exchangerateproxy.Kafka;
import com.camara.exchangerateproxy.Service.ElasticsearchService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final ElasticsearchService elasticsearchService;

    public KafkaConsumerService(ElasticsearchService elasticsearchService) {
        this.elasticsearchService = elasticsearchService;
    }

    @KafkaListener(topics = "exchange-rate", groupId = "group_id")
    public void consume(String message) {
        System.out.println("🔥 RECEIVED: " + message);
        elasticsearchService.save(message);
    }
}