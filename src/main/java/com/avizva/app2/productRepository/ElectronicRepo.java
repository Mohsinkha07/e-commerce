package com.avizva.app2.productRepository;

import com.avizva.app.productDTO.ElectronicDTO;
import com.avizva.app.products.Electronics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ElectronicRepo extends JpaRepository<Electronics,String> {

    Void deleteById(int id);
    @Query("SELECT * FROM electronics  WHERE type = :type")
    List<ElectronicDTO> findElectronicByType(@Param("type") String type);
}
