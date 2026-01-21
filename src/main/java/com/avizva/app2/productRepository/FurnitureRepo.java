package com.avizva.app2.productRepository;

import com.avizva.app.productDTO.FurnitureDTO;
import com.avizva.app.products.Furniture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FurnitureRepo extends JpaRepository<Furniture,String> {

    Void deleteById(int id);
    @Query("SELECT * FROM furniture  WHERE type = :type")
    List<FurnitureDTO> findFurnitureByType(@Param("type") String type);
}
