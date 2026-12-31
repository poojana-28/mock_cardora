package com.cardora.app.ui.main;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.AchievementRepository;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.data.repository.ProgressRepository;

import java.util.List;
import java.util.UUID;

/**
 * Activity-scoped shared ViewModel preserving navigation tab, flashcard collection,
 * selected deck filter, and offline SQLite study progress.
 */
public class MainViewModel extends ViewModel {

    private final CardRepository repository;
    @Nullable
    private final ProgressRepository progressRepository;
    @Nullable
    private final AchievementRepository achievementRepository;

    private final MutableLiveData<List<CardItem>> cardsLiveData = new MutableLiveData<>();
    private final MutableLiveData<AppTab> activeTabLiveData = new MutableLiveData<>(AppTab.HOME);
    private final MutableLiveData<String> selectedCategoryLiveData = new MutableLiveData<>(AppConstants.CATEGORY_ALL);
    private final MutableLiveData<Integer> reviewedCountLiveData = new MutableLiveData<>(0);

    public MainViewModel(@NonNull CardRepository repository) {
        this(repository, null, null);
    }

    public MainViewModel(
            @NonNull CardRepository repository,
            @Nullable ProgressRepository progressRepository,
            @Nullable AchievementRepository achievementRepository
    ) {
        this.repository = repository;
        this.progressRepository = progressRepository;
        this.achievementRepository = achievementRepository;
        refreshCards();
        if (progressRepository != null) {
            reviewedCountLiveData.setValue(progressRepository.getTotalReviewedCount());
        }
    }

    @NonNull
    public LiveData<List<CardItem>> getCards() {
        return cardsLiveData;
    }

    @NonNull
    public LiveData<AppTab> getActiveTab() {
        return activeTabLiveData;
    }

    @NonNull
    public LiveData<String> getSelectedCategory() {
        return selectedCategoryLiveData;
    }

    @NonNull
    public LiveData<Integer> getReviewedCount() {
        return reviewedCountLiveData;
    }

    public void setActiveTab(@NonNull AppTab tab) {
        if (activeTabLiveData.getValue() != tab) {
            activeTabLiveData.setValue(tab);
        }
    }

    public void setSelectedCategory(@NonNull String category) {
        selectedCategoryLiveData.setValue(category);
    }

    public void refreshCards() {
        cardsLiveData.setValue(repository.getAllCards());
    }

    public void addQuickCard(@NonNull String title, @NonNull String subtitle, @NonNull String category) {
        String id = "quick-" + UUID.randomUUID().toString().substring(0, 8);
        repository.addCard(new CardItem(id, title, subtitle, category));
        if (achievementRepository != null && repository.getCardCount() >= 5) {
            achievementRepository.unlockAchievement("ach-five-cards");
        }
        refreshCards();
    }

    public void recordCardReviewed() {
        recordCardReviewed(AppConstants.CATEGORY_ALL);
    }

    public void recordCardReviewed(@NonNull String category) {
        if (progressRepository != null) {
            progressRepository.incrementReviewed(category);
            int total = progressRepository.getTotalReviewedCount();
            reviewedCountLiveData.setValue(total);
            if (achievementRepository != null) {
                achievementRepository.evaluateAndUnlockAll(total, repository.getCardCount(), 0, 0, 0);
            }
        } else {
            Integer current = reviewedCountLiveData.getValue();
            reviewedCountLiveData.setValue((current == null ? 0 : current) + 1);
        }
    }

    @NonNull
    public List<CardItem> filterCards(@NonNull String category) {
        return repository.getCardsByCategory(category);
    }

    @NonNull
    public List<CardItem> searchCards(@NonNull String query, @NonNull String category) {
        return repository.searchCards(query, category);
    }
}
