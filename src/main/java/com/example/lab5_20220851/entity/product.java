package com.example.lab5_20220851.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "product")
public class product {

    @Id
    @Column(name = "id")
    private Integer productId;

    @Column(name = "name")
    private Integer productName;

    @Column(name = "price")
    private Integer price;

    @Column(name = "stock")
    private Integer stock;

}