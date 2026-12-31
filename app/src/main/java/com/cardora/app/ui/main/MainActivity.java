package com.cardora.app.ui.main;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.core.base.BaseActivity;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.data.local.CulturalArticlesData;
import com.cardora.app.data.local.GlobalSearchEngine;
import com.cardora.app.data.model.GlobalSearchResult;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.databinding.ActivityMainBinding;
import com.cardora.app.databinding.DialogGlobalSearchBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;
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

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_global_search) {
            showGlobalSearchDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showGlobalSearchDialog() {
        CardoraApp app = (CardoraApp) getApplication();
        DialogGlobalSearchBinding dialogBinding = DialogGlobalSearchBinding.inflate(getLayoutInflater());

        final AlertDialog[] dialogHolder = new AlertDialog[1];
        GlobalSearchAdapter adapter = new GlobalSearchAdapter(result -> {
            if (dialogHolder[0] != null) {
                dialogHolder[0].dismiss();
            }
            navigateFromSearchResult(result);
        });

        dialogBinding.globalSearchRecycler.setLayoutManager(new LinearLayoutManager(this));
        dialogBinding.globalSearchRecycler.setAdapter(adapter);

        dialogBinding.globalSearchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String raw = s == null ? "" : s.toString();
                if (raw.trim().isEmpty()) {
                    adapter.submitList(java.util.Collections.emptyList());
                    dialogBinding.globalSearchStatus.setText(R.string.global_search_prompt);
                    return;
                }

                List<GlobalSearchResult> results = GlobalSearchEngine.search(
                        raw,
                        app.getCategoryRepository().getAllCategories(),
                        app.getCardRepository().getAllCards(),
                        CulturalArticlesData.getArticles()
                );
                adapter.submitList(results);
                if (results.isEmpty()) {
                    dialogBinding.globalSearchStatus.setText(getString(R.string.global_search_empty, raw.trim()));
                } else {
                    dialogBinding.globalSearchStatus.setText(
                            getResources().getQuantityString(R.plurals.global_search_count, results.size(), results.size())
                    );
                }
            }
        });

        dialogHolder[0] = new MaterialAlertDialogBuilder(this)
                .setView(dialogBinding.getRoot())
                .setNegativeButton(R.string.learn_close, null)
                .create();
        dialogHolder[0].show();
    }

    private void navigateFromSearchResult(@NonNull GlobalSearchResult result) {
        switch (result.getType()) {
            case CATEGORY:
            case FLASHCARD:
                viewModel.setSelectedCategory(result.getCategory());
                navigateToTab(AppTab.FLASHCARDS);
                break;
            case CULTURAL_FACT:
            case ARTICLE:
            default:
                navigateToTab(AppTab.LEARN);
                break;
        }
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
     * Commits pending fragment transactions so QuickFragment is always ready on first visit.
     */
    public void launchDailyChallenge(@NonNull String difficulty) {
        navigateToTab(AppTab.QUICK);
        FragmentManager fm = getSupportFragmentManager();
        fm.executePendingTransactions();
        Fragment quickFragment = fm.findFragmentByTag(AppTab.QUICK.getTag());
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
        if (!forceUpdate) {
            transaction.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
        }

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
