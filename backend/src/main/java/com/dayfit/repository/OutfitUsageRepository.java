
package com.dayfit.repository;

import com.dayfit.entity.OutfitUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutfitUsageRepository
        extends JpaRepository<OutfitUsage, Long> {

    List<OutfitUsage> findByOutfitId(Long outfitId);

    long countByOutfitId(Long outfitId);
        }
