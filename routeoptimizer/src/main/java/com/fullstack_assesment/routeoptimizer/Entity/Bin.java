package com.fullstack_assesment.routeoptimizer.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
public class Bin {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long binId;

    public int priority;

    public double fillLevel;

    public double capacity;

    public String coordinates;

    public LocalDateTime lastCollection;

    public Integer sequence;

    @ManyToOne
    @JoinColumn(name = "route_id")
    public Route route;

    @ManyToOne
    @JoinColumn(name = "truck_id")
    public Truck truck;
}

