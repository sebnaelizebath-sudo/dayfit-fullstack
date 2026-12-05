package com.dayfit.repository;

import com.dayfit.entity.OutfitUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutfitUsageRepository
        extends JpaRepository<OutfitUsage, Long> {

    // Get the usage history of a particular outfit
    List<OutfitUsage> findByOutfit_Id(Long outfitId);

    // Count how many times an outfit has been worn
    long countByOutfit_Id(Long outfitId);

    // Get the latest usage records first
    List<OutfitUsage> findByOutfit_IdOrderByWornAtDesc(
            Long outfitId
    );
        }
