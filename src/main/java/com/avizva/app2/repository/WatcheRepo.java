package com.avizva.app2.repository;


import com.avizva.app2.dao.Watches;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WatcheRepo extends JpaRepository<Watches,String> {

    @Query(value = "SELECT * FROM watches  WHERE type = :type",nativeQuery = true)
    List<Watches> findWatchByType(@Param("type") String type);

    Watches findById(int id);

    void deleteById(int id);
}
