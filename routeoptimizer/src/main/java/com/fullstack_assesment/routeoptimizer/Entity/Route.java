package com.fullstack_assesment.routeoptimizer.Entity;

import jakarta.persistence.*;
import java.util.*;
import java.time.LocalDateTime;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long routeId;

    public LocalDateTime createdTime = LocalDateTime.now();

    public double traffic;

    @OneToMany(mappedBy = "route")
    public List<Bin> bins;

    
}

