package com.avizva.app2.productRepository;

import com.avizva.app.products.Watches;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WatcheRepo extends JpaRepository<Watches,String> {

    Void deleteById(int id);

    @Query(value = "SELECT * FROM watches  WHERE type = :type",nativeQuery = true)
    List<Watches> findWatchByType(@Param("type") String type);

    Optional<Watches> findById(int id);
}
