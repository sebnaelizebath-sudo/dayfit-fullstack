
package com.dayfit.service;

import com.dayfit.entity.Outfit;
import com.dayfit.entity.OutfitUsage;
import com.dayfit.repository.OutfitRepository;
import com.dayfit.repository.OutfitUsageRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OutfitUsageService {

    private final OutfitUsageRepository outfitUsageRepository;
    private final OutfitRepository outfitRepository;

    public OutfitUsageService(
            OutfitUsageRepository outfitUsageRepository,
            OutfitRepository outfitRepository) {

        this.outfitUsageRepository = outfitUsageRepository;
        this.outfitRepository = outfitRepository;
    }

    // Mark an outfit as worn
    public OutfitUsage markAsWorn(
            Long outfitId,
            Long userId) {

        Outfit outfit = outfitRepository
                .findByIdAndUser_Id(outfitId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Outfit not found"));

        OutfitUsage usage = new OutfitUsage();
        usage.setOutfit(outfit);

        return outfitUsageRepository.save(usage);
    }

    // Get usage history for an outfit
    @Transactional(readOnly = true)
    public List<OutfitUsage> getUsageHistory(
            Long outfitId,
            Long userId) {

        outfitRepository.findByIdAndUser_Id(outfitId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Outfit not found"));

        return outfitUsageRepository
                .findByOutfit_IdOrderByWornAtDesc(outfitId);
    }

    // Calculate how many times an outfit has been worn
    @Transactional(readOnly = true)
    public long getWearCount(
            Long outfitId,
            Long userId) {

        outfitRepository.findByIdAndUser_Id(outfitId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Outfit not found"));

        return outfitUsageRepository.countByOutfit_Id(outfitId);
    }
}
