
package com.dayfit.repository;

import com.dayfit.entity.ClothingItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClothingItemRepository
        extends JpaRepository<ClothingItem, Long> {

    List<ClothingItem> findByCategory(String category);

    List<ClothingItem> findByColor(String color);

    List<ClothingItem> findByMaterial(String material);
        }
