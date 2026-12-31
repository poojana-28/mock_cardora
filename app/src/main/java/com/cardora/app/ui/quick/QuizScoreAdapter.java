package com.cardora.app.ui.quick;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.R;
import com.cardora.app.data.model.QuizScore;
import com.cardora.app.databinding.ItemQuizScoreBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Adapter rendering past quiz sessions and accuracy percentages from SQLite.
 */
public class QuizScoreAdapter extends RecyclerView.Adapter<QuizScoreAdapter.ScoreViewHolder> {

    private final List<QuizScore> scores = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MMM d, h:mm a", Locale.getDefault());

    public void submitList(@NonNull List<QuizScore> newScores) {
        scores.clear();
        scores.addAll(newScores);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ScoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemQuizScoreBinding binding = ItemQuizScoreBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ScoreViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ScoreViewHolder holder, int position) {
        holder.bind(scores.get(position), dateFormat);
    }

    @Override
    public int getItemCount() {
        return scores.size();
    }

    static class ScoreViewHolder extends RecyclerView.ViewHolder {

        private final ItemQuizScoreBinding binding;

        ScoreViewHolder(@NonNull ItemQuizScoreBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(@NonNull QuizScore item, @NonNull SimpleDateFormat dateFormat) {
            String title = binding.getRoot().getContext().getString(
                    R.string.quiz_history_item_format,
                    item.getCategory(),
                    item.getCorrectCount(),
                    item.getTotalQuestions()
            );
            binding.scoreItemTitle.setText(title);
            binding.scoreItemDate.setText(dateFormat.format(new Date(item.getTakenAt())));
            binding.scoreItemAccuracy.setText(
                    binding.getRoot().getContext().getString(R.string.quiz_accuracy_percent, item.getPercentage())
            );
        }
    }
}
