
package com.dayfit.service;

import com.dayfit.entity.Favorite;
import com.dayfit.entity.Outfit;
import com.dayfit.entity.User;
import com.dayfit.repository.FavoriteRepository;
import com.dayfit.repository.OutfitRepository;
import com.dayfit.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final OutfitRepository outfitRepository;
    private final UserRepository userRepository;

    public FavoriteService(
            FavoriteRepository favoriteRepository,
            OutfitRepository outfitRepository,
            UserRepository userRepository) {

        this.favoriteRepository = favoriteRepository;
        this.outfitRepository = outfitRepository;
        this.userRepository = userRepository;
    }

    // Add an outfit to favorites
    public Favorite addFavorite(Long userId, Long outfitId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Outfit outfit = outfitRepository
                .findByIdAndUser_Id(outfitId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Outfit not found"));

        boolean alreadyFavorite =
                favoriteRepository.existsByUser_IdAndOutfit_Id(
                        userId,
                        outfitId
                );

        if (alreadyFavorite) {
            throw new RuntimeException(
                    "This outfit is already in favorites"
            );
        }

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setOutfit(outfit);

        return favoriteRepository.save(favorite);
    }

    // Get all favorites belonging to a user
    @Transactional(readOnly = true)
    public List<Favorite> getAllFavorites(Long userId) {

        return favoriteRepository.findByUser_Id(userId);
    }

    // Remove an outfit from favorites
    public void removeFavorite(Long userId, Long outfitId) {

        Favorite favorite = favoriteRepository
                .findByUser_IdAndOutfit_Id(userId, outfitId)
                .orElseThrow(() ->
                        new RuntimeException("Favorite not found"));

        favoriteRepository.delete(favorite);
    }

    // Check whether an outfit is a favorite
    @Transactional(readOnly = true)
    public boolean isFavorite(Long userId, Long outfitId) {

        return favoriteRepository
                .existsByUser_IdAndOutfit_Id(userId, outfitId);
    }
}
