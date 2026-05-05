package com.fullstack_assesment.routeoptimizer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fullstack_assesment.routeoptimizer.Entity.Bin;
import com.fullstack_assesment.routeoptimizer.Repository.BinRepository;

@RestController
@RequestMapping("/bin")
public class BinController {

    @Autowired
    private BinRepository binRepository;

    
    @PostMapping
    public Bin addBin(@RequestBody Bin bin) {
        return binRepository.save(bin);
    }

    
    @GetMapping
    public List<Bin> getAllBins() {
        return binRepository.findAll();
    }
}