package com.fullstack_assesment.routeoptimizer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack_assesment.routeoptimizer.Entity.Bin;

import java.util.List;

public interface BinRepository extends JpaRepository<Bin, Long> {

    // optional (you can use later instead of filtering manually)
    List<Bin> findByRoute_RouteId(Long routeId);
}
