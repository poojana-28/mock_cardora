package com.cardora.app.ui.flashcards;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.AchievementRepository;
import com.cardora.app.data.repository.BookmarkRepository;
import com.cardora.app.databinding.FragmentFlashcardsBinding;
import com.cardora.app.ui.main.MainViewModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Flashcards screen powered by SQLite with regional category selection,
 * dedicated Saved/Bookmarked filter, smooth 3D card flip animation,
 * Previous/Next navigation, live bookmark toggle on card & list items,
 * and full state preservation.
 */
public class FlashcardsFragment extends BaseFragment {

    private static final String KEY_VIEWER_INDEX = "state_flashcards_viewer_index";
    private static final String KEY_VIEWER_ANSWER = "state_flashcards_viewer_answer";
    private static final String KEY_SEARCH_QUERY = "state_flashcards_search_query";
    private static final long FLIP_HALF_DURATION_MS = 150L;
    private static final long SLIDE_DURATION_MS = 180L;

    private FragmentFlashcardsBinding binding;
    private MainViewModel viewModel;
    private FlashcardAdapter adapter;
    private BookmarkRepository bookmarkRepository;
    private AchievementRepository achievementRepository;

    private List<CardItem> filteredCards = Collections.emptyList();
    private int currentIndex = 0;
    private boolean showingAnswer = false;
    private boolean isAnimating = false;
    private String currentQuery = "";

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

        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        bookmarkRepository = app.getBookmarkRepository();
        achievementRepository = app.getAchievementRepository();

        viewModel = getMainViewModel();
        adapter = new FlashcardAdapter(
                card -> {
                    int idx = filteredCards.indexOf(card);
                    if (idx >= 0) {
                        currentIndex = idx;
                        showingAnswer = false;
                        animateCardSlide(1f);
                        binding.flashcardsScrollView.smoothScrollTo(0, 0);
                        showMessage(view, getString(R.string.flashcards_card_tapped, card.getCategory()));
                    }
                },
                card -> toggleBookmarkForCard(card, view)
        );

        binding.flashcardsRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.flashcardsRecycler.setAdapter(adapter);

