
package com.dayfit.service;

import com.dayfit.entity.ClothingItem;
import com.dayfit.entity.User;
import com.dayfit.repository.ClothingItemRepository;
import com.dayfit.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClothingItemService {

    private final ClothingItemRepository clothingItemRepository;
    private final UserRepository userRepository;

    public ClothingItemService(
            ClothingItemRepository clothingItemRepository,
            UserRepository userRepository) {

        this.clothingItemRepository = clothingItemRepository;
        this.userRepository = userRepository;
    }

    // Add a new clothing item
    public ClothingItem addClothingItem(
            Long userId,
            ClothingItem clothingItem) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        clothingItem.setUser(user);

        return clothingItemRepository.save(clothingItem);
    }

    // Get all clothing items of a user
    @Transactional(readOnly = true)
    public List<ClothingItem> getAllClothingItems(Long userId) {

        return clothingItemRepository.findByUser_Id(userId);
    }

    // Get one clothing item belonging to a user
    @Transactional(readOnly = true)
    public ClothingItem getClothingItem(
            Long itemId,
            Long userId) {

        return clothingItemRepository
                .findByIdAndUser_Id(itemId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Clothing item not found"));
    }

    // Search clothing by category
    @Transactional(readOnly = true)
    public List<ClothingItem> getByCategory(
            Long userId,
            String category) {

        return clothingItemRepository
                .findByUser_IdAndCategory(userId, category);
    }

    // Delete a clothing item
    public void deleteClothingItem(
            Long itemId,
            Long userId) {

        ClothingItem item = getClothingItem(itemId, userId);

        clothingItemRepository.delete(item);
    }
}
