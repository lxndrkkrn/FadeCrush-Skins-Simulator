package org.example.fcskinsmicroservice.repositories;

import org.example.fcskinsmicroservice.entities.Skin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface SkinRepository extends JpaRepository<Skin, Long> {

    List<Skin> findSkinByName(String name);
    List<Skin> findSkinByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

}
