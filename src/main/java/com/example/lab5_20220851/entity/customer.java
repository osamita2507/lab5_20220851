package com.example.lab5_20220851.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class customer {

    @Id
    @Column(name = "id")
    private Integer customerId;

    @Column(name = "name")
    private String customerName;

    @Column(name = "document")
    private String document;

    @Column(name = "document_type")
    private String document_type;

}