        float scale = getResources().getDisplayMetrics().density;
        binding.flashcardViewerCard.setCameraDistance(8000f * scale);

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_VIEWER_INDEX, 0);
            showingAnswer = savedInstanceState.getBoolean(KEY_VIEWER_ANSWER, false);
            currentQuery = savedInstanceState.getString(KEY_SEARCH_QUERY, "");
            if (!TextUtils.isEmpty(currentQuery)) {
                binding.flashcardsSearchInput.setText(currentQuery);
            }
            String restoredCategory = savedInstanceState.getString(
                    AppConstants.KEY_SELECTED_CATEGORY,
                    AppConstants.CATEGORY_ALL
            );
            viewModel.setSelectedCategory(restoredCategory);
        }

        setupListeners();

        viewModel.getSelectedCategory().observe(getViewLifecycleOwner(), category -> {
            syncFilterChip(category);
            loadCategoryCards(category, false);
        });

        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            String currentCategory = viewModel.getSelectedCategory().getValue();
            loadCategoryCards(currentCategory == null ? AppConstants.CATEGORY_ALL : currentCategory, true);
        });
    }

    private void setupListeners() {
        binding.filterChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String category = AppConstants.CATEGORY_ALL;
            if (checkedIds.contains(R.id.filter_saved)) {
                category = AppConstants.CATEGORY_SAVED;
            } else if (checkedIds.contains(R.id.filter_indian)) {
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
            if (!category.equalsIgnoreCase(viewModel.getSelectedCategory().getValue())) {
                currentIndex = 0;
                showingAnswer = false;
                viewModel.setSelectedCategory(category);
            }
        });

        binding.flashcardViewerCard.setOnClickListener(v -> flipCardAnimated());
        binding.btnFlashcardFlip.setOnClickListener(v -> flipCardAnimated());

        binding.btnFlashcardPrev.setOnClickListener(v -> {
            if (filteredCards.isEmpty() || isAnimating) return;
            currentIndex = (currentIndex - 1 + filteredCards.size()) % filteredCards.size();
            showingAnswer = false;
            animateCardSlide(-1f);
        });

        binding.btnFlashcardNext.setOnClickListener(v -> {
            if (filteredCards.isEmpty() || isAnimating) return;
            CardItem current = filteredCards.get(currentIndex);
            viewModel.recordCardReviewed(current.getCategory());
            currentIndex = (currentIndex + 1) % filteredCards.size();
            showingAnswer = false;
            animateCardSlide(1f);
        });

        binding.btnBookmarkCard.setOnClickListener(v -> {
            if (filteredCards.isEmpty()) return;
            toggleBookmarkForCard(filteredCards.get(currentIndex), v);
        });

        binding.flashcardsSearchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String updated = s == null ? "" : s.toString();
                if (!updated.equals(currentQuery)) {
                    currentQuery = updated;
                    currentIndex = 0;
                    showingAnswer = false;
                    String activeCategory = viewModel.getSelectedCategory().getValue();
                    loadCategoryCards(activeCategory == null ? AppConstants.CATEGORY_ALL : activeCategory, false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        binding.btnClearFilters.setOnClickListener(v -> {
            currentQuery = "";
            currentIndex = 0;
            showingAnswer = false;
            binding.flashcardsSearchInput.setText("");
            viewModel.setSelectedCategory(AppConstants.CATEGORY_ALL);
            syncFilterChip(AppConstants.CATEGORY_ALL);
            loadCategoryCards(AppConstants.CATEGORY_ALL, false);
            showMessage(v, R.string.flashcards_filters_cleared);
        });
    }

    private void toggleBookmarkForCard(@NonNull CardItem card, @NonNull View anchor) {
        boolean bookmarked = bookmarkRepository.toggleBookmark(card.getId());
        if (bookmarked && bookmarkRepository.getBookmarkCount() >= 2) {
            achievementRepository.unlockAchievement("ach-bookmarker");
        }
        showMessage(anchor, bookmarked ? R.string.bookmark_added : R.string.bookmark_removed);

        String activeCategory = viewModel.getSelectedCategory().getValue();
        if (AppConstants.CATEGORY_SAVED.equalsIgnoreCase(activeCategory)) {
            loadCategoryCards(AppConstants.CATEGORY_SAVED, true);
        } else {
            adapter.setBookmarkedIds(bookmarkRepository.getBookmarkedCardIds());
            if (!filteredCards.isEmpty() && filteredCards.get(currentIndex).getId().equals(card.getId())) {
                updateBookmarkIcon(bookmarked);
            }
        }
    }

    private void flipCardAnimated() {
        if (filteredCards.isEmpty() || isAnimating) return;
        isAnimating = true;

        binding.flashcardViewerCard.animate()
                .rotationY(90f)
                .setDuration(FLIP_HALF_DURATION_MS)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        if (binding == null) {
                            isAnimating = false;
                            return;
                        }
                        showingAnswer = !showingAnswer;
                        renderActiveCard();
                        binding.flashcardViewerCard.setRotationY(-90f);
                        binding.flashcardViewerCard.animate()
                                .rotationY(0f)
                                .setDuration(FLIP_HALF_DURATION_MS)
                                .setInterpolator(new AccelerateDecelerateInterpolator())
                                .setListener(new AnimatorListenerAdapter() {
                                    @Override
                                    public void onAnimationEnd(Animator animation) {
                                        isAnimating = false;
                                    }
                                })
                                .start();
                    }
                })
                .start();
    }

    private void animateCardSlide(float direction) {
        if (binding == null) return;
        isAnimating = true;
        float offset = direction * 64f;

        binding.flashcardViewerCard.animate()
                .translationX(-offset)
                .alpha(0.35f)
                .setDuration(SLIDE_DURATION_MS / 2)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        if (binding == null) {
                            isAnimating = false;
                            return;
                        }
                        renderActiveCard();
                        binding.flashcardViewerCard.setTranslationX(offset);
                        binding.flashcardViewerCard.animate()
                                .translationX(0f)
                                .alpha(1f)
                                .setDuration(SLIDE_DURATION_MS / 2)
                                .setListener(new AnimatorListenerAdapter() {
                                    @Override
                                    public void onAnimationEnd(Animator animation) {
                                        isAnimating = false;
                                    }
                                })
                                .start();
                    }
                })
                .start();
    }

    private void loadCategoryCards(@NonNull String category, boolean preserveIndex) {
        Set<String> bookmarkedIds = bookmarkRepository.getBookmarkedCardIds();

        if (AppConstants.CATEGORY_SAVED.equalsIgnoreCase(category)) {
            List<CardItem> saved = new ArrayList<>();
            for (CardItem item : viewModel.searchCards(currentQuery, AppConstants.CATEGORY_ALL)) {
                if (bookmarkedIds.contains(item.getId())) {
                    saved.add(item);
                }
            }
            filteredCards = saved;
        } else {
            filteredCards = viewModel.searchCards(currentQuery, category);
        }

        adapter.setBookmarkedIds(bookmarkedIds);
        adapter.submitList(filteredCards);

        int count = filteredCards.size();
        binding.flashcardsCount.setText(
                getResources().getQuantityString(R.plurals.card_count_summary, count, count)
        );

        boolean isEmpty = filteredCards.isEmpty();
        binding.flashcardsEmpty.setText(
                AppConstants.CATEGORY_SAVED.equalsIgnoreCase(category) && TextUtils.isEmpty(currentQuery.trim())
                        ? R.string.flashcards_saved_empty
                        : R.string.flashcards_empty
        );
        binding.flashcardsEmptyContainer.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.flashcardViewerCard.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.flashcardsProgressContainer.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.btnFlashcardFlip.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.flashcardsNavRow.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.deckListTitle.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.flashcardsRecycler.setVisibility(isEmpty ? View.GONE : View.VISIBLE);

        if (!isEmpty) {
            if (!preserveIndex || currentIndex >= count) {
                currentIndex = Math.min(currentIndex, count - 1);
                if (currentIndex < 0) currentIndex = 0;
            }
            renderActiveCard();
        }
    }

    private void renderActiveCard() {
        if (filteredCards.isEmpty() || binding == null) return;

        CardItem card = filteredCards.get(currentIndex);
        int total = filteredCards.size();

        binding.flashcardsProgressBar.setMax(total);
        binding.flashcardsProgressBar.setProgressCompat(currentIndex + 1, true);
        binding.flashcardsPositionText.setText(getString(R.string.learn_progress, currentIndex + 1, total));

        binding.flashcardViewerBg.setBackgroundResource(
                CultureImageMapper.getRegionBackgroundRes(card.getCategory())
        );
        binding.flashcardTopicIcon.setImageResource(
                CultureImageMapper.getTopicIconRes(card.getImageResName())
        );
        binding.flashcardRegionBadge.setText(card.getCategory());
        binding.flashcardSideBadge.setText(showingAnswer ? R.string.learn_side_answer : R.string.learn_side_question);
        binding.flashcardMainText.setText(showingAnswer ? card.getSubtitle() : card.getTitle());
        binding.flashcardTapHint.setText(showingAnswer ? R.string.flashcards_tap_hide_hint : R.string.flashcards_tap_hint);
        binding.btnFlashcardFlip.setText(showingAnswer ? R.string.learn_btn_hide : R.string.learn_btn_reveal);

        if (showingAnswer && !TextUtils.isEmpty(card.getExplanation())) {
            binding.flashcardExplanationText.setVisibility(View.VISIBLE);
            binding.flashcardExplanationText.setText(card.getExplanation());
        } else {
            binding.flashcardExplanationText.setVisibility(View.GONE);
        }

        updateBookmarkIcon(bookmarkRepository.isBookmarked(card.getId()));
    }

    private void updateBookmarkIcon(boolean bookmarked) {
        binding.btnBookmarkCard.setImageResource(
                bookmarked ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark_outline
        );
    }

    private void syncFilterChip(@NonNull String category) {
        if (AppConstants.CATEGORY_SAVED.equalsIgnoreCase(category)) {
            if (!binding.filterSaved.isChecked()) binding.filterSaved.setChecked(true);
        } else if (getString(R.string.filter_indian).equalsIgnoreCase(category)) {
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

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        String current = viewModel != null ? viewModel.getSelectedCategory().getValue() : AppConstants.CATEGORY_ALL;
        outState.putString(AppConstants.KEY_SELECTED_CATEGORY, current);
        outState.putInt(KEY_VIEWER_INDEX, currentIndex);
        outState.putBoolean(KEY_VIEWER_ANSWER, showingAnswer);
        outState.putString(KEY_SEARCH_QUERY, currentQuery);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
