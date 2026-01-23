package com.avizva.app2.web;

import com.avizva.app2.logic.HealthCheck;
import com.avizva.app2.dto.ElectronicDTO;
import com.avizva.app2.dto.FurnitureDTO;
import com.avizva.app2.dto.WatcheDTO;
import com.avizva.app2.logic.ElectronicsService;
import com.avizva.app2.logic.FurnitureService;
import com.avizva.app2.logic.WatchesService;
import com.avizva.app2.dao.Electronics;
import com.avizva.app2.dao.Furniture;
import com.avizva.app2.dao.Watches;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/product")
@Transactional
public class ProductController {

    private final ElectronicsService electronicsService;
    private final FurnitureService furnitureService;
    private final WatchesService watchesService;
    private final HealthCheck healthCheck;

    public ProductController(
            ElectronicsService electronicsService, FurnitureService furnitureService,
            WatchesService watchesService, HealthCheck healthCheck) {
        this.electronicsService = electronicsService;
        this.furnitureService = furnitureService;
        this.watchesService = watchesService;
        this.healthCheck = healthCheck;
    }

    @GetMapping("/health-check")
    public ResponseEntity<String> healthCheck(){
        return ResponseEntity.ok(healthCheck.healthCheck());
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/electronics")
    public ResponseEntity<List<ElectronicDTO>> getElectronics() {
        return ResponseEntity.ok(electronicsService.getAllElectronics());
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/electronics/{type}")
    public ResponseEntity<List<ElectronicDTO>> getElectronicBytype(@PathVariable String type){
        return ResponseEntity.ok(electronicsService.findByType(type));
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/electronics/page")
    public ResponseEntity<Page<ElectronicDTO>> getByPage(
            @RequestParam int startIndex,
            @RequestParam int clust){
        return ResponseEntity.ok(electronicsService.getByPage(startIndex,clust, Pageable.unpaged()));
    }

    @PreAuthorize("hasRole('SELLER')")
    @PostMapping("/seller/electronics")
    public ResponseEntity<Electronics> addElectronics(@RequestBody Electronics electronics) {
        return ResponseEntity.status(HttpStatus.CREATED).body(electronicsService.saveElectronics(electronics));
    }

    @PreAuthorize("hasRole('SELLER')")
    @DeleteMapping("/seller/electronics/{id}")
    public ResponseEntity<Electronics> deleteElectronics(@PathVariable int id) {
        return ResponseEntity.ok(electronicsService.deleteElectronics(id));
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/furniture")
    public ResponseEntity<List<FurnitureDTO>> getFurniture() {
        return ResponseEntity.ok(furnitureService.getAllFurniture());
    }

    @PreAuthorize("hasRole('SELLER')")
    @PostMapping("/seller/furniture")
    public ResponseEntity<Furniture> addFurniture(@RequestBody Furniture furniture) {
        return ResponseEntity.status(HttpStatus.CREATED).body(furnitureService.saveFurniture(furniture));
    }

    @PreAuthorize("hasRole('SELLER')")
    @DeleteMapping("/seller/furniture/{id}")
    public ResponseEntity<Furniture> deleteFurniture(@PathVariable int id) {
        return ResponseEntity.ok(furnitureService.deleteFurniture(id));
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/watches")
    public ResponseEntity <List<WatcheDTO>>getWatches() {
        return ResponseEntity.ok(watchesService.getAllWatches());
    }

    @PreAuthorize("hasAnyRole('SELLER','CUSTOMER')")
    @GetMapping("/watches/{type}")
    public ResponseEntity<List<WatcheDTO>> getWatchBytype(@PathVariable String type){
        return ResponseEntity.ok(watchesService.findByType(type));
    }

    @PreAuthorize("hasRole('SELLER')")
    @PostMapping("/seller/watches")
    public ResponseEntity<Watches> addWatch(@RequestBody Watches watch) {
        return ResponseEntity.status(HttpStatus.CREATED).body(watchesService.saveWatch(watch));
    }

    @PreAuthorize("hasRole('SELLER')")
    @DeleteMapping("/seller/watches/{id}")
    public ResponseEntity<Watches> deleteWatch(@PathVariable int id) {
        return ResponseEntity.ok(watchesService.deleteWatch(id));
    }

}
