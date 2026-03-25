package co.istad.kanchana.a01m1springwebmvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name= "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Instant orderAt;

    @Column(nullable = false, length = 150)
    private String orderBy;

    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines;



}
