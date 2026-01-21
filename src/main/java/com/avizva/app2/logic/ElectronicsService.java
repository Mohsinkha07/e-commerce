package com.avizva.app2.logic;


import com.avizva.app.entity.PersonDTO;
import com.avizva.app.exceptions.PersonNotFoundException;
import com.avizva.app.productDTO.ElectronicDTO;
import com.avizva.app.productRepository.ElectronicRepo;
import com.avizva.app.products.Electronics;
import com.avizva.app.products.Watches;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ElectronicsService {

    private final ElectronicRepo electronicsRepo;

    public ElectronicsService(ElectronicRepo electronicsRepo) {
        this.electronicsRepo = electronicsRepo;
    }

    public List<ElectronicDTO> getAllElectronics() {
        return electronicsRepo.findAll()
                .stream()
                .map(e -> new ElectronicDTO(e))
                        .collect(Collectors.toList());
    }


    public Electronics saveElectronics(Electronics electronics) {
        return electronicsRepo.save(electronics);
    }

    public void deleteElectronics(int id) {
        Optional<Electronics> electronicToDelete = electronicsRepo.findById(id);
        if(electronicToDelete.isEmpty()){
            throw new PersonNotFoundException("Electonic already deleted ");
        }
        electronicsRepo.deleteById(id);
    }

    public List<ElectronicDTO> findByType(String type) {
        return electronicsRepo.findElectronicByType(type);
    }
}

