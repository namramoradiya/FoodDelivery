package com.foodDelivery.entity;

import com.foodDelivery.entity.MenuItem;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String city;
    private String cuisineType;
    private Double rating;

    @OneToMany(mappedBy = "restaurant",cascade = CascadeType.ALL)
    private List<MenuItem> menuItems;

    @ManyToOne
    @JoinColumn(name="owner_id")
    private User owner;
}
