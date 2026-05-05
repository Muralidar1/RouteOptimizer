package com.fullstack_assesment.routeoptimizer.Entity;

import jakarta.persistence.*;
import java.util.List;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long truckId;

    public double capacity;
    public double currentLoad;

    public String coordinates;

    @OneToMany(mappedBy = "truck")
    public List<Bin> bins;
}