package org.example.fcskinsmicroservice.repositories;

import org.example.fcskinsmicroservice.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findAllByUserId(Long id);

}
