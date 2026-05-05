package com.fullstack_assesment.routeoptimizer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack_assesment.routeoptimizer.Entity.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {
}
