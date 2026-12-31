package com.cardora.app.ui.learn;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.databinding.FragmentLearnBinding;
import com.cardora.app.ui.main.MainViewModel;

import java.util.Collections;
import java.util.List;

/**
 * Learn tab offering an interactive cultural flip card with regional artwork,
 * question, answer, and detailed explanation.
 */
public class LearnFragment extends BaseFragment {

    private FragmentLearnBinding binding;
    private MainViewModel viewModel;
    private List<CardItem> currentCards = Collections.emptyList();
    private int currentIndex = 0;
    private boolean showingAnswer = false;
    private boolean isFlipping = false;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentLearnBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(AppConstants.KEY_LEARN_INDEX, 0);
            showingAnswer = savedInstanceState.getBoolean(AppConstants.KEY_LEARN_SHOWING_ANSWER, false);
        }

        viewModel = getMainViewModel();
        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            currentCards = cards == null ? Collections.emptyList() : cards;
            if (!currentCards.isEmpty() && currentIndex >= currentCards.size()) {
                currentIndex = 0;
            }
            renderCard();
        });

        binding.learnStudyCard.setOnClickListener(v -> toggleFlip());
        binding.btnLearnFlip.setOnClickListener(v -> toggleFlip());
        binding.btnLearnNext.setOnClickListener(v -> advanceCard());
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(AppConstants.KEY_LEARN_INDEX, currentIndex);
        outState.putBoolean(AppConstants.KEY_LEARN_SHOWING_ANSWER, showingAnswer);
    }

    private void toggleFlip() {
        if (currentCards.isEmpty() || isFlipping || binding == null) return;
        isFlipping = true;
        float scale = getResources().getDisplayMetrics().density;
        binding.learnStudyCard.setCameraDistance(8000f * scale);
        binding.learnStudyCard.animate()
                .rotationY(90f)
                .setDuration(150L)
                .withEndAction(() -> {
                    if (binding == null) {
                        isFlipping = false;
                        return;
                    }
                    showingAnswer = !showingAnswer;
                    renderCard();
                    binding.learnStudyCard.setRotationY(-90f);
                    binding.learnStudyCard.animate()
                            .rotationY(0f)
                            .setDuration(150L)
                            .withEndAction(() -> isFlipping = false)
                            .start();
                })
                .start();
    }

    private void advanceCard() {
        if (currentCards.isEmpty()) return;
        String category = currentCards.get(currentIndex).getCategory();
        viewModel.recordCardReviewed(category);
        currentIndex = (currentIndex + 1) % currentCards.size();
        showingAnswer = false;
        renderCard();
    }

    private void renderCard() {
        if (currentCards.isEmpty()) {
            binding.learnProgress.setText(getString(R.string.learn_progress, 0, 0));
            binding.learnCardText.setText(R.string.learn_empty);
            binding.learnSideLabel.setVisibility(View.INVISIBLE);
            binding.learnCardCategory.setVisibility(View.INVISIBLE);
            binding.learnCardExplanation.setVisibility(View.GONE);
            binding.btnLearnFlip.setEnabled(false);
            binding.btnLearnNext.setEnabled(false);
            return;
        }

        CardItem card = currentCards.get(currentIndex);
        binding.learnSideLabel.setVisibility(View.VISIBLE);
        binding.learnCardCategory.setVisibility(View.VISIBLE);
        binding.btnLearnFlip.setEnabled(true);
        binding.btnLearnNext.setEnabled(true);

        binding.learnCardBg.setBackgroundResource(CultureImageMapper.getRegionBackgroundRes(card.getCategory()));
        binding.learnCardIcon.setImageResource(CultureImageMapper.getTopicIconRes(card.getImageResName()));
        binding.learnProgress.setText(getString(R.string.learn_progress, currentIndex + 1, currentCards.size()));
        binding.learnSideLabel.setText(showingAnswer ? R.string.learn_side_answer : R.string.learn_side_question);
        binding.learnCardText.setText(showingAnswer ? card.getSubtitle() : card.getTitle());
        binding.learnCardCategory.setText(card.getCategory());
        binding.btnLearnFlip.setText(showingAnswer ? R.string.learn_btn_hide : R.string.learn_btn_reveal);

        if (showingAnswer && !TextUtils.isEmpty(card.getExplanation())) {
            binding.learnCardExplanation.setVisibility(View.VISIBLE);
            binding.learnCardExplanation.setText(card.getExplanation());
        } else {
            binding.learnCardExplanation.setVisibility(View.GONE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
