package org.example.fcskinsmicroservice.servicies.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.NotFound;
import org.example.fcskinsmicroservice.entities.Inventory;
import org.example.fcskinsmicroservice.entities.Skin;
import org.example.fcskinsmicroservice.enums.InventoryStatus;
import org.example.fcskinsmicroservice.repositories.InventoryRepository;
import org.example.fcskinsmicroservice.repositories.SkinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final SkinRepository skinRepository;

    private final SkinService skinService;

    @Transactional
    public Inventory createInventory(Long userId, Skin skin) {
        log.info("Попытка создания инвенторя со скином {} | {} ({}) для пользователя {}", skin.getType(), skin.getName(), skin.getId(), userId);

        Inventory inventory = new Inventory();

        inventory.setUserId(userId);
        inventory.setSkin(skin);

        inventoryRepository.save(inventory);

        log.info("Инвентарь {} успешно создан", inventory.getId());

        return inventory;
    }

    @Transactional
    public void deleteInventory(Long id) {
        log.info("Попытка удаления инвенторя с ID: {}", id);

        inventoryRepository.deleteById(id);
        log.info("Инвентарь удалён");
    }

    @Transactional(readOnly = true)
    public Inventory findInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new NotFound("Инвентарь не найден"));
    }

    @Transactional(readOnly = true)
    public List<Inventory> findInventoryByUserId(Long id) {
        return inventoryRepository.findAllByUserId(id);
    }

}
