package com.fullstack_assesment.routeoptimizer.Entity;


import jakarta.persistence.*;

@Entity
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long zoneId;

    @OneToOne
    @JoinColumn(name = "truck_id")
    private Truck truck;
}