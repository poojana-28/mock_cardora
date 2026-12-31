package com.cardora.app.core.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

import com.cardora.app.R;

/**
 * Defines Cardora's five top-level bottom navigation destinations.
 */
public enum AppTab {
    HOME(R.id.nav_home, "tab_home", R.string.nav_home, R.string.title_home),
    FLASHCARDS(R.id.nav_flashcards, "tab_flashcards", R.string.nav_flashcards, R.string.title_flashcards),
    QUICK(R.id.nav_quick, "tab_quick", R.string.nav_quick, R.string.title_quick),
    LEARN(R.id.nav_learn, "tab_learn", R.string.nav_learn, R.string.title_learn),
    PROFILE(R.id.nav_profile, "tab_profile", R.string.nav_profile, R.string.title_profile);

    @IdRes
    private final int menuItemId;
    private final String tag;
    @StringRes
    private final int labelRes;
    @StringRes
    private final int toolbarTitleRes;

    AppTab(@IdRes int menuItemId, @NonNull String tag, @StringRes int labelRes, @StringRes int toolbarTitleRes) {
        this.menuItemId = menuItemId;
        this.tag = tag;
        this.labelRes = labelRes;
        this.toolbarTitleRes = toolbarTitleRes;
    }

    @IdRes
    public int getMenuItemId() {
        return menuItemId;
    }

    @NonNull
    public String getTag() {
        return tag;
    }

    @StringRes
    public int getLabelRes() {
        return labelRes;
    }

    @StringRes
    public int getToolbarTitleRes() {
        return toolbarTitleRes;
    }

    @NonNull
    public static AppTab fromMenuItemId(@IdRes int itemId) {
        for (AppTab tab : values()) {
            if (tab.menuItemId == itemId) {
                return tab;
            }
        }
        return HOME;
    }
}
