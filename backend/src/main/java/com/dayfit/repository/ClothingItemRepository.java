
package com.dayfit.repository;

import com.dayfit.entity.ClothingItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClothingItemRepository
        extends JpaRepository<ClothingItem, Long> {

    // Get all clothing items belonging to a user
    List<ClothingItem> findByUser_Id(Long userId);

    // Search clothing by category for a specific user
    List<ClothingItem> findByUser_IdAndCategory(
            Long userId,
            String category
    );

    // Search clothing by color for a specific user
    List<ClothingItem> findByUser_IdAndColor(
            Long userId,
            String color
    );

    // Search clothing by material for a specific user
    List<ClothingItem> findByUser_IdAndMaterial(
            Long userId,
            String material
    );

    // Find one clothing item owned by a specific user
    Optional<ClothingItem> findByIdAndUser_Id(
            Long id,
            Long userId
    );

    // Count clothing items belonging to a user
    long countByUser_Id(Long userId);
}
