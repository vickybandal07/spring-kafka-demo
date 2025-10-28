package springboot.kafka.example.model;

import lombok.Data;

//@Data
public class Order {

    private Long id;

    private Long customeId;

    private String productName;

    private Long productId;

    private int productCount;

    private double productPrice;

    private String status;

    private String source;
}
