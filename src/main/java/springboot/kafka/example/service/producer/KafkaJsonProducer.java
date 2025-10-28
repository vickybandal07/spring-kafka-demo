package springboot.kafka.example.service.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import springboot.kafka.example.model.Order;

@Service
public class KafkaJsonProducer {

    private static final Logger  LOGGER = LoggerFactory.getLogger(KafkaJsonProducer.class);
    public KafkaTemplate<String, Order> kafkaTemplate;

    @Value("${spring.kafka.consumer.topic}")
    String topic;

    public KafkaJsonProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Order order) {
        LOGGER.info(String.format("Send message to kafka: %s", order));
        kafkaTemplate.send("kafka-test",order);
    }

}
