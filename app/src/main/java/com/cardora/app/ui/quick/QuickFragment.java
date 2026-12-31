package com.cardora.app.ui.quick;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.databinding.FragmentQuickBinding;
import com.cardora.app.ui.main.MainViewModel;

/**
 * Quick Add tab for creating flashcards rapidly.
 * Saves directly into the shared {@link MainViewModel} so Flashcards, Learn, and Profile update immediately.
 */
public class QuickFragment extends BaseFragment {

    private FragmentQuickBinding binding;
    private MainViewModel viewModel;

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

        viewModel = getMainViewModel();

        binding.btnQuickSave.setOnClickListener(v -> handleSave(v));
        binding.btnQuickClear.setOnClickListener(v -> clearForm());
    }

    private void handleSave(@NonNull View anchor) {
        CharSequence rawTitle = binding.quickTitleInput.getText();
        CharSequence rawAnswer = binding.quickAnswerInput.getText();
        String title = rawTitle == null ? "" : rawTitle.toString().trim();
        String answer = rawAnswer == null ? "" : rawAnswer.toString().trim();

        boolean valid = true;
        if (TextUtils.isEmpty(title)) {
            binding.quickTitleLayout.setError(getString(R.string.quick_error_title));
            valid = false;
        } else {
            binding.quickTitleLayout.setError(null);
        }

        if (TextUtils.isEmpty(answer)) {
            binding.quickAnswerLayout.setError(getString(R.string.quick_error_answer));
            valid = false;
        } else {
            binding.quickAnswerLayout.setError(null);
        }

        if (!valid) {
            return;
        }

        String category = getSelectedCategory();
        viewModel.addQuickCard(title, answer, category);
        clearForm();
        showMessage(anchor, getString(R.string.quick_saved_msg, title, category));
    }

    @NonNull
    private String getSelectedCategory() {
        int checkedId = binding.quickCategoryGroup.getCheckedChipId();
        if (checkedId == R.id.quick_chip_design) {
            return getString(R.string.filter_design);
        } else if (checkedId == R.id.quick_chip_getting_started) {
            return getString(R.string.filter_getting_started);
        }
        return getString(R.string.filter_android);
    }

    private void clearForm() {
        binding.quickTitleInput.setText("");
        binding.quickAnswerInput.setText("");
        binding.quickTitleLayout.setError(null);
        binding.quickAnswerLayout.setError(null);
        binding.quickChipAndroid.setChecked(true);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
