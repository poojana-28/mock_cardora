package com.cardora.app.ui.main;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.data.model.GlobalSearchResult;
import com.cardora.app.databinding.ItemGlobalSearchResultBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter rendering unified Global Search results across flashcards, categories,
 * cultural facts, and learning articles.
 */
public class GlobalSearchAdapter extends RecyclerView.Adapter<GlobalSearchAdapter.ResultViewHolder> {

    public interface OnResultClickListener {
        void onResultClick(@NonNull GlobalSearchResult result);
    }

    private final List<GlobalSearchResult> results = new ArrayList<>();
    private final OnResultClickListener listener;

    public GlobalSearchAdapter(@NonNull OnResultClickListener listener) {
        this.listener = listener;
    }

    public void submitList(@NonNull List<GlobalSearchResult> newResults) {
        results.clear();
        results.addAll(newResults);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ResultViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemGlobalSearchResultBinding binding = ItemGlobalSearchResultBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ResultViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ResultViewHolder holder, int position) {
        holder.bind(results.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    static class ResultViewHolder extends RecyclerView.ViewHolder {

        private final ItemGlobalSearchResultBinding binding;

        ResultViewHolder(@NonNull ItemGlobalSearchResultBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(@NonNull GlobalSearchResult item, @NonNull OnResultClickListener listener) {
            binding.globalResultType.setText(item.getType().getLabel());
            binding.globalResultCategory.setText(item.getCategory());
            binding.globalResultTitle.setText(item.getTitle());
            binding.globalResultSubtitle.setText(item.getSubtitle());
            binding.getRoot().setOnClickListener(v -> listener.onResultClick(item));
        }
    }
}
