package com.fullstack_assesment.routeoptimizer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fullstack_assesment.routeoptimizer.Entity.Truck;
import com.fullstack_assesment.routeoptimizer.Repository.TruckRepository;

@RestController
@RequestMapping("/truck")
public class TruckController {

    @Autowired
    private TruckRepository truckRepository;

    
    @PostMapping
    public Truck addTruck(@RequestBody Truck truck) {
        return truckRepository.save(truck);
    }

    
    @GetMapping
    public List<Truck> getAllTrucks() {
        return truckRepository.findAll();
    }
}
