package com.cardora.app.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.data.model.ProfileStats;
import com.cardora.app.databinding.FragmentProfileBinding;
import com.cardora.app.ui.main.MainViewModel;

/**
 * Profile screen displaying studied cards, completed quizzes, correct/incorrect
 * answers, accuracy, overall learning progress, and achievements from SQLite.
 */
public class ProfileFragment extends BaseFragment {

    private FragmentProfileBinding binding;
    private AchievementAdapter achievementAdapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.statStudiedCards.statLabel.setText(R.string.profile_stat_cards);
        binding.statCompletedQuizzes.statLabel.setText(R.string.profile_stat_quizzes);
        binding.statCorrectAnswers.statLabel.setText(R.string.profile_stat_correct);
        binding.statIncorrectAnswers.statLabel.setText(R.string.profile_stat_incorrect);
        binding.statAccuracy.statLabel.setText(R.string.profile_stat_accuracy);
        binding.statBookmarks.statLabel.setText(R.string.profile_stat_bookmarks);

        achievementAdapter = new AchievementAdapter();
        binding.profileAchievementsRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.profileAchievementsRecycler.setAdapter(achievementAdapter);

        MainViewModel viewModel = getMainViewModel();
        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> refreshStats());
        viewModel.getReviewedCount().observe(getViewLifecycleOwner(), reviewed -> refreshStats());

        refreshStats();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && binding != null) {
            refreshStats();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (binding != null) {
            refreshStats();
        }
    }

    private void refreshStats() {
        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        app.syncAchievementsWithProgress();

        ProfileStats stats = new ProfileStats(
                app.getProgressRepository().getTotalReviewedCount(),
                app.getCardRepository().getCardCount(),
                app.getQuizRepository().getScoreCount(),
                app.getQuizRepository().getTotalCorrectAnswers(),
                app.getQuizRepository().getTotalQuestionsAnswered(),
                app.getBookmarkRepository().getBookmarkCount()
        );

        binding.profilePointsBadge.setText(
                getString(R.string.challenge_points_badge, app.getDailyChallengeManager().getTotalPoints())
        );

        int progressPct = stats.getOverallProgressPercentage();
        binding.profileOverallProgressBar.setMax(100);
        binding.profileOverallProgressBar.setProgressCompat(progressPct, true);
        binding.profileOverallProgressText.setText(
                getString(R.string.profile_progress_summary, stats.getStudiedCards(), stats.getTotalCards(), progressPct)
        );

        binding.statStudiedCards.statValue.setText(String.valueOf(stats.getStudiedCards()));
        binding.statCompletedQuizzes.statValue.setText(String.valueOf(stats.getCompletedQuizzes()));
        binding.statCorrectAnswers.statValue.setText(String.valueOf(stats.getCorrectAnswers()));
        binding.statIncorrectAnswers.statValue.setText(String.valueOf(stats.getIncorrectAnswers()));
        binding.statAccuracy.statValue.setText(getString(R.string.quiz_accuracy_percent, stats.getAccuracyPercentage()));
        binding.statBookmarks.statValue.setText(String.valueOf(stats.getSavedBookmarks()));

        achievementAdapter.submitList(app.getAchievementRepository().getAllAchievements());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
