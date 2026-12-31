package com.cardora.app.core.utils;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;

import com.cardora.app.R;

/**
 * Maps local cultural image keys and region categories to offline drawable resources.
 */
public final class CultureImageMapper {

    public static final String ICON_FESTIVAL = "ic_culture_festival";
    public static final String ICON_FOOD = "ic_culture_food";
    public static final String ICON_CLOTHING = "ic_culture_clothing";
    public static final String ICON_ART = "ic_culture_art";
    public static final String ICON_HERITAGE = "ic_culture_heritage";

    private CultureImageMapper() {
        // Prevent instantiation
    }

    @DrawableRes
    public static int getTopicIconRes(@NonNull String imageKey) {
        switch (imageKey) {
            case ICON_FESTIVAL:
                return R.drawable.ic_culture_festival;
            case ICON_FOOD:
                return R.drawable.ic_culture_food;
            case ICON_CLOTHING:
                return R.drawable.ic_culture_clothing;
            case ICON_ART:
                return R.drawable.ic_culture_art;
            case ICON_HERITAGE:
            default:
                return R.drawable.ic_culture_heritage;
        }
    }

    @DrawableRes
    public static int getRegionIconRes(@NonNull String category) {
        switch (category.toLowerCase()) {
            case "indian":
                return R.drawable.ic_region_indian;
            case "japanese":
                return R.drawable.ic_region_japanese;
            case "chinese":
                return R.drawable.ic_region_chinese;
            case "african":
                return R.drawable.ic_region_african;
            case "european":
                return R.drawable.ic_region_european;
            case "american":
                return R.drawable.ic_region_american;
            default:
                return R.drawable.ic_culture_heritage;
        }
    }

    @DrawableRes
    public static int getRegionBackgroundRes(@NonNull String category) {
        switch (category.toLowerCase()) {
            case "indian":
                return R.drawable.bg_culture_indian;
            case "japanese":
                return R.drawable.bg_culture_japanese;
            case "chinese":
                return R.drawable.bg_culture_chinese;
            case "african":
                return R.drawable.bg_culture_african;
            case "european":
                return R.drawable.bg_culture_european;
            case "american":
                return R.drawable.bg_culture_american;
            default:
                return R.drawable.bg_hero_gradient;
        }
    }
}
