package com.cardora.app.data.local;

import androidx.annotation.NonNull;

import com.cardora.app.core.utils.CultureImageMapper;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Curated offline dataset of 42 detailed cultural flashcards spanning Indian,
 * Japanese, Chinese, African, European, and American cultures across festivals,
 * food, clothing, art, and heritage.
 */
public final class CulturalSeedData {

    private CulturalSeedData() {
        // Prevent instantiation
    }

    @NonNull
    public static List<Category> getCategories() {
        List<Category> list = new ArrayList<>();
        list.add(new Category("cat-indian", "Indian", "Festivals, regional cuisine, textiles, classical arts, and heritage.", "#C2410C"));
        list.add(new Category("cat-japanese", "Japanese", "Seasonal traditions, culinary craft, kimono, and heritage sites.", "#9D174D"));
        list.add(new Category("cat-chinese", "Chinese", "Lunar traditions, regional dishes, silk heritage, and classical arts.", "#991B1B"));
        list.add(new Category("cat-african", "African", "Diverse festivals, rich cuisines, woven textiles, music, and heritage.", "#166534"));
        list.add(new Category("cat-european", "European", "Historic celebrations, culinary traditions, folk attire, and landmarks.", "#1E3A8A"));
        list.add(new Category("cat-american", "American", "Indigenous roots, multicultural festivals, foodways, and art.", "#4C1D95"));
        return Collections.unmodifiableList(list);
    }

