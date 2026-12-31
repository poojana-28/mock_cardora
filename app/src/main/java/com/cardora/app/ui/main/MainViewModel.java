package com.cardora.app.ui.main;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.CardRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Activity-scoped shared ViewModel preserving navigation tab, flashcard collection,
 * selected deck filter, and learn-session progress across tab switches and rotations.
 */
public class MainViewModel extends ViewModel {

    private final CardRepository repository;
    private final MutableLiveData<List<CardItem>> cardsLiveData = new MutableLiveData<>();
    private final MutableLiveData<AppTab> activeTabLiveData = new MutableLiveData<>(AppTab.HOME);
    private final MutableLiveData<String> selectedCategoryLiveData = new MutableLiveData<>(AppConstants.CATEGORY_ALL);
    private final MutableLiveData<Integer> reviewedCountLiveData = new MutableLiveData<>(0);

    public MainViewModel(@NonNull CardRepository repository) {
        this.repository = repository;
        refreshCards();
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
        refreshCards();
    }

    public void recordCardReviewed() {
        Integer current = reviewedCountLiveData.getValue();
        reviewedCountLiveData.setValue((current == null ? 0 : current) + 1);
    }

    @NonNull
    public List<CardItem> filterCards(@NonNull String category) {
        List<CardItem> all = repository.getAllCards();
        if (AppConstants.CATEGORY_ALL.equalsIgnoreCase(category)) {
            return all;
        }
        List<CardItem> filtered = new ArrayList<>();
        for (CardItem item : all) {
            if (category.equalsIgnoreCase(item.getCategory())) {
                filtered.add(item);
            }
        }
        return filtered;
    }
}
