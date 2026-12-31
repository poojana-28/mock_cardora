package com.cardora.app.ui.quick;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.local.DailyChallengeManager;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.model.QuizScore;
import com.cardora.app.data.repository.QuizRepository;
import com.cardora.app.databinding.FragmentQuickBinding;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Interactive cultural multiple-choice quiz screen backed by SQLite QuizRepository.
 * Supports difficulty filtering, 4 labeled options, progress indicators, instant
 * color-coded selection feedback with explanations, score saving, and state preservation.
 */
public class QuickFragment extends BaseFragment {

    private static final String KEY_QUIZ_INDEX = "state_quiz_index";
    private static final String KEY_QUIZ_SCORE = "state_quiz_score";
    private static final String KEY_QUIZ_ANSWERED_COUNT = "state_quiz_answered_count";
    private static final String KEY_QUIZ_ANSWERED = "state_quiz_answered";
    private static final String KEY_QUIZ_SELECTED = "state_quiz_selected";
    private static final String KEY_QUIZ_FINISHED = "state_quiz_finished";
    private static final String KEY_QUIZ_DIFFICULTY = "state_quiz_difficulty";
    private static final String KEY_QUIZ_IS_CHALLENGE = "state_quiz_is_challenge";
    private static final String DIFF_ALL = "All";

    private FragmentQuickBinding binding;
    private QuizRepository quizRepository;
    private DailyChallengeManager dailyChallengeManager;
    private QuizScoreAdapter historyAdapter;
    private MaterialButton[] optionButtons;

    private List<QuizQuestion> questions = new ArrayList<>();
    private String selectedDifficulty = DIFF_ALL;
    private int currentIndex = 0;
    private int score = 0;
    private int answeredCount = 0;
    private boolean answeredCurrent = false;
    private int selectedOptionIndex = -1;
    private boolean quizFinished = false;
    private boolean isDailyChallengeMode = false;
    @Nullable
    private String pendingChallengeDifficulty = null;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentQuickBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        quizRepository = app.getQuizRepository();
        dailyChallengeManager = app.getDailyChallengeManager();

        optionButtons = new MaterialButton[]{
                binding.quizOptionA,
                binding.quizOptionB,
                binding.quizOptionC,
                binding.quizOptionD
        };

        historyAdapter = new QuizScoreAdapter();
        binding.quizHistoryRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.quizHistoryRecycler.setAdapter(historyAdapter);

        if (savedInstanceState != null) {
            selectedDifficulty = savedInstanceState.getString(KEY_QUIZ_DIFFICULTY, DIFF_ALL);
            currentIndex = savedInstanceState.getInt(KEY_QUIZ_INDEX, 0);
            score = savedInstanceState.getInt(KEY_QUIZ_SCORE, 0);
            answeredCount = savedInstanceState.getInt(KEY_QUIZ_ANSWERED_COUNT, 0);
            answeredCurrent = savedInstanceState.getBoolean(KEY_QUIZ_ANSWERED, false);
            selectedOptionIndex = savedInstanceState.getInt(KEY_QUIZ_SELECTED, -1);
            quizFinished = savedInstanceState.getBoolean(KEY_QUIZ_FINISHED, false);
            isDailyChallengeMode = savedInstanceState.getBoolean(KEY_QUIZ_IS_CHALLENGE, false);
        }

