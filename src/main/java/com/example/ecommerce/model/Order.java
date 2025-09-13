package com.example.ecommerce.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Getter
@Entity
@Table(name="orders")
@Data
public class Order {

    // Getters & Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable=false)
    private String product;

    @Column(nullable=false)
    private int quantity;

    @Column(nullable = false)
    private String status; // values: pending/shipped

    // Constructors
    public Order(){}

    public Order(String customerName, String product, int quantity, String status){
        this.customerName=customerName;
        this.product=product;
        this.quantity=quantity;
        this.status=status;
    }


}
