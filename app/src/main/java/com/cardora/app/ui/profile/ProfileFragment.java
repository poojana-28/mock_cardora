package com.cardora.app.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.databinding.FragmentProfileBinding;
import com.cardora.app.ui.main.MainViewModel;

/**
 * Profile tab displaying live workspace stats using reusable stat cards.
 */
public class ProfileFragment extends BaseFragment {

    private FragmentProfileBinding binding;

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

        binding.statTotalCards.statLabel.setText(R.string.profile_stat_cards);
        binding.statReviewed.statLabel.setText(R.string.profile_stat_reviewed);

        MainViewModel viewModel = getMainViewModel();
        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            int count = cards == null ? 0 : cards.size();
            binding.statTotalCards.statValue.setText(String.valueOf(count));
        });

        viewModel.getReviewedCount().observe(getViewLifecycleOwner(), reviewed ->
                binding.statReviewed.statValue.setText(String.valueOf(reviewed == null ? 0 : reviewed))
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
