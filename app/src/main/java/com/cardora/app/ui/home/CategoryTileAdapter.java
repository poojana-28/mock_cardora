package com.cardora.app.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.R;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.Category;
import com.cardora.app.databinding.ItemCategoryTileBinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Reusable adapter rendering Cardora's 6 cultural category tiles with live card counts.
 */
public class CategoryTileAdapter extends RecyclerView.Adapter<CategoryTileAdapter.TileViewHolder> {

    public interface OnCategoryClickListener {
        void onCategoryClick(@NonNull Category category);
    }

    private final List<Category> categories = new ArrayList<>();
    private Map<String, Integer> cardCounts = Collections.emptyMap();
    private final OnCategoryClickListener listener;

    public CategoryTileAdapter(@NonNull OnCategoryClickListener listener) {
        this.listener = listener;
    }

    public void submitData(@NonNull List<Category> newCategories, @NonNull Map<String, Integer> counts) {
        categories.clear();
        categories.addAll(newCategories);
        cardCounts = counts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryTileBinding binding = ItemCategoryTileBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TileViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TileViewHolder holder, int position) {
        Category category = categories.get(position);
        int count = cardCounts.getOrDefault(category.getName(), 0);
        holder.bind(category, count, listener);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class TileViewHolder extends RecyclerView.ViewHolder {

        private final ItemCategoryTileBinding binding;

        TileViewHolder(@NonNull ItemCategoryTileBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(@NonNull Category category, int count, @NonNull OnCategoryClickListener listener) {
            binding.categoryTileName.setText(category.getName());
            binding.categoryTileCount.setText(
                    binding.getRoot().getResources().getQuantityString(R.plurals.card_count_short, count, count)
            );
            binding.categoryTileBg.setBackgroundResource(
                    CultureImageMapper.getRegionBackgroundRes(category.getName())
            );
            binding.categoryTileIcon.setImageResource(
                    CultureImageMapper.getRegionIconRes(category.getName())
            );
            binding.categoryTileIcon.setContentDescription(category.getName());
            binding.getRoot().setOnClickListener(v -> listener.onCategoryClick(category));
        }
    }
}
