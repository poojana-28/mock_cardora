package com.cardora.app.ui.main;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseActivity;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.databinding.ActivityMainBinding;
import com.cardora.app.ui.flashcards.FlashcardsFragment;
import com.cardora.app.ui.home.HomeFragment;
import com.cardora.app.ui.learn.LearnFragment;
import com.cardora.app.ui.profile.ProfileFragment;
import com.cardora.app.ui.quick.QuickFragment;

/**
 * Single-activity host for Cardora managing bottom navigation across Home,
 * Flashcards, Quick, Learn, and Profile while preserving each tab's state.
 */
public class MainActivity extends BaseActivity {

    private ActivityMainBinding binding;
    private MainViewModel viewModel;
    private AppTab currentTab = AppTab.HOME;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        initViewModel();

        if (savedInstanceState != null) {
            int savedTabId = savedInstanceState.getInt(AppConstants.KEY_ACTIVE_TAB_ID, AppTab.HOME.getMenuItemId());
            currentTab = AppTab.fromMenuItemId(savedTabId);
        } else {
            AppTab vmTab = viewModel.getActiveTab().getValue();
            currentTab = vmTab != null ? vmTab : AppTab.HOME;
        }

        setupBottomNavigation();
        selectTab(currentTab, true);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(AppConstants.KEY_ACTIVE_TAB_ID, currentTab.getMenuItemId());
    }

    private void initViewModel() {
        CardoraApp app = (CardoraApp) getApplication();
        viewModel = new ViewModelProvider(this, new ViewModelProvider.Factory() {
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

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            AppTab target = AppTab.fromMenuItemId(item.getItemId());
            selectTab(target, false);
            return true;
        });
        binding.bottomNavigation.setSelectedItemId(currentTab.getMenuItemId());
    }

    /**
     * Programmatically navigates to a top-level tab and syncs the BottomNavigationView.
     */
    public void navigateToTab(@NonNull AppTab tab) {
        if (binding != null && binding.bottomNavigation.getSelectedItemId() != tab.getMenuItemId()) {
            binding.bottomNavigation.setSelectedItemId(tab.getMenuItemId());
        } else {
            selectTab(tab, false);
        }
    }

    /**
     * Opens the Quick Quiz tab configured as today's randomized Daily Cultural Challenge.
     */
    public void launchDailyChallenge(@NonNull String difficulty) {
        navigateToTab(AppTab.QUICK);
        Fragment quickFragment = getSupportFragmentManager().findFragmentByTag(AppTab.QUICK.getTag());
        if (quickFragment instanceof QuickFragment qf) {
            qf.startDailyChallenge(difficulty);
        }
    }

    private void selectTab(@NonNull AppTab target, boolean forceUpdate) {
        if (!forceUpdate && target == currentTab && getSupportFragmentManager().findFragmentByTag(target.getTag()) != null) {
            return;
        }

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();

        for (AppTab tab : AppTab.values()) {
            Fragment existing = fm.findFragmentByTag(tab.getTag());
            if (tab == target) {
                if (existing == null) {
                    transaction.add(R.id.fragment_container, createFragmentForTab(tab), tab.getTag());
                } else {
                    transaction.show(existing);
                }
            } else if (existing != null && !existing.isHidden()) {
                transaction.hide(existing);
            }
        }

        transaction.setReorderingAllowed(true).commit();
        currentTab = target;
        viewModel.setActiveTab(target);
        binding.toolbar.setTitle(target.getToolbarTitleRes());
    }

    @NonNull
    private Fragment createFragmentForTab(@NonNull AppTab tab) {
        switch (tab) {
            case FLASHCARDS:
                return new FlashcardsFragment();
            case QUICK:
                return new QuickFragment();
            case LEARN:
                return new LearnFragment();
            case PROFILE:
                return new ProfileFragment();
            case HOME:
            default:
                return new HomeFragment();
        }
    }
}
