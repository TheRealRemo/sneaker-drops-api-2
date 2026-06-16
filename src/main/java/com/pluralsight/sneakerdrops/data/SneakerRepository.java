package com.pluralsight.sneakerdrops.data;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SneakerRepository extends JpaRepository<Sneaker, Long> {


    @Query("SELECT s FROM Sneaker s WHERE s.price <= :maxPrice AND s.releaseYear >= :minYear")
    List<Sneaker> search(@Param("maxPrice") double maxPrice, @Param("minYear") int minYear);

    // Module 4: traverse the relationship - find sneakers whose brand's name matches.
    List<Sneaker> findByBrand_Name(String name);
}