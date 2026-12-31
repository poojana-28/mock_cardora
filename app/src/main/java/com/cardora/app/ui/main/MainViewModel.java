package com.cardora.app.ui.main;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.CardRepository;

import java.util.List;

/**
 * Shared ViewModel managing starter screen state via LiveData.
 */
public class MainViewModel extends ViewModel {

    private final CardRepository repository;
    private final MutableLiveData<List<CardItem>> cardsLiveData = new MutableLiveData<>();

    public MainViewModel(@NonNull CardRepository repository) {
        this.repository = repository;
        refreshCards();
    }

    @NonNull
    public LiveData<List<CardItem>> getCards() {
        return cardsLiveData;
    }

    public void refreshCards() {
        cardsLiveData.setValue(repository.getAllCards());
    }
}
