package com.avizva.app2.repository;


import com.avizva.app2.dao.Furniture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FurnitureRepo extends JpaRepository<Furniture,String> {

    @Query(value = "SELECT * FROM furniture  WHERE type = :type",nativeQuery = true)
    List<Furniture> findFurnitureByType(@Param("type") String type);

    Furniture findById(int id);

    void deleteById(int id);
}
