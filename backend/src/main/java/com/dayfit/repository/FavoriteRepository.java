
package com.dayfit.repository;

import com.dayfit.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository
        extends JpaRepository<Favorite, Long> {

    // Get all favorites belonging to a user
    List<Favorite> findByUser_Id(Long userId);

    // Find a specific favorite using user ID and outfit ID
    Optional<Favorite> findByUser_IdAndOutfit_Id(
            Long userId,
            Long outfitId
    );

    // Check whether a user has already favorited an outfit
    boolean existsByUser_IdAndOutfit_Id(
            Long userId,
            Long outfitId
    );

    // Delete a favorite belonging to a specific user
    void deleteByUser_IdAndOutfit_Id(
            Long userId,
            Long outfitId
    );
}
