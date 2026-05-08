package com.example.lab5_20220851.entity;
import com.example.lab5_20220851.entity.customer;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "invoice")
public class invoice {

    @Id
    @Column(name = "id")
    private Integer invoiceId;

    @Column(name = "type")
    private String type;

    @Column(name = "date")
    private Integer date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private customer customerId;

}
