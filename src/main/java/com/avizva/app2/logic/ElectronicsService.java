package com.avizva.app2.logic;


import com.avizva.app2.exception.ProductNameCanNotBeNull;
import com.avizva.app2.exception.ProductNotFoundException;
import com.avizva.app2.exception.ProductTypeCanNotBeNull;
import com.avizva.app2.dto.ElectronicDTO;
import com.avizva.app2.repository.ElectronicRepo;
import com.avizva.app2.dao.Electronics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ElectronicsService {

    private final ElectronicRepo electronicsRepo;

    private static final Logger logger = LoggerFactory.getLogger(ElectronicsService.class);

    public ElectronicsService(ElectronicRepo electronicsRepo) {
        this.electronicsRepo = electronicsRepo;
    }

    private List<ElectronicDTO> mapToDTO(List<Electronics> electronics){
        return electronics.stream()
                .map(ElectronicDTO::new)
                .toList();
    }

    public void validateElectronics(Electronics electronics){
        if(electronics.getName().isEmpty()){
            logger.error("Product name is mandatory");
            throw new ProductNameCanNotBeNull("Product name is mandatory");
        }
        if(electronics.getType().isEmpty()){
            logger.error("Product type is mandatory");
            throw new ProductTypeCanNotBeNull("Product type is mandatory");
        }
    }

    public List<ElectronicDTO> getAllElectronics() {
        return mapToDTO(electronicsRepo.findAll());

    }

    public Page<ElectronicDTO> getByPage(int startIndex, int clust, Pageable pageable) {
        return  electronicsRepo.findByPage(startIndex,clust,pageable);
    }

    public List<ElectronicDTO> findByType(String type) {
        return mapToDTO(electronicsRepo.findElectronicByType(type));

    }

    public Electronics saveElectronics(Electronics electronics) {
        validateElectronics(electronics);
        return electronicsRepo.save(electronics);
    }

    public Electronics deleteElectronics(int id) {
        Electronics electronicToDelete = electronicsRepo.findById(id);
        if(electronicToDelete == null){
            throw new ProductNotFoundException("Product does not exist in database");
        }
        electronicsRepo.deleteById(id);
       return electronicToDelete;
    }

}