    @NonNull
    public static List<CardItem> getFlashcards() {
        List<CardItem> c = new ArrayList<>();

        // ==================== INDIAN (8) ====================
        c.add(new CardItem("cul-in-01",
                "Which Indian festival is known as the Festival of Lights?",
                "Diwali (Deepavali)",
                "Indian",
                "Celebrated across India and the diaspora, Diwali symbolizes the victory of light over darkness and knowledge over ignorance through clay oil lamps (diyas), rangoli art, and sweets.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-in-02",
                "What does Holi celebrate in Indian tradition?",
                "Arrival of spring and the triumph of good over evil",
                "Indian",
                "People gather to toss vibrant colored powders (gulal) and water while singing folk songs and sharing festive snacks like gujiya.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-in-03",
                "What traditional unstitched garment is draped in over 100 regional styles across India?",
                "The Sari (Saree)",
                "Indian",
                "Typically 5 to 9 yards long, saris vary by weave and motif—such as Banarasi silk, Kanjeevaram, and Chanderi—each reflecting local craftsmanship.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-in-04",
                "Which South Indian dish consists of a crispy fermented rice-and-lentil crepe?",
                "Dosa",
                "Indian",
                "Often paired with coconut chutney and tangy sambar, dosa batter ferments naturally overnight, giving it a light crispness and nutritional boost.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-in-05",
                "What intricate floor-art tradition is created during Indian festivals using rice flour or flower petals?",
                "Rangoli (also called Kolam in Tamil Nadu)",
                "Indian",
                "Drawn at home thresholds to welcome prosperity and guests, designs range from geometric dot-grids to vibrant lotus and peacock motifs.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-in-06",
                "Which classical dance form originates from Kerala and is famous for elaborate green face makeup?",
                "Kathakali",
                "Indian",
                "Kathakali blends vigorous choreography, expressive eye movements, percussion, and storytelling drawn from epics like the Mahabharata and Ramayana.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-in-07",
                "Which UNESCO World Heritage monument in Agra was commissioned by Mughal Emperor Shah Jahan?",
                "The Taj Mahal",
                "Indian",
                "Completed in the 17th century using inlaid white marble (pietra dura), the mausoleum exemplifies the peak of Mughal architectural symmetry.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-in-08",
                "What aromatic Indian rice dish is slow-cooked with spices, saffron, and layered ingredients?",
                "Biryani",
                "Indian",
                "From Hyderabadi dum biryani to Kolkata and Malabar varieties, regional spice blends and cooking techniques give each style a distinct flavor profile.",
                CultureImageMapper.ICON_FOOD));

        // ==================== JAPANESE (7) ====================
        c.add(new CardItem("cul-jp-01",
                "What is the Japanese custom of gathering beneath blooming cherry blossoms called?",
                "Hanami",
                "Japanese",
                "Hanami ('flower viewing') celebrates spring's brief beauty with picnics under sakura trees, reflecting the aesthetic of mono no aware—appreciating impermanence.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-jp-02",
                "What traditional T-shaped wrapped robe is worn in Japan for formal occasions and festivals?",
                "Kimono",
                "Japanese",
                "Secured with a broad sash called an obi, a kimono's sleeve length, fabric, and seasonal motifs communicate formality, age, and the time of year.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-jp-03",
                "Which savory Japanese dish features vinegared rice paired with seafood, vegetables, or egg?",
                "Sushi",
                "Japanese",
                "Originating from an ancient fish-preservation method, modern Edo-style sushi emphasizes seasonal ingredients, balanced vinegar seasoning, and knife skill.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-jp-04",
                "What is the Japanese art of folding paper into decorative shapes without cutting?",
                "Origami",
                "Japanese",
                "The folded paper crane (orizuru) is a symbol of peace and longevity; folding 1,000 cranes together (senbazuru) is a tradition for granting a wish.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-jp-05",
                "What traditional Japanese art repairs broken pottery with gold-dusted lacquer?",
                "Kintsugi",
                "Japanese",
                "Rather than hiding damage, kintsugi highlights repaired seams with precious metal, honoring an object's history and the philosophy of wabi-sabi.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-jp-06",
                "What iconic red gate marks the entrance to a Shinto shrine in Japan?",
                "Torii gate",
                "Japanese",
                "Torii symbolize the transition from the everyday world to a sacred space; Fushimi Inari Shrine in Kyoto is famed for its thousands of vermilion gates.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-jp-07",
                "Which ceremonial tea preparation uses powdered green tea whisked with bamboo?",
                "Chanoyu (Japanese tea ceremony) with matcha",
                "Japanese",
                "Guided by harmony, respect, purity, and tranquility, the tea ceremony transforms a simple cup of matcha into a mindful cultural ritual.",
                CultureImageMapper.ICON_FOOD));

        // ==================== CHINESE (7) ====================
        c.add(new CardItem("cul-cn-01",
                "Which major Chinese holiday marks the start of the lunar calendar year?",
                "Lunar New Year (Spring Festival)",
                "Chinese",
                "Celebrated with family reunion dinners, red lanterns, dragon and lion dances, and red envelopes (hongbao) symbolizing luck and prosperity.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-cn-02",
                "Which round pastries are traditionally shared during China's Mid-Autumn Festival?",
                "Mooncakes (Yuebing)",
                "Chinese",
                "Filled with lotus seed paste, red bean, or salted egg yolk, mooncakes symbolize family unity under the full harvest moon.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-cn-03",
                "What traditional Chinese garment style is known for its high Mandarin collar and fitted silhouette?",
                "Qipao (Cheongsam)",
                "Chinese",
                "Popularized in early 20th-century Shanghai, the qipao combines Manchu heritage with silk embroidery and delicate knotted frog closures.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-cn-04",
                "What ancient Chinese art uses brush, ink stick, and rice paper to express rhythm and meaning?",
                "Chinese calligraphy (Shufa)",
                "Chinese",
                "Regarded alongside painting and poetry as a high scholarly art, each brushstroke conveys energy, balance, and personal character.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-cn-05",
                "Which monumental fortification stretches across northern China as a UNESCO World Heritage site?",
                "The Great Wall of China",
                "Chinese",
                "Built and rebuilt over centuries by multiple dynasties, the wall served both military defense and trade-route protection along the Silk Road.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-cn-06",
                "What crescent-shaped Chinese food is folded with savory fillings and eaten for good fortune?",
                "Jiaozi (Dumplings)",
                "Chinese",
                "Shaped like ancient gold and silver ingots, jiaozi are steamed, boiled, or pan-fried and traditionally enjoyed on New Year's Eve for wealth.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-cn-07",
                "What UNESCO-listed ceramic army guards the tomb of China's first emperor in Xi'an?",
                "The Terracotta Army",
                "Chinese",
                "Thousands of life-sized clay soldiers, horses, and chariots were crafted for Emperor Qin Shi Huang, each sculpted with unique facial features.",
                CultureImageMapper.ICON_HERITAGE));

        // ==================== AFRICAN (7) ====================
        c.add(new CardItem("cul-af-01",
                "Which brightly woven strip-cloth from Ghana is historically associated with Akan royalty?",
                "Kente cloth",
                "African",
                "Each geometric pattern and color carries symbolic meaning—gold for wealth, green for growth, and blue for harmony and peace.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-af-02",
                "Which beloved West African one-pot tomato rice dish is famous across Nigeria, Ghana, and Senegal?",
                "Jollof rice",
                "African",
                "Simmered with tomatoes, peppers, onions, and aromatic spices, Jollof rice sparks joyful regional pride and is a centerpiece of celebrations.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-af-03",
                "What spongy Ethiopian flatbread serves as both staple food and eating utensil?",
                "Injera",
                "African",
                "Made from fermented teff flour, injera is topped with rich stews (wat); diners tear pieces by hand to share from a communal platter.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-af-04",
                "What iconic West African goblet-shaped drum is carved from a single tree trunk?",
                "Djembe",
                "African",
                "Played with bare hands, the djembe produces wide-ranging tones (bass, tone, slap) used in storytelling, ceremonies, and communal dance.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-af-05",
                "Which ancient Malian mud-brick city was a renowned center of Islamic scholarship and trade?",
                "Timbuktu",
                "African",
                "Home to historic mosques and hundreds of thousands of medieval manuscripts on astronomy, law, and literature preserved by local families.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-af-06",
                "What vibrant South African geometric mural painting tradition is practiced by women?",
                "Ndebele house painting",
                "African",
                "Bold black-outlined patterns in bright primary colors adorn home exteriors, communicating family pride, identity, and milestone events.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-af-07",
                "Which ancient Ethiopian Christian festival features processions and ceremonial immersion?",
                "Timkat (Epiphany)",
                "African",
                "Observed each January, Timkat features priests in colorful robes carrying replicas of the Ark of the Covenant (tabots) accompanied by hymns and drums.",
                CultureImageMapper.ICON_FESTIVAL));

        // ==================== EUROPEAN (7) ====================
        c.add(new CardItem("cul-eu-01",
                "Which lively Venetian festival is celebrated with ornate porcelain masks and period costumes?",
                "Carnival of Venice (Carnevale)",
                "European",
                "Dating back centuries, Venice's Carnival historically allowed citizens of all classes to mingle freely behind handcrafted masks before Lent.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-eu-02",
                "Which traditional Spanish saffron rice dish originated in the Valencia region?",
                "Paella",
                "European",
                "Cooked over an open flame in a wide shallow pan, classic paella prizes the caramelized bottom crust known as socarrat.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-eu-03",
                "Which pleated wool garment reflects Scottish clan heritage through its tartan pattern?",
                "The Kilt",
                "European",
                "Traditionally paired with a sporran pouch, each tartan weave uses distinct stripe colors and proportions linked to Scottish regions and families.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-eu-04",
                "Which dramatic Andalusian art form unites guitar, singing, clapping, and expressive dance?",
                "Flamenco",
                "European",
                "Shaped by Romani, Moorish, Jewish, and Spanish influences in southern Spain, flamenco is inscribed on UNESCO's Intangible Cultural Heritage list.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-eu-05",
                "Which ancient Greek citadel overlooks Athens and is crowned by the Parthenon temple?",
                "The Acropolis of Athens",
                "European",
                "Constructed in the 5th century BCE, its classical marble architecture and civic ideals deeply influenced Western art and democracy.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-eu-06",
                "Which flaky French crescent pastry is made with laminated yeast-leavened dough and butter?",
                "Croissant",
                "European",
                "Repeated folding and chilling creates dozens of airy layers that bake into a golden, crisp exterior and tender honeycomb crumb.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-eu-07",
                "Which Dutch painter created 'The Starry Night' using swirling, expressive brushwork?",
                "Vincent van Gogh",
                "European",
                "Painted in 1889 in Saint-Rémy-de-Provence, Van Gogh's luminous palette and dynamic impasto helped shape modern Expressionism.",
                CultureImageMapper.ICON_ART));

        // ==================== AMERICAN (6) ====================
        c.add(new CardItem("cul-am-01",
                "Which Mexican celebration honors departed loved ones with marigolds, altars, and sugar skulls?",
                "Día de los Muertos (Day of the Dead)",
                "American",
                "Blending Indigenous Mesoamerican traditions and Catholic observances, families build ofrendas with photos, candles, and favorite foods to celebrate memory.",
                CultureImageMapper.ICON_FESTIVAL));
        c.add(new CardItem("cul-am-02",
                "Which musical genre emerged in New Orleans from African American, blues, and brass traditions?",
                "Jazz",
                "American",
                "Defined by improvisation, syncopation, and swing rhythms, jazz grew into one of the world's most influential performing art forms.",
                CultureImageMapper.ICON_ART));
        c.add(new CardItem("cul-am-03",
                "Which Peruvian Andean citadel stands high above the Urubamba River as an Inca masterpiece?",
                "Machu Picchu",
                "American",
                "Built in the 15th century with dry-stone precision that resists earthquakes, Machu Picchu showcases advanced Inca engineering and astronomy.",
                CultureImageMapper.ICON_HERITAGE));
        c.add(new CardItem("cul-am-04",
                "What traditional Mexican street food wraps seasoned fillings inside a folded corn or flour tortilla?",
                "Tacos",
                "American",
                "With roots in Indigenous nixtamalized maize preparation, tacos vary widely across regions from carne asada to tacos al pastor.",
                CultureImageMapper.ICON_FOOD));
        c.add(new CardItem("cul-am-05",
                "Which colorful Andean woven wool garment is worn draped over the shoulders in Peru and Bolivia?",
                "Poncho (or Aguayo / Lliclla)",
                "American",
                "Handwoven from alpaca or sheep wool with vibrant striped motifs, traditional textiles provide warmth in high-altitude mountain climates.",
                CultureImageMapper.ICON_CLOTHING));
        c.add(new CardItem("cul-am-06",
                "Which harvest gathering brings together families across the United States and Canada each autumn?",
                "Thanksgiving",
                "American",
                "Marked by shared meals, gratitude, and seasonal ingredients like pumpkin and corn, Thanksgiving emphasizes community and hospitality.",
                CultureImageMapper.ICON_FESTIVAL));

        return Collections.unmodifiableList(c);
    }
}
