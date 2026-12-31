package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import com.cardora.app.core.utils.CultureImageMapper;

import org.junit.Test;

/**
 * Unit tests verifying regional background, emblem icon, and topic icon mappings
 * including safe fallback behavior for unknown keys.
 */
public class CultureImageMapperTest {

    @Test
    public void regionMappings_returnDistinctIconsAndBackgrounds() {
        assertEquals(R.drawable.ic_region_indian, CultureImageMapper.getRegionIconRes("Indian"));
        assertEquals(R.drawable.ic_region_japanese, CultureImageMapper.getRegionIconRes("Japanese"));
        assertEquals(R.drawable.ic_region_chinese, CultureImageMapper.getRegionIconRes("Chinese"));
        assertEquals(R.drawable.ic_region_african, CultureImageMapper.getRegionIconRes("African"));
        assertEquals(R.drawable.ic_region_european, CultureImageMapper.getRegionIconRes("European"));
        assertEquals(R.drawable.ic_region_american, CultureImageMapper.getRegionIconRes("American"));

        assertNotEquals(
                CultureImageMapper.getRegionBackgroundRes("Indian"),
                CultureImageMapper.getRegionBackgroundRes("Japanese")
        );
    }

    @Test
    public void topicAndUnknownMappings_resolveSafely() {
        assertEquals(R.drawable.ic_culture_festival, CultureImageMapper.getTopicIconRes(CultureImageMapper.ICON_FESTIVAL));
        assertEquals(R.drawable.ic_culture_food, CultureImageMapper.getTopicIconRes(CultureImageMapper.ICON_FOOD));
        assertEquals(R.drawable.ic_culture_clothing, CultureImageMapper.getTopicIconRes(CultureImageMapper.ICON_CLOTHING));
        assertEquals(R.drawable.ic_culture_art, CultureImageMapper.getTopicIconRes(CultureImageMapper.ICON_ART));
        assertEquals(R.drawable.ic_culture_heritage, CultureImageMapper.getTopicIconRes("unknown_key"));
        assertEquals(R.drawable.bg_hero_gradient, CultureImageMapper.getRegionBackgroundRes("unknown_region"));
    }
}
