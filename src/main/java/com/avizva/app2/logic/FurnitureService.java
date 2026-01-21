package com.avizva.app2.logic;

import com.avizva.app.exceptions.PersonNotFoundException;
import com.avizva.app.productDTO.FurnitureDTO;
import com.avizva.app.productRepository.FurnitureRepo;
import com.avizva.app.products.Furniture;
import com.avizva.app.products.Watches;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FurnitureService {

    private final FurnitureRepo furnitureRepo;

    public FurnitureService(FurnitureRepo furnitureRepo) {
        this.furnitureRepo = furnitureRepo;
    }

    public List<FurnitureDTO> getAllFurniture() {
        return furnitureRepo.findAll()
                .stream()
                .map(f -> new FurnitureDTO(f))
                .collect(Collectors.toList());
    }
    public List<FurnitureDTO> findByType(String type) {
        return furnitureRepo.findFurnitureByType(type);
    }
    public void saveFurniture(Furniture furniture) {
        furnitureRepo.save(furniture);
    }

    public void deleteFurniture(int id) {
        Optional<Furniture> watchToDelete = furnitureRepo.findById(id);
        if(watchToDelete.isEmpty()){
            throw new PersonNotFoundException("Person already deleted ");
        }
        furnitureRepo.deleteById(id);
    }
}

