package com.avizva.app2.logic;

import com.avizva.app.entity.Person;
import com.avizva.app.exceptions.PersonNotFoundException;
import com.avizva.app.productDTO.ElectronicDTO;
import com.avizva.app.productDTO.WatcheDTO;
import com.avizva.app.productRepository.WatcheRepo;
import com.avizva.app.products.Watches;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class WatchesService {

    private final WatcheRepo watchesRepo;

    public WatchesService(WatcheRepo watchesRepo) {
        this.watchesRepo = watchesRepo;
    }

    public List<WatcheDTO> getAllWatches() {
        return watchesRepo.findAll()
                .stream()
                .map(w -> new WatcheDTO(w))
                .collect(Collectors.toList());
    }

    public Watches saveWatch(Watches watch) {
        return watchesRepo.save(watch);
    }

    public void deleteWatch(int id) {
        Optional<Watches> watchToDelete = watchesRepo.findById(id);
        if(watchToDelete == null){
            throw new PersonNotFoundException("Person already deleted ");
        }
        watchesRepo.deleteById(id);
    }

    public List<WatcheDTO> findByType(String type) {
    }
}

