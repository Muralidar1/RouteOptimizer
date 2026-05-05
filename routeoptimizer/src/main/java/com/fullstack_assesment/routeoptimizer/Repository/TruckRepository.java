package com.fullstack_assesment.routeoptimizer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack_assesment.routeoptimizer.Entity.Truck;

public interface TruckRepository extends JpaRepository<Truck, Long> {
}
