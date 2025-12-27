// package com.examly.springapp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.Warehouse;
// import com.examly.springapp.repository.WarehouseRepo;


// @RestController
// @RequestMapping("/warehouse")
// public class WarehouseController {
//     @Autowired
//     private WarehouseRepo repo;

//     @GetMapping("/{id}")
//     public Warehouse getWarhouseById(@PathVariable Long id){
//         return repo.findById(id).orElseThrow();
//     }
    
// }


package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseRepo warehouseRepo;

    // CREATE warehouse
    @PostMapping
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody(required = false) Warehouse warehouse) {
        if (warehouse == null) {
            return ResponseEntity.badRequest().build();
        }
        Warehouse saved = warehouseRepo.save(warehouse);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET all warehouses
    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        List<Warehouse> list = warehouseRepo.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    // GET warehouse by ID
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id) {
        return warehouseRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE warehouse
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id, @RequestBody Warehouse warehouse) {
        return warehouseRepo.findById(id)
                .map(existing -> {
                    warehouse.setWarehouseId(id);
                    Warehouse updated = warehouseRepo.save(warehouse);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

@GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehousesByLocation(@PathVariable String location) {
        List<Warehouse> warehouses = warehouseRepo.findByLocation(location);
        if (warehouses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No warehouses found at location: " + location); // Day12_testGetWarehouseByLocation_NotFound
        }
        return ResponseEntity.ok(warehouses);
    }

    @GetMapping("/location/{location}/name/{name}")
public ResponseEntity<List<Warehouse>> getByLocationAndName(
        @PathVariable String location,
        @PathVariable String name) {
    
    List<Warehouse> warehouses = warehouseRepo.findByLocationAndName(location, name);

    if (warehouses.isEmpty()) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok(warehouses);
}


}
