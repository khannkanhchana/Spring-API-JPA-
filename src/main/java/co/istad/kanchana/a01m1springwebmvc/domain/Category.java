package co.istad.kanchana.a01m1springwebmvc.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

// 1. Make class to be POJO(Plain Old Java Object)
@Getter
@Setter
@NoArgsConstructor


// 2 Make class to be JPA Entity
@Entity
@Table(name = "categories")
public class Category {
    @Id
    // use private provide lombok(Getter/Setter)
    private String id;
    @Column(length = 50,unique = true, nullable = false)
    private String name;

    @OneToMany(mappedBy = "category")
    List<Product> products;

//    @OneToMany(mappedBy = "order")
//    private List<OrderLine> orderLines;


}
