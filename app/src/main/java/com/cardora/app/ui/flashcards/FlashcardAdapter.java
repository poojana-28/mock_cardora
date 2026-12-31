package com.cardora.app.ui.flashcards;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cardora.app.R;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.databinding.ItemFlashcardBinding;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Reusable ListAdapter rendering cultural flashcards with regional artwork,
 * category pill, question, answer, explanation, and live bookmark toggle.
 */
public class FlashcardAdapter extends ListAdapter<CardItem, FlashcardAdapter.CardViewHolder> {

    public interface OnCardClickListener {
        void onCardClick(@NonNull CardItem card);
    }

    public interface OnBookmarkToggleListener {
        void onBookmarkToggle(@NonNull CardItem card);
    }

    private final OnCardClickListener clickListener;
    @Nullable
    private final OnBookmarkToggleListener bookmarkListener;
    private Set<String> bookmarkedIds = Collections.emptySet();

    public FlashcardAdapter(@NonNull OnCardClickListener clickListener) {
        this(clickListener, null);
    }

    public FlashcardAdapter(
            @NonNull OnCardClickListener clickListener,
            @Nullable OnBookmarkToggleListener bookmarkListener
    ) {
        super(DIFF_CALLBACK);
        this.clickListener = clickListener;
        this.bookmarkListener = bookmarkListener;
    }

    public void setBookmarkedIds(@NonNull Set<String> ids) {
        this.bookmarkedIds = new HashSet<>(ids);
        notifyDataSetChanged();
    }

    private static final DiffUtil.ItemCallback<CardItem> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<CardItem>() {
                @Override
                public boolean areItemsTheSame(@NonNull CardItem oldItem, @NonNull CardItem newItem) {
                    return oldItem.getId().equals(newItem.getId());
                }

                @Override
                public boolean areContentsTheSame(@NonNull CardItem oldItem, @NonNull CardItem newItem) {
                    return oldItem.equals(newItem);
                }
            };

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFlashcardBinding binding = ItemFlashcardBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new CardViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        CardItem item = getItem(position);
        boolean isBookmarked = bookmarkedIds.contains(item.getId());
        holder.bind(item, isBookmarked, clickListener, bookmarkListener);
    }

    static class CardViewHolder extends RecyclerView.ViewHolder {

        private final ItemFlashcardBinding binding;

        CardViewHolder(@NonNull ItemFlashcardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(
                @NonNull CardItem item,
                boolean isBookmarked,
                @NonNull OnCardClickListener listener,
                @Nullable OnBookmarkToggleListener bookmarkListener
        ) {
            binding.itemCategory.setText(item.getCategory());
            binding.itemTitle.setText(item.getTitle());
            binding.itemSubtitle.setText(item.getSubtitle());

            if (TextUtils.isEmpty(item.getExplanation())) {
                binding.itemExplanation.setVisibility(View.GONE);
            } else {
                binding.itemExplanation.setVisibility(View.VISIBLE);
                binding.itemExplanation.setText(item.getExplanation());
            }

            binding.itemImageContainer.setBackgroundResource(
                    CultureImageMapper.getRegionBackgroundRes(item.getCategory())
            );
            binding.itemImageIcon.setImageResource(
                    CultureImageMapper.getTopicIconRes(item.getImageResName())
            );
            binding.itemImageIcon.setContentDescription(item.getCategory());

            binding.btnItemBookmark.setImageResource(
                    isBookmarked ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark_outline
            );
            if (bookmarkListener != null) {
                binding.btnItemBookmark.setVisibility(View.VISIBLE);
                binding.btnItemBookmark.setOnClickListener(v -> bookmarkListener.onBookmarkToggle(item));
            } else {
                binding.btnItemBookmark.setVisibility(View.GONE);
            }

            binding.getRoot().setOnClickListener(v -> listener.onCardClick(item));
        }
    }
}
