
package com.dayfit.repository;

import com.dayfit.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository
        extends JpaRepository<Favorite, Long> {

    List<Favorite> findByUserId(Long userId);

    Optional<Favorite> findByUserIdAndOutfitId(
            Long userId,
            Long outfitId
    );

    boolean existsByUserIdAndOutfitId(
            Long userId,
            Long outfitId
    );
        }
