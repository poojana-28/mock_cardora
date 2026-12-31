package com.cardora.app.data.local;

import androidx.annotation.NonNull;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CulturalArticle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Curated offline library of cultural articles, interesting facts, and educational
 * materials organized by country/region and topic.
 */
public final class CulturalArticlesData {

    public static final String TOPIC_ALL = "All Topics";
    public static final String TOPIC_FESTIVALS = "Festivals";
    public static final String TOPIC_FOOD = "Food";
    public static final String TOPIC_CLOTHING = "Clothing";
    public static final String TOPIC_ART = "Art";
    public static final String TOPIC_HERITAGE = "Heritage";

    private CulturalArticlesData() {
        // Prevent instantiation
    }

    @NonNull
    public static List<CulturalArticle> getArticles() {
        List<CulturalArticle> list = new ArrayList<>();

        // INDIAN
        list.add(new CulturalArticle(
                "art-in-1", "Diwali & The Art of Light", "Indian", TOPIC_FESTIVALS, 3,
                "How millions of clay lamps, rangoli patterns, and sweets unite families across India.",
                "Diwali, also called Deepavali ('row of lamps'), marks a five-day autumn celebration honoring light, renewal, and generosity. Families clean and illuminate homes with handcrafted terracotta diyas, draw geometric rangoli at thresholds, and exchange traditional sweets like laddoo and barfi.\n\nAcross regions, traditions carry distinct meanings—from welcoming Lakshmi in the north to celebrating harvest gratitude and community reunions nationwide.",
                "Over 1 billion diyas and lamps are lit globally each Diwali, making it one of the world's brightest festivals.",
                CultureImageMapper.ICON_FESTIVAL
        ));
        list.add(new CulturalArticle(
                "art-in-2", "Regional Handlooms: The Story of the Sari", "Indian", TOPIC_CLOTHING, 3,
                "Discover how weaving traditions turn a single length of fabric into wearable heritage.",
                "The unstitched sari is among the oldest continuously worn garments in the world. Spanning 5 to 9 yards, its drape shifts seamlessly across climates and regions—from breathable Bengal cotton to lustrous Banarasi silk and Kanjeevaram temple borders.\n\nEach weaving cluster preserves generations of loom patterns inspired by nature, architecture, and folklore.",
                "There are more than 100 documented traditional ways to drape a sari across the Indian subcontinent.",
                CultureImageMapper.ICON_CLOTHING
        ));

        // JAPANESE
        list.add(new CulturalArticle(
                "art-jp-1", "Kintsugi: Beauty in Repair", "Japanese", TOPIC_ART, 2,
                "The centuries-old ceramic craft that honors cracks with gold lacquer.",
                "Instead of discarding broken pottery, kintsugi artisans join shards using tree-sap lacquer (urushi) dusted with powdered gold, silver, or platinum. Rooted in the wabi-sabi philosophy, kintsugi treats imperfection and repair as integral chapters in an object's life story.",
                "Museum pieces repaired with kintsugi are often treasured even more highly than intact originals.",
                CultureImageMapper.ICON_ART
        ));
        list.add(new CulturalArticle(
                "art-jp-2", "Hanami & Seasonal Mindfulness", "Japanese", TOPIC_FESTIVALS, 2,
                "Why blooming cherry blossoms bring communities together under spring skies.",
                "Every spring, Japan follows the 'sakura front' as cherry trees bloom from Okinawa north to Hokkaido. Friends and families gather for hanami picnics under pale pink canopies, savoring seasonal bento boxes and reflecting on mono no aware—the gentle awareness that beauty is fleeting.",
                "The custom of hanami dates back more than a thousand years to the Heian period (794–1185).",
                CultureImageMapper.ICON_FESTIVAL
        ));

        // CHINESE
        list.add(new CulturalArticle(
                "art-cn-1", "Shufa: The Living Rhythm of Calligraphy", "Chinese", TOPIC_ART, 3,
                "How brush, ink stick, inkstone, and paper shape centuries of Chinese expression.",
                "Known as the Four Treasures of the Study, traditional calligraphy tools turn written language into visual music. Each brushstroke varies in pressure, speed, and moisture, conveying both literal meaning and the calligrapher's calm focus.\n\nHistorically, mastery of calligraphy stood alongside poetry and painting as a hallmark of scholarship.",
                "Calligraphy is practiced by people of all ages in Chinese parks—often painted with giant water brushes on stone pavement.",
                CultureImageMapper.ICON_ART
        ));
        list.add(new CulturalArticle(
                "art-cn-2", "The Silk Road & Culinary Exchange", "Chinese", TOPIC_FOOD, 3,
                "How ancient trade routes carried tea, spices, porcelain, and recipes across Eurasia.",
                "Stretching from Chang'an (Xi'an) to the Mediterranean, the Silk Road fostered more than commerce—it shaped global cuisine. Tea, noodles, citrus, and fermentation techniques traveled alongside silk and paper, enriching food traditions across continents.",
                "Chinese mooncakes shared during the Mid-Autumn Festival sometimes carry intricate stamped wishes for harmony and prosperity.",
                CultureImageMapper.ICON_FOOD
        ));

        // AFRICAN
        list.add(new CulturalArticle(
                "art-af-1", "Kente Cloth: Woven Stories of Ghana", "African", TOPIC_CLOTHING, 3,
                "Every color and geometric band in Kente carries deliberate symbolic meaning.",
                "Woven on narrow wooden strip looms by Akan artisans in Ghana, Kente strips are sewn together into luminous garments worn at weddings, festivals, and royal ceremonies. Gold signifies royalty and wealth, green represents growth, and blue evokes peace and harmony.",
                "Over 300 distinct traditional Kente patterns exist, each with its own name and proverb.",
                CultureImageMapper.ICON_CLOTHING
        ));
        list.add(new CulturalArticle(
                "art-af-2", "Timbuktu: Crossroads of Scholarship", "African", TOPIC_HERITAGE, 3,
                "Inside Mali's historic mud-brick city renowned for medieval libraries and trade.",
                "During the 14th to 16th centuries, Timbuktu thrived along trans-Saharan trade routes as a vibrant center of learning. Scholars gathered at Sankore Mosque to study astronomy, medicine, law, mathematics, and poetry, creating hundreds of thousands of manuscripts still preserved today.",
                "Families in Timbuktu safeguarded centuries-old manuscripts in private trunks and libraries for generations.",
                CultureImageMapper.ICON_HERITAGE
        ));

        // EUROPEAN
        list.add(new CulturalArticle(
                "art-eu-1", "The Craft of French Laminated Pastry", "European", TOPIC_FOOD, 2,
                "How patient folding and cold butter create the croissant's golden honeycomb layers.",
                "A classic croissant relies on lamination—repeatedly enveloping chilled butter inside yeast dough, rolling, and folding it into crisp geometric layers. In the oven, steam from the butter separates each delicate sheet into a flaky crust and airy interior.",
                "A traditional French croissant typically has between 27 and 81 distinct layers of dough and butter.",
                CultureImageMapper.ICON_FOOD
        ));
        list.add(new CulturalArticle(
                "art-eu-2", "The Acropolis & Classical Marble Heritage", "European", TOPIC_HERITAGE, 3,
                "Why Athens' ancient hilltop citadel continues to inspire architecture worldwide.",
                "Crowned by the Parthenon, the Acropolis was erected in the 5th century BCE under Pericles as a civic and artistic centerpiece. Subtle optical refinements—like gently curved columns and steps—make the massive marble structures appear effortlessly balanced to the human eye.",
                "The Parthenon's columns actually lean very slightly inward so they appear perfectly vertical from afar.",
                CultureImageMapper.ICON_HERITAGE
        ));

        // AMERICAN
        list.add(new CulturalArticle(
                "art-am-1", "Machu Picchu: Engineering in the Clouds", "American", TOPIC_HERITAGE, 3,
                "Precision dry-stone masonry and terraced agriculture high in the Peruvian Andes.",
                "Built in the 15th century by the Inca Empire, Machu Picchu sits 2,430 meters above sea level. Using mortar-free ashlar masonry, blocks were cut so tightly that a blade cannot slip between them—allowing walls to flex and settle safely during earthquakes.",
                "The site features sophisticated stone drainage channels that prevent flooding even during heavy mountain rains.",
                CultureImageMapper.ICON_HERITAGE
        ));
        list.add(new CulturalArticle(
                "art-am-2", "Día de los Muertos: Celebrating Memory", "American", TOPIC_FESTIVALS, 3,
                "Marigolds, candlelight, and shared stories honoring loved ones across Mexico.",
                "Observed on November 1 and 2, Día de los Muertos blends Indigenous Mesoamerican reverence for ancestors with Catholic traditions. Families construct vibrant home altars (ofrendas) decorated with orange marigolds, photographs, pan de muerto, and favorite keepsakes.",
                "UNESCO inscribed Día de los Muertos as an Intangible Cultural Heritage of Humanity in 2008.",
                CultureImageMapper.ICON_FESTIVAL
        ));

        return Collections.unmodifiableList(list);
    }

    @NonNull
    public static List<CulturalArticle> filterArticles(@NonNull String country, @NonNull String topic) {
        boolean allCountries = AppConstants.CATEGORY_ALL.equalsIgnoreCase(country);
        boolean allTopics = TOPIC_ALL.equalsIgnoreCase(topic);

        List<CulturalArticle> result = new ArrayList<>();
        for (CulturalArticle article : getArticles()) {
            boolean countryMatch = allCountries || country.equalsIgnoreCase(article.getCountry());
            boolean topicMatch = allTopics || topic.equalsIgnoreCase(article.getTopic());
            if (countryMatch && topicMatch) {
                result.add(article);
            }
        }
        return result;
    }
}
