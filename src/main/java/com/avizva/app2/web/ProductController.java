package com.avizva.app2.web;

import com.avizva.app.productDTO.ElectronicDTO;
import com.avizva.app.productDTO.FurnitureDTO;
import com.avizva.app.productDTO.WatcheDTO;
import com.avizva.app.productService.ElectronicsService;
import com.avizva.app.productService.FurnitureService;
import com.avizva.app.productService.WatchesService;
import com.avizva.app.products.Electronics;
import com.avizva.app.products.Furniture;
import com.avizva.app.products.Watches;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ElectronicsService electronicsService;

    private final FurnitureService furnitureService;

    private final WatchesService watchesService;

    public ProductController(
            ElectronicsService electronicsService, FurnitureService furnitureService, WatchesService watchesService) {
        this.electronicsService = electronicsService;
        this.furnitureService = furnitureService;
        this.watchesService = watchesService;
    }


    @GetMapping("/electronics")
    public ResponseEntity<List<ElectronicDTO>> getElectronics() {
        return ResponseEntity.ok(electronicsService.getAllElectronics());
    }
    @GetMapping("/electronics/type")
    public ResponseEntity<List<ElectronicDTO>> getElectronicBytype(String type){

        return ResponseEntity.ok(electronicsService.findByType(type));
    }
    @PostMapping("/electronics")
    public ResponseEntity<Electronics> addElectronics(@RequestBody Electronics electronics) {
         electronicsService.saveElectronics(electronics);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/electronics/{id}")
    public ResponseEntity<Void> deleteElectronics(@PathVariable int id) {
        watchesService.deleteWatch(id);
        return ResponseEntity.noContent().build();

    }

    @GetMapping("/furniture")
    public ResponseEntity<List<FurnitureDTO>> getFurniture() {
        return ResponseEntity.ok(furnitureService.getAllFurniture());
    }

    @PostMapping("/furniture")
    public ResponseEntity<FurnitureDTO> addFurniture(@RequestBody Furniture furniture) {
         furnitureService.saveFurniture(furniture);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/furniture/{id}")
    public ResponseEntity<Void> deleteFurniture(@PathVariable int id) {
            furnitureService.deleteFurniture(id);
        return ResponseEntity.noContent().build();

    }

    @GetMapping("/watches")
    public ResponseEntity <List<WatcheDTO>>getWatches() {a
        return ok(watchesService.getAllWatches());
    }
    @GetMapping("/watches/type")
    public ResponseEntity<List<WatcheDTO>> getWatchBytype(String type){

        return ResponseEntity.ok(watchesService.findByType(type));
    }
    @PostMapping("/watches")
    public ResponseEntity<Watches> addWatch(@RequestBody Watches watch) {
         watchesService.saveWatch(watch);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/watches/{id}")
    public ResponseEntity<Void> deleteWatch(@PathVariable int id) {
        watchesService.deleteWatch(id);
        return ResponseEntity.noContent().build();
    }
}
