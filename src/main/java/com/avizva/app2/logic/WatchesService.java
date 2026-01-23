package com.avizva.app2.logic;


import com.avizva.app2.dao.Watches;
import com.avizva.app2.dto.WatcheDTO;
import com.avizva.app2.repository.WatcheRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchesService {

    private final WatcheRepo watchesRepo;

    public WatchesService(WatcheRepo watchesRepo) {
        this.watchesRepo = watchesRepo;
    }

    private List<WatcheDTO> mapToDTO(List<Watches> watches){
        return watches.stream()
                .map(WatcheDTO::new)
                .toList();
    }
    public List<WatcheDTO> getAllWatches() {
        return mapToDTO(watchesRepo.findAll());
    }

    public List<WatcheDTO> findByType(String type) {
        return mapToDTO(watchesRepo.findWatchByType(type));
    }

    public Watches saveWatch(Watches watch) {
        return watchesRepo.save(watch);
    }

    public Watches deleteWatch(int id) {
        Watches watchToDelete = watchesRepo.findById(id);
        if(watchToDelete == null){
            throw new RuntimeException("Watch already deleted ");
        }
        watchesRepo.deleteById(id);
        return watchToDelete;
    }

}

