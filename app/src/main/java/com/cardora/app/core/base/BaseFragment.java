package com.cardora.app.core.base;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.cardora.app.CardoraApp;
import com.cardora.app.ui.main.MainViewModel;
import com.google.android.material.snackbar.Snackbar;

/**
 * Shared base Fragment providing access to the activity-scoped {@link MainViewModel}
 * backed by Cardora's offline SQLite repositories.
 */
public abstract class BaseFragment extends Fragment {

    @NonNull
    protected MainViewModel getMainViewModel() {
        CardoraApp app = (CardoraApp) requireActivity().getApplication();
        return new ViewModelProvider(requireActivity(), new ViewModelProvider.Factory() {
            @NonNull
            @Override
            @SuppressWarnings("unchecked")
            public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
                if (modelClass.isAssignableFrom(MainViewModel.class)) {
                    return (T) new MainViewModel(
                            app.getCardRepository(),
                            app.getProgressRepository(),
                            app.getAchievementRepository()
                    );
                }
                throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
            }
        }).get(MainViewModel.class);
    }

    protected void showMessage(@NonNull View anchor, @NonNull String message) {
        Snackbar.make(anchor, message, Snackbar.LENGTH_SHORT).show();
    }

    protected void showMessage(@NonNull View anchor, @StringRes int messageRes) {
        Snackbar.make(anchor, messageRes, Snackbar.LENGTH_SHORT).show();
    }
}
