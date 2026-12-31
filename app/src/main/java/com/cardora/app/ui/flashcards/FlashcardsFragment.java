package com.cardora.app.ui.flashcards;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.databinding.FragmentFlashcardsBinding;
import com.cardora.app.ui.main.MainViewModel;

import java.util.List;

/**
 * Flashcards tab displaying 42+ cultural flashcards filterable across
 * Indian, Japanese, Chinese, African, European, and American cultures.
 */
public class FlashcardsFragment extends BaseFragment {

    private FragmentFlashcardsBinding binding;
    private MainViewModel viewModel;
    private FlashcardAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentFlashcardsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = getMainViewModel();
        adapter = new FlashcardAdapter(card ->
                showMessage(view, getString(R.string.flashcards_card_tapped, card.getSubtitle()))
        );

        binding.flashcardsRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.flashcardsRecycler.setAdapter(adapter);

        if (savedInstanceState != null) {
            String restoredCategory = savedInstanceState.getString(
                    AppConstants.KEY_SELECTED_CATEGORY,
                    AppConstants.CATEGORY_ALL
            );
            viewModel.setSelectedCategory(restoredCategory);
        }

        binding.filterChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String category = AppConstants.CATEGORY_ALL;
            if (checkedIds.contains(R.id.filter_indian)) {
                category = getString(R.string.filter_indian);
            } else if (checkedIds.contains(R.id.filter_japanese)) {
                category = getString(R.string.filter_japanese);
            } else if (checkedIds.contains(R.id.filter_chinese)) {
                category = getString(R.string.filter_chinese);
            } else if (checkedIds.contains(R.id.filter_african)) {
                category = getString(R.string.filter_african);
            } else if (checkedIds.contains(R.id.filter_european)) {
                category = getString(R.string.filter_european);
            } else if (checkedIds.contains(R.id.filter_american)) {
                category = getString(R.string.filter_american);
            }
            viewModel.setSelectedCategory(category);
        });

        viewModel.getSelectedCategory().observe(getViewLifecycleOwner(), category -> {
            syncFilterChip(category);
            renderFilteredCards(category);
        });

        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            String currentCategory = viewModel.getSelectedCategory().getValue();
            renderFilteredCards(currentCategory == null ? AppConstants.CATEGORY_ALL : currentCategory);
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        String current = viewModel != null ? viewModel.getSelectedCategory().getValue() : AppConstants.CATEGORY_ALL;
        outState.putString(AppConstants.KEY_SELECTED_CATEGORY, current);
    }

    private void syncFilterChip(@NonNull String category) {
        if (getString(R.string.filter_indian).equalsIgnoreCase(category)) {
            if (!binding.filterIndian.isChecked()) binding.filterIndian.setChecked(true);
        } else if (getString(R.string.filter_japanese).equalsIgnoreCase(category)) {
            if (!binding.filterJapanese.isChecked()) binding.filterJapanese.setChecked(true);
        } else if (getString(R.string.filter_chinese).equalsIgnoreCase(category)) {
            if (!binding.filterChinese.isChecked()) binding.filterChinese.setChecked(true);
        } else if (getString(R.string.filter_african).equalsIgnoreCase(category)) {
            if (!binding.filterAfrican.isChecked()) binding.filterAfrican.setChecked(true);
        } else if (getString(R.string.filter_european).equalsIgnoreCase(category)) {
            if (!binding.filterEuropean.isChecked()) binding.filterEuropean.setChecked(true);
        } else if (getString(R.string.filter_american).equalsIgnoreCase(category)) {
            if (!binding.filterAmerican.isChecked()) binding.filterAmerican.setChecked(true);
        } else {
            if (!binding.filterAll.isChecked()) binding.filterAll.setChecked(true);
        }
    }

    private void renderFilteredCards(@NonNull String category) {
        List<CardItem> filtered = viewModel.filterCards(category);
        adapter.submitList(filtered);
        binding.flashcardsCount.setText(
                getResources().getQuantityString(R.plurals.card_count_summary, filtered.size(), filtered.size())
        );
        boolean isEmpty = filtered.isEmpty();
        binding.flashcardsEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.flashcardsRecycler.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
