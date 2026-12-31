package com.cardora.app.ui.learn;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.R;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CulturalArticle;
import com.cardora.app.databinding.ItemCulturalArticleBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter rendering offline cultural articles inside the Learn section.
 */
public class CulturalArticleAdapter extends RecyclerView.Adapter<CulturalArticleAdapter.ArticleViewHolder> {

    public interface OnArticleClickListener {
        void onArticleClick(@NonNull CulturalArticle article);
    }

    private final List<CulturalArticle> articles = new ArrayList<>();
    private final OnArticleClickListener listener;

    public CulturalArticleAdapter(@NonNull OnArticleClickListener listener) {
        this.listener = listener;
    }

    public void submitList(@NonNull List<CulturalArticle> newArticles) {
        articles.clear();
        articles.addAll(newArticles);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCulturalArticleBinding binding = ItemCulturalArticleBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ArticleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        holder.bind(articles.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return articles.size();
    }

    static class ArticleViewHolder extends RecyclerView.ViewHolder {

        private final ItemCulturalArticleBinding binding;

        ArticleViewHolder(@NonNull ItemCulturalArticleBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(@NonNull CulturalArticle article, @NonNull OnArticleClickListener listener) {
            binding.articleBannerBg.setBackgroundResource(
                    CultureImageMapper.getRegionBackgroundRes(article.getCountry())
            );
            binding.articleTopicIcon.setImageResource(
                    CultureImageMapper.getTopicIconRes(article.getImageResName())
            );
            binding.articleCountryPill.setText(article.getCountry());
            binding.articleTopicPill.setText(article.getTopic());
            binding.articleReadTime.setText(
                    binding.getRoot().getContext().getString(R.string.learn_read_time, article.getReadTimeMinutes())
            );
            binding.articleTitle.setText(article.getTitle());
            binding.articleSummary.setText(article.getSummary());
            binding.getRoot().setOnClickListener(v -> listener.onArticleClick(article));
        }
    }
}
