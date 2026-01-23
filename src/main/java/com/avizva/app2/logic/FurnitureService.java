package com.avizva.app2.logic;

import com.avizva.app2.dao.Furniture;
import com.avizva.app2.exception.ProductNameCanNotBeNull;
import com.avizva.app2.exception.ProductNotFoundException;
import com.avizva.app2.exception.ProductTypeCanNotBeNull;
import com.avizva.app2.dto.FurnitureDTO;
import com.avizva.app2.repository.FurnitureRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FurnitureService {

    private final FurnitureRepo furnitureRepo;

    private static final Logger logger = LoggerFactory.getLogger(FurnitureService.class);

    public FurnitureService(FurnitureRepo furnitureRepo) {
        this.furnitureRepo = furnitureRepo;
    }

    private List<FurnitureDTO> mapToDTO(List<Furniture> furnitures){
        return  furnitures.stream()
                .map(FurnitureDTO::new)
                .toList();
    }
    public List<FurnitureDTO> getAllFurniture() {
        return mapToDTO(furnitureRepo.findAll());
    }

    public List<FurnitureDTO> findByType(String type) {
        return mapToDTO(furnitureRepo.findFurnitureByType(type));
    }

    public void validateFurniture(Furniture furniture){
        if(furniture.getName().isEmpty()){
            logger.error("Product name is mandatory");
            throw new ProductNameCanNotBeNull("Product name is mandatory");
        }
        if(furniture.getType().isEmpty()){
            logger.error("Product type is mandatory");
            throw new ProductTypeCanNotBeNull("Product type is mandatory");
        }
    }

    public Furniture saveFurniture(Furniture furniture) {
        validateFurniture(furniture);
        return furnitureRepo.save(furniture);
    }

    public Furniture deleteFurniture(int id) {
        Furniture deletedFurniture = furnitureRepo.findById(id);
        if(deletedFurniture == null){
            throw new ProductNotFoundException("Product does not exist in database");
        }
        furnitureRepo.deleteById(id);

        return deletedFurniture;
    }

}

