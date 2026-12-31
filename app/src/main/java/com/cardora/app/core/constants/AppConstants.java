package com.cardora.app.core.constants;

/**
 * Centralized application-wide constants.
 */
public final class AppConstants {

    public static final String APP_NAME = "Cardora";
    public static final String PREFS_NAME = "cardora_prefs";

    // SavedInstanceState keys
    public static final String KEY_ACTIVE_TAB_ID = "state_active_tab_id";
    public static final String KEY_LEARN_INDEX = "state_learn_index";
    public static final String KEY_LEARN_SHOWING_ANSWER = "state_learn_showing_answer";
    public static final String KEY_SELECTED_CATEGORY = "state_selected_category";

    // Deck / Category constants
    public static final String CATEGORY_ALL = "All";
    public static final String CATEGORY_SAVED = "Saved";

    private AppConstants() {
        // Prevent instantiation
    }
}
