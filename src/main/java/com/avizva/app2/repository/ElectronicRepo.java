package com.avizva.app2.repository;


import com.avizva.app2.dao.Electronics;
import com.avizva.app2.dto.ElectronicDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ElectronicRepo extends JpaRepository<Electronics,String> {


    @Query(value = "SELECT * FROM electronics LIMIT :cluster OFFSET :startIndex", nativeQuery = true)
    Page<ElectronicDTO> findByPage(@Param("startIndex") int startIndex, @Param("cluster") int cluster, Pageable pageable);

    @Query(value = "SELECT * FROM electronics  WHERE type = :type",nativeQuery = true)
    List<Electronics> findElectronicByType(@Param("type") String type);

    Electronics findById(int id);

    void deleteById(int id);
}
