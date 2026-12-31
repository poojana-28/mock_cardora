package com.cardora.app.ui.home;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.databinding.FragmentHomeBinding;
import com.cardora.app.ui.main.MainViewModel;

/**
 * Home tab showcasing Cardora's Material 3 light theme palette,
 * typography scale, shapes, and interactive reusable components.
 */
public class HomeFragment extends BaseFragment {

    private FragmentHomeBinding binding;
    private MainViewModel viewModel;
    private String defaultTitle = "";

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = getMainViewModel();
        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            if (cards != null && !cards.isEmpty()) {
                CardItem featured = cards.get(0);
                defaultTitle = featured.getTitle();
                binding.cardTitle.setText(featured.getTitle());
                binding.cardSubtitle.setText(featured.getSubtitle());
                binding.cardCountText.setText(
                        getResources().getQuantityString(R.plurals.card_count_summary, cards.size(), cards.size())
                );
            }
        });

        setupInteractiveShowcase();
    }

    private void setupInteractiveShowcase() {
        binding.btnPrimary.setOnClickListener(v -> {
            CharSequence raw = binding.previewInputEdit.getText();
            String trimmed = raw == null ? "" : raw.toString().trim();

            if (TextUtils.isEmpty(trimmed)) {
                binding.previewInputLayout.setError(getString(R.string.input_error_empty));
                return;
            }

            binding.previewInputLayout.setError(null);
            binding.cardTitle.setText(trimmed);
            showMessage(v, getString(R.string.msg_primary_applied, trimmed));
        });

        binding.btnTonal.setOnClickListener(v -> showMessage(v, R.string.msg_tonal_clicked));

        binding.btnOutlined.setOnClickListener(v -> {
            binding.previewInputEdit.setText("");
            binding.previewInputLayout.setError(null);
            if (!TextUtils.isEmpty(defaultTitle)) {
                binding.cardTitle.setText(defaultTitle);
            }
            binding.chipIndigo.setChecked(true);
            showMessage(v, R.string.msg_outlined_clicked);
        });

        binding.themeChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chip_purple)) {
                binding.cardCategory.setText(R.string.chip_purple);
            } else if (checkedIds.contains(R.id.chip_lavender)) {
                binding.cardCategory.setText(R.string.chip_lavender);
            } else {
                binding.cardCategory.setText(R.string.home_hero_badge);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
