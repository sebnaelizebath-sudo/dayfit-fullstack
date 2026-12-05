
package com.dayfit.repository;

import com.dayfit.entity.Outfit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OutfitRepository
        extends JpaRepository<Outfit, Long> {

    // Get all outfits belonging to a user
    List<Outfit> findByUser_Id(Long userId);

    // Find one outfit belonging to a specific user
    Optional<Outfit> findByIdAndUser_Id(
            Long outfitId,
            Long userId
    );

    // Count all outfits belonging to a user
    long countByUser_Id(Long userId);

    // Search outfits by name for a specific user
    List<Outfit> findByUser_IdAndNameContainingIgnoreCase(
            Long userId,
            String name
    );
}
