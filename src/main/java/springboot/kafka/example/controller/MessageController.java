package springboot.kafka.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.kafka.example.model.Order;
import springboot.kafka.example.service.producer.KafkaProducer;
import springboot.kafka.example.service.producer.KafkaJsonProducer;

@RestController
@RequestMapping("/api/v1/kafka")
public class MessageController {


    private final KafkaJsonProducer kafkaJsonProducer;
    private final KafkaProducer kafkaProducer;

    public MessageController(KafkaProducer kafkaProducer, KafkaJsonProducer kafkaJsonProducer) {
        this.kafkaProducer = kafkaProducer;
        this.kafkaJsonProducer = kafkaJsonProducer;
    }

   //http:localhost:8080/api/v1/kafka/publish?message=hello Kafka
    @GetMapping("/publish")
    private void publish(@RequestParam("message") String message) {
       kafkaProducer.sendMessage(message);
    }

    //http:localhost:8080/api/v1/kafka/publish?message=hello Kafka
    @GetMapping("/order")
    private ResponseEntity<String> order(@RequestBody Order order) {
        kafkaJsonProducer.sendMessage(order);
        return ResponseEntity.ok("order successfully sent");
    }

}
