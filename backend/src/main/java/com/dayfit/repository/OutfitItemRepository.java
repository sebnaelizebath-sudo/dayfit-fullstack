
package com.dayfit.repository;

import com.dayfit.entity.OutfitItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OutfitItemRepository
        extends JpaRepository<OutfitItem, Long> {

    // Get all clothing items belonging to an outfit
    List<OutfitItem> findByOutfit_Id(Long outfitId);

    // Find all outfits containing a particular clothing item
    List<OutfitItem> findByClothingItem_Id(Long clothingItemId);

    // Find a specific clothing item inside an outfit
    Optional<OutfitItem> findByOutfit_IdAndClothingItem_Id(
            Long outfitId,
            Long clothingItemId
    );

    // Check whether an item is already added to an outfit
    boolean existsByOutfit_IdAndClothingItem_Id(
            Long outfitId,
            Long clothingItemId
    );

    // Remove a clothing item from an outfit
    void deleteByOutfit_IdAndClothingItem_Id(
            Long outfitId,
            Long clothingItemId
    );
}
