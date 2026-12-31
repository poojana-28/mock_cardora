package com.cardora.app.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.local.DailyChallengeManager;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.databinding.FragmentHomeBinding;
import com.cardora.app.ui.flashcards.FlashcardAdapter;
import com.cardora.app.ui.main.MainActivity;
import com.cardora.app.ui.main.MainViewModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Home Dashboard connected to Cardora's SQLite repositories:
 * Daily Cultural Fact, Learning Statistics, Navigation Shortcuts,
 * Explore Categories grid, and Featured Cultural Cards.
 */
public class HomeFragment extends BaseFragment {

    private static final int FEATURED_COUNT = 3;

    private FragmentHomeBinding binding;
    private MainViewModel viewModel;
    private CategoryTileAdapter categoryAdapter;
    private FlashcardAdapter featuredAdapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = getMainViewModel();
        setupStatLabels();
        setupRecyclerViews();
        setupShortcuts();

        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> refreshDashboard(cards));
        viewModel.getReviewedCount().observe(getViewLifecycleOwner(), reviewed -> refreshStatsOnly());
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && binding != null) {
            List<CardItem> current = viewModel.getCards().getValue();
            if (current != null) {
                refreshDashboard(current);
            }
        }
    }

    private void setupStatLabels() {
        binding.statCards.statLabel.setText(R.string.stat_cards_label);
        binding.statReviewed.statLabel.setText(R.string.stat_reviewed_label);
        binding.statBadges.statLabel.setText(R.string.stat_badges_label);
    }

    private void setupRecyclerViews() {
        categoryAdapter = new CategoryTileAdapter(category -> {
            viewModel.setSelectedCategory(category.getName());
            navigateTo(AppTab.FLASHCARDS);
        });
        binding.categoriesRecycler.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        binding.categoriesRecycler.setAdapter(categoryAdapter);

        featuredAdapter = new FlashcardAdapter(card -> {
            viewModel.setSelectedCategory(card.getCategory());
            navigateTo(AppTab.FLASHCARDS);
        });
        binding.featuredRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.featuredRecycler.setAdapter(featuredAdapter);
    }

    private void setupShortcuts() {
        binding.btnStudyDaily.setOnClickListener(v -> navigateTo(AppTab.LEARN));
        binding.shortcutFlashcards.setOnClickListener(v -> {
            viewModel.setSelectedCategory(AppConstants.CATEGORY_ALL);
            navigateTo(AppTab.FLASHCARDS);
        });
        binding.shortcutQuick.setOnClickListener(v -> navigateTo(AppTab.QUICK));
        binding.shortcutLearn.setOnClickListener(v -> navigateTo(AppTab.LEARN));
        binding.shortcutProfile.setOnClickListener(v -> navigateTo(AppTab.PROFILE));

        binding.btnSeeAllCategories.setOnClickListener(v -> {
            viewModel.setSelectedCategory(AppConstants.CATEGORY_ALL);
            navigateTo(AppTab.FLASHCARDS);
        });
        binding.btnSeeAllFeatured.setOnClickListener(v -> {
            viewModel.setSelectedCategory(AppConstants.CATEGORY_ALL);
            navigateTo(AppTab.FLASHCARDS);
        });

        binding.btnChallengeEasy.setOnClickListener(v -> launchChallenge(QuizQuestion.DIFFICULTY_EASY, v));
        binding.btnChallengeMedium.setOnClickListener(v -> launchChallenge(QuizQuestion.DIFFICULTY_MEDIUM, v));
        binding.btnChallengeHard.setOnClickListener(v -> launchChallenge(QuizQuestion.DIFFICULTY_HARD, v));
    }

    private void launchChallenge(@NonNull String difficulty, @NonNull View anchor) {
        DailyChallengeManager manager = ((CardoraApp) requireActivity().getApplication()).getDailyChallengeManager();
        if (manager.isCompletedToday(difficulty)) {
            showMessage(anchor, R.string.challenge_already_done);
            return;
        }
        if (getActivity() instanceof MainActivity mainActivity) {
            mainActivity.launchDailyChallenge(difficulty);
        }
    }

    private void refreshDashboard(@Nullable List<CardItem> cards) {
        List<CardItem> safeCards = cards == null ? new ArrayList<>() : cards;
        int totalCards = safeCards.size();

        binding.cardCountText.setText(
                getResources().getQuantityString(R.plurals.card_count_summary, totalCards, totalCards)
        );

        // Daily Cultural Fact (deterministic by day of year so it stays consistent all day offline)
        if (!safeCards.isEmpty()) {
            int dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR);
            CardItem daily = safeCards.get(dayOfYear % safeCards.size());
            binding.cardTitle.setText(daily.getTitle());
            binding.cardSubtitle.setText(daily.getSubtitle());
            binding.dailyFactExplanation.setText(daily.getExplanation());
            binding.dailyFactBg.setBackgroundResource(
                    CultureImageMapper.getRegionBackgroundRes(daily.getCategory())
            );
            binding.dailyFactIcon.setImageResource(
                    CultureImageMapper.getTopicIconRes(daily.getImageResName())
            );
        }

        // Category counts from live SQLite card list
        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        List<Category> categories = app.getCategoryRepository().getAllCategories();
        Map<String, Integer> counts = new HashMap<>();
        for (CardItem item : safeCards) {
            counts.put(item.getCategory(), counts.getOrDefault(item.getCategory(), 0) + 1);
        }
        categoryAdapter.submitData(categories, counts);

        // Featured Cards (up to 3 diverse regional cards)
        List<CardItem> featured = pickDiverseFeatured(safeCards, FEATURED_COUNT);
        featuredAdapter.submitList(featured);

        refreshStatsOnly();
    }

    private void refreshStatsOnly() {
        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        int totalCards = app.getCardRepository().getCardCount();
        int reviewed = app.getProgressRepository().getTotalReviewedCount();
        int unlocked = app.getAchievementRepository().getUnlockedCount();

        binding.statCards.statValue.setText(String.valueOf(totalCards));
        binding.statReviewed.statValue.setText(String.valueOf(reviewed));
        binding.statBadges.statValue.setText(String.valueOf(unlocked));

        DailyChallengeManager challenges = app.getDailyChallengeManager();
        binding.challengePointsBadge.setText(getString(R.string.challenge_points_badge, challenges.getTotalPoints()));
        updateChallengeButton(binding.btnChallengeEasy, QuizQuestion.DIFFICULTY_EASY,
                getString(R.string.challenge_easy_cta), challenges.isCompletedToday(QuizQuestion.DIFFICULTY_EASY));
        updateChallengeButton(binding.btnChallengeMedium, QuizQuestion.DIFFICULTY_MEDIUM,
                getString(R.string.challenge_medium_cta), challenges.isCompletedToday(QuizQuestion.DIFFICULTY_MEDIUM));
        updateChallengeButton(binding.btnChallengeHard, QuizQuestion.DIFFICULTY_HARD,
                getString(R.string.challenge_hard_cta), challenges.isCompletedToday(QuizQuestion.DIFFICULTY_HARD));
    }

    private void updateChallengeButton(
            @NonNull android.widget.Button button,
            @NonNull String difficulty,
            @NonNull String defaultText,
            boolean completed
    ) {
        button.setText(completed ? getString(R.string.challenge_done_label, difficulty) : defaultText);
        button.setAlpha(completed ? 0.65f : 1f);
    }

    @NonNull
    private List<CardItem> pickDiverseFeatured(@NonNull List<CardItem> cards, int maxCount) {
        List<CardItem> result = new ArrayList<>();
        List<String> seenCategories = new ArrayList<>();
        for (CardItem card : cards) {
            if (!seenCategories.contains(card.getCategory())) {
                result.add(card);
                seenCategories.add(card.getCategory());
                if (result.size() == maxCount) break;
            }
        }
        return result;
    }

    private void navigateTo(@NonNull AppTab tab) {
        if (getActivity() instanceof MainActivity mainActivity) {
            mainActivity.navigateToTab(tab);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