        setupListeners();
        if (pendingChallengeDifficulty != null) {
            String diff = pendingChallengeDifficulty;
            pendingChallengeDifficulty = null;
            startDailyChallenge(diff);
        } else if (isDailyChallengeMode) {
            questions = dailyChallengeManager.getTodayQuestions(quizRepository, selectedDifficulty);
            if (quizFinished) {
                showResultsView();
            } else if (!questions.isEmpty()) {
                if (currentIndex >= questions.size()) currentIndex = 0;
                renderQuestion();
            }
        } else {
            loadQuestions(selectedDifficulty, savedInstanceState != null);
        }
        refreshHistory();
    }

    private void setupListeners() {
        for (int i = 0; i < optionButtons.length; i++) {
            final int optionIdx = i;
            optionButtons[i].setOnClickListener(v -> onOptionSelected(optionIdx));
        }

        binding.btnQuizNext.setOnClickListener(v -> {
            if (currentIndex + 1 < questions.size()) {
                currentIndex++;
                answeredCurrent = false;
                selectedOptionIndex = -1;
                renderQuestion();
            } else {
                finishQuiz();
            }
        });

        binding.btnQuizRetry.setOnClickListener(v -> loadQuestions(selectedDifficulty, false));

        binding.quizDifficultyGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String diff = DIFF_ALL;
            if (checkedIds.contains(R.id.quiz_diff_easy)) {
                diff = QuizQuestion.DIFFICULTY_EASY;
            } else if (checkedIds.contains(R.id.quiz_diff_medium)) {
                diff = QuizQuestion.DIFFICULTY_MEDIUM;
            } else if (checkedIds.contains(R.id.quiz_diff_hard)) {
                diff = QuizQuestion.DIFFICULTY_HARD;
            }
            if (!diff.equals(selectedDifficulty) || isDailyChallengeMode) {
                isDailyChallengeMode = false;
                selectedDifficulty = diff;
                loadQuestions(diff, false);
            }
        });
    }

    /**
     * Launches today's randomized 3-question Daily Cultural Challenge for the given difficulty.
     * Safe to call before onViewCreated completes (queues difficulty until view is ready).
     */
    public void startDailyChallenge(@NonNull String difficulty) {
        if (binding == null) {
            pendingChallengeDifficulty = difficulty;
            return;
        }
        isDailyChallengeMode = true;
        selectedDifficulty = difficulty;
        questions = dailyChallengeManager.getTodayQuestions(quizRepository, difficulty);
        currentIndex = 0;
        score = 0;
        answeredCount = 0;
        answeredCurrent = false;
        selectedOptionIndex = -1;
        quizFinished = false;
        binding.quizEmpty.setVisibility(View.GONE);
        renderQuestion();
    }

    private void loadQuestions(@NonNull String difficulty, boolean preserveProgress) {
        if (DIFF_ALL.equalsIgnoreCase(difficulty)) {
            questions = new ArrayList<>(quizRepository.getAllQuestions());
        } else {
            questions = new ArrayList<>(quizRepository.getQuestionsByDifficulty(difficulty));
        }

        if (!preserveProgress) {
            currentIndex = 0;
            score = 0;
            answeredCount = 0;
            answeredCurrent = false;
            selectedOptionIndex = -1;
            quizFinished = false;
        }

        if (questions.isEmpty()) {
            binding.quizActiveContainer.setVisibility(View.GONE);
            binding.quizResultsCard.setVisibility(View.GONE);
            binding.quizEmpty.setVisibility(View.VISIBLE);
            return;
        }

        binding.quizEmpty.setVisibility(View.GONE);
        if (quizFinished) {
            showResultsView();
        } else {
            if (currentIndex >= questions.size()) currentIndex = 0;
            renderQuestion();
        }
    }

    private void renderQuestion() {
        QuizQuestion q = questions.get(currentIndex);
        int total = questions.size();

        binding.quizResultsCard.setVisibility(View.GONE);
        binding.quizActiveContainer.setVisibility(View.VISIBLE);

        binding.quizScoreBadge.setText(getString(R.string.quiz_score_badge, score));
        binding.quizQuestionNumber.setText(getString(R.string.quiz_question_number, currentIndex + 1, total));
        binding.quizDifficultyBadge.setText(q.getDifficulty());
        binding.quizProgressBar.setMax(total);
        binding.quizProgressBar.setProgressCompat(currentIndex + 1, true);

        binding.quizQuestionBg.setBackgroundResource(CultureImageMapper.getRegionBackgroundRes(q.getCategory()));
        binding.quizCategoryBadge.setText(
                isDailyChallengeMode
                        ? getString(R.string.challenge_mode_badge, q.getDifficulty())
                        : q.getCategory()
        );
        binding.quizQuestionText.setText(q.getQuestion());

        String[] prefixes = {"A. ", "B. ", "C. ", "D. "};
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(prefixes[i] + q.getOptionAt(i));
            optionButtons[i].setEnabled(!answeredCurrent);
            resetOptionStyle(optionButtons[i]);
        }

        if (answeredCurrent && selectedOptionIndex >= 0) {
            applyFeedbackStyles(q, selectedOptionIndex);
        } else {
            binding.quizFeedbackCard.setVisibility(View.GONE);
            binding.btnQuizNext.setVisibility(View.GONE);
        }
    }

    private void onOptionSelected(int index) {
        if (answeredCurrent || questions.isEmpty()) return;

        answeredCurrent = true;
        answeredCount++;
        selectedOptionIndex = index;
        QuizQuestion q = questions.get(currentIndex);
        if (q.isCorrect(index)) {
            score++;
        }
        binding.quizScoreBadge.setText(getString(R.string.quiz_score_badge, score));
        applyFeedbackStyles(q, index);
    }

    private void applyFeedbackStyles(@NonNull QuizQuestion q, int selectedIndex) {
        int correctIndex = q.getCorrectOptionIndex();
        boolean isCorrect = q.isCorrect(selectedIndex);

        int greenBg = ContextCompat.getColor(requireContext(), R.color.cardora_success_container);
        int greenStroke = ContextCompat.getColor(requireContext(), R.color.cardora_success);
        int redBg = ContextCompat.getColor(requireContext(), R.color.cardora_error_container);
        int redStroke = ContextCompat.getColor(requireContext(), R.color.cardora_error);

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setEnabled(false);
            if (i == correctIndex) {
                optionButtons[i].setBackgroundTintList(ColorStateList.valueOf(greenBg));
                optionButtons[i].setStrokeColor(ColorStateList.valueOf(greenStroke));
                optionButtons[i].setTextColor(greenStroke);
            } else if (i == selectedIndex && !isCorrect) {
                optionButtons[i].setBackgroundTintList(ColorStateList.valueOf(redBg));
                optionButtons[i].setStrokeColor(ColorStateList.valueOf(redStroke));
                optionButtons[i].setTextColor(redStroke);
            }
        }

        binding.quizFeedbackCard.setVisibility(View.VISIBLE);
        binding.quizFeedbackCard.setAlpha(0f);
        binding.quizFeedbackCard.setTranslationY(12f);
        binding.quizFeedbackCard.animate().alpha(1f).translationY(0f).setDuration(180L).start();
        binding.quizFeedbackTitle.setText(isCorrect ? R.string.quiz_feedback_correct : R.string.quiz_feedback_wrong);
        binding.quizFeedbackTitle.setTextColor(isCorrect ? greenStroke : redStroke);
        binding.quizFeedbackExplanation.setText(q.getExplanation());

        binding.btnQuizNext.setVisibility(View.VISIBLE);
        binding.btnQuizNext.setAlpha(0f);
        binding.btnQuizNext.animate().alpha(1f).setDuration(180L).start();
        binding.btnQuizNext.setText(
                currentIndex + 1 < questions.size() ? R.string.quiz_btn_next : R.string.quiz_btn_finish
        );
    }

    private void resetOptionStyle(@NonNull MaterialButton button) {
        int surface = ContextCompat.getColor(requireContext(), R.color.cardora_surface_container_lowest);
        int stroke = ContextCompat.getColor(requireContext(), R.color.cardora_outline_variant);
        int textColor = ContextCompat.getColor(requireContext(), R.color.cardora_on_surface);

        button.setBackgroundTintList(ColorStateList.valueOf(surface));
        button.setStrokeColor(ColorStateList.valueOf(stroke));
        button.setTextColor(textColor);
    }

    private void finishQuiz() {
        quizFinished = true;
        String label = isDailyChallengeMode ? "Challenge (" + selectedDifficulty + ")" : selectedDifficulty;
        quizRepository.recordScore(label, score, questions.size());

        if (isDailyChallengeMode) {
            int earned = dailyChallengeManager.completeChallengeIfEligible(
                    selectedDifficulty, score, answeredCount, questions.size()
            );
            if (earned > 0 && binding != null) {
                showMessage(binding.getRoot(), getString(R.string.challenge_earned_msg, earned));
            }
            isDailyChallengeMode = false;
        }
        ((CardoraApp) requireActivity().getApplication()).syncAchievementsWithProgress();

        refreshHistory();
        showResultsView();
    }

    private void showResultsView() {
        int total = questions.size();
        int pct = total == 0 ? 0 : Math.round((score * 100f) / total);
        int overallPct = quizRepository.getOverallAccuracyPercentage();
        int overallCorrect = quizRepository.getTotalCorrectAnswers();
        int overallTotal = quizRepository.getTotalQuestionsAnswered();

        binding.quizActiveContainer.setVisibility(View.GONE);
        binding.quizResultsCard.setVisibility(View.VISIBLE);
        binding.quizResultsScore.setText(getString(R.string.quiz_results_score, score, total, pct));
        binding.quizResultsOverall.setText(
                getString(R.string.quiz_results_overall, overallPct, overallCorrect, overallTotal)
        );
    }

    private void refreshHistory() {
        List<QuizScore> scores = quizRepository.getAllScores();
        historyAdapter.submitList(scores);
        boolean isEmpty = scores.isEmpty();
        binding.quizHistoryEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.quizHistoryRecycler.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_QUIZ_DIFFICULTY, selectedDifficulty);
        outState.putInt(KEY_QUIZ_INDEX, currentIndex);
        outState.putInt(KEY_QUIZ_SCORE, score);
        outState.putInt(KEY_QUIZ_ANSWERED_COUNT, answeredCount);
        outState.putBoolean(KEY_QUIZ_ANSWERED, answeredCurrent);
        outState.putInt(KEY_QUIZ_SELECTED, selectedOptionIndex);
        outState.putBoolean(KEY_QUIZ_FINISHED, quizFinished);
        outState.putBoolean(KEY_QUIZ_IS_CHALLENGE, isDailyChallengeMode);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
