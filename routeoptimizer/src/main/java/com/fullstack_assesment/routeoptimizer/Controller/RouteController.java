package com.fullstack_assesment.routeoptimizer.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fullstack_assesment.routeoptimizer.Entity.Bin;
import com.fullstack_assesment.routeoptimizer.Entity.Route;
import com.fullstack_assesment.routeoptimizer.Service.RouteService;

import java.util.List;

@RestController
@RequestMapping("/route")
public class RouteController {

    @Autowired
    private RouteService routeService;

   
   @PostMapping("/generate/{truckId}/{routeId}")
    public Route generateRoute(@PathVariable Long truckId,
                           @PathVariable Long routeId) {
    return routeService.genRoute(truckId, routeId);
}

    
    @GetMapping("/{routeId}/bins")
    public List<Bin> getBinsByRoute(@PathVariable Long routeId) {
        return routeService.getBinsByRoute(routeId);
    }

    
    @PostMapping("/recalculate/{truckId}/{routeId}")
    public Route recalculateRoute(@PathVariable Long truckId,
                           @PathVariable Long routeId) {
        return routeService.recalculateRoute(truckId,routeId);
    }
} 