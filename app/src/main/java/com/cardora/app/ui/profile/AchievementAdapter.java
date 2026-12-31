package com.cardora.app.ui.profile;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.R;
import com.cardora.app.data.model.Achievement;
import com.cardora.app.databinding.ItemAchievementBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter displaying Cardora learner achievements from SQLite.
 */
public class AchievementAdapter extends RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder> {

    private final List<Achievement> items = new ArrayList<>();

    public void submitList(@NonNull List<Achievement> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AchievementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAchievementBinding binding = ItemAchievementBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new AchievementViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AchievementViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class AchievementViewHolder extends RecyclerView.ViewHolder {

        private final ItemAchievementBinding binding;

        AchievementViewHolder(@NonNull ItemAchievementBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(@NonNull Achievement achievement) {
            boolean unlocked = achievement.isUnlocked();
            binding.achievementTitle.setText(achievement.getTitle());
            binding.achievementDescription.setText(achievement.getDescription());
            binding.achievementStatus.setText(
                    unlocked ? R.string.profile_achievement_unlocked : R.string.profile_achievement_locked
            );
            int textColor = ContextCompat.getColor(
                    binding.getRoot().getContext(),
                    unlocked ? R.color.cardora_success : R.color.cardora_on_surface_variant
            );
            binding.achievementStatus.setTextColor(textColor);
            binding.getRoot().setAlpha(unlocked ? 1f : 0.72f);
        }
    }
}
