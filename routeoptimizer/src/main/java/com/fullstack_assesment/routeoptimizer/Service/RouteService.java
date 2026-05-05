package com.fullstack_assesment.routeoptimizer.Service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fullstack_assesment.routeoptimizer.Entity.Bin;
import com.fullstack_assesment.routeoptimizer.Entity.Route;
import com.fullstack_assesment.routeoptimizer.Entity.Truck;
import com.fullstack_assesment.routeoptimizer.Repository.BinRepository;
import com.fullstack_assesment.routeoptimizer.Repository.RouteRepository;
import com.fullstack_assesment.routeoptimizer.Repository.TruckRepository;



import java.util.List;
import java.time.*;
import java.time.LocalDateTime;


@Service
public class RouteService {

    @Autowired
    BinRepository binRepo;

    @Autowired
    TruckRepository truckRepo;

    @Autowired
    RouteRepository routeRepo;

    
    public Route genRoute(Long tId, Long rId) {

        Truck t = truckRepo.findById(tId).orElse(null);
        Route r = routeRepo.findById(rId).orElse(null);

        if (t == null || r == null) return null;

        List<Bin> bins = binRepo.findAll();
        double traffic = r.getTraffic();

        for (Bin b : bins) {
            double sc = calcScore(b, t, traffic);
            b.sequence = (int) sc;   
        }

        bins.sort((a, b) -> b.sequence - a.sequence);
        int i = 1;
        for (Bin b : bins) {
            b.route = r;
            b.truck = t;

            b.sequence = i++;
            binRepo.save(b);
        }
        return r;
    }

    public List<Bin> getBinsByRoute(Long rId) {

        List<Bin> all = binRepo.findAll();

        List<Bin> res = new ArrayList<>();

        for (Bin b : all) {
            if (b.route != null && b.route.getRouteId().equals(rId)) res.add(b);
            
        }

        res.sort((a, b) -> a.sequence - b.sequence);

        return res;
    }

    
    public Route recalculateRoute(Long tId, Long rId) {
        return genRoute(tId, rId);
    }

    
    private double calcScore(Bin b, Truck t, double traffic) {

        double fill = b.fillLevel;

        long mins = Duration.between(b.lastCollection, LocalDateTime.now()).toMinutes();
        double time = mins / 10;

        double pr = b.priority;

        double dist = getDist(b.coordinates, t.coordinates);

        double finalDist = dist * traffic;

        double sc = fill + pr + time - finalDist;

        return sc;
    }

    
    private double getDist(String c1, String c2) {

        String[] p1 = c1.split(",");

        String[] p2 = c2.split(",");

        double lt1 = Double.parseDouble(p1[0]);

        double lon1 = Double.parseDouble(p1[1]);

        double lat2 = Double.parseDouble(p2[0]);

        double ln2 = Double.parseDouble(p2[1]);

        return Math.sqrt(Math.pow(lt1 - lat2, 2)+Math.pow(lon1 - ln2, 2));
    }
}