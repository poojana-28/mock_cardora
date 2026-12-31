package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.local.CulturalQuizSeedData;
import com.cardora.app.data.model.QuizQuestion;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Unit tests validating all 42 multiple-choice cultural quiz questions:
 * unique IDs, 4 distinct non-blank options, valid correct index, explanations,
 * regional coverage, and Easy/Medium/Hard difficulty levels.
 */
public class CulturalQuizSeedDataTest {

    @Test
    public void quizSeed_hasAtLeastFortyValidatedQuestions() {
        List<QuizQuestion> questions = CulturalQuizSeedData.getQuestions();
        assertTrue("Expected at least 40 quiz questions", questions.size() >= 40);
        assertEquals(42, questions.size());

        Set<String> validDifficulties = new HashSet<>(Arrays.asList(
                QuizQuestion.DIFFICULTY_EASY,
                QuizQuestion.DIFFICULTY_MEDIUM,
                QuizQuestion.DIFFICULTY_HARD
        ));
        Set<String> ids = new HashSet<>();

        for (QuizQuestion q : questions) {
            assertTrue("Duplicate quiz id: " + q.getId(), ids.add(q.getId()));
            assertFalse("Blank question for " + q.getId(), q.getQuestion().trim().isEmpty());
            assertFalse("Blank explanation for " + q.getId(), q.getExplanation().trim().isEmpty());
            assertTrue("Invalid difficulty for " + q.getId(), validDifficulties.contains(q.getDifficulty()));
            assertTrue("Correct index out of bounds for " + q.getId(),
                    q.getCorrectOptionIndex() >= 0 && q.getCorrectOptionIndex() <= 3);

            Set<String> options = new HashSet<>();
            for (int i = 0; i < 4; i++) {
                String option = q.getOptionAt(i).trim();
                assertFalse("Blank option " + i + " for " + q.getId(), option.isEmpty());
                assertTrue("Duplicate option in " + q.getId() + ": " + option, options.add(option.toLowerCase()));
            }
            assertEquals("Expected 4 unique options for " + q.getId(), 4, options.size());
        }
    }

    @Test
    public void quizSeed_coversAllSixRegionsAndAllDifficulties() {
        List<QuizQuestion> questions = CulturalQuizSeedData.getQuestions();

        for (String region : Arrays.asList("Indian", "Japanese", "Chinese", "African", "European", "American")) {
            long regionCount = questions.stream().filter(q -> region.equals(q.getCategory())).count();
            assertTrue("Region " + region + " should have >= 6 questions", regionCount >= 6);
        }

        for (String diff : Arrays.asList(
                QuizQuestion.DIFFICULTY_EASY,
                QuizQuestion.DIFFICULTY_MEDIUM,
                QuizQuestion.DIFFICULTY_HARD
        )) {
            long diffCount = questions.stream().filter(q -> diff.equals(q.getDifficulty())).count();
            assertTrue("Difficulty " + diff + " should have multiple questions", diffCount >= 6);
        }
    }
}
