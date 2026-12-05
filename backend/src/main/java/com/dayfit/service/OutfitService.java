
package com.dayfit.service;

import com.dayfit.entity.Outfit;
import com.dayfit.entity.User;
import com.dayfit.repository.OutfitRepository;
import com.dayfit.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OutfitService {

    private final OutfitRepository outfitRepository;
    private final UserRepository userRepository;

    public OutfitService(
            OutfitRepository outfitRepository,
            UserRepository userRepository) {

        this.outfitRepository = outfitRepository;
        this.userRepository = userRepository;
    }

    // Create a new outfit
    public Outfit createOutfit(Long userId, Outfit outfit) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        outfit.setUser(user);

        return outfitRepository.save(outfit);
    }

    // Get all outfits belonging to a user
    @Transactional(readOnly = true)
    public List<Outfit> getAllOutfits(Long userId) {

        return outfitRepository.findByUser_Id(userId);
    }

    // Get one outfit belonging to a user
    @Transactional(readOnly = true)
    public Outfit getOutfit(Long outfitId, Long userId) {

        return outfitRepository
                .findByIdAndUser_Id(outfitId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Outfit not found"));
    }

    // Search outfits by name
    @Transactional(readOnly = true)
    public List<Outfit> searchOutfits(
            Long userId,
            String name) {

        return outfitRepository
                .findByUser_IdAndNameContainingIgnoreCase(
                        userId,
                        name
                );
    }

    // Update outfit name
    public Outfit updateOutfit(
            Long outfitId,
            Long userId,
            String newName) {

        Outfit outfit = getOutfit(outfitId, userId);

        outfit.setName(newName);

        return outfitRepository.save(outfit);
    }

    // Delete an outfit
    public void deleteOutfit(Long outfitId, Long userId) {

        Outfit outfit = getOutfit(outfitId, userId);

        outfitRepository.delete(outfit);
    }
}
