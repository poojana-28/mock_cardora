package com.cardora.app.data.local;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.QuizQuestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Offline bank of 42 validated multiple-choice cultural quiz questions spanning
 * Indian, Japanese, Chinese, African, European, and American cultures with
 * 4 distinct options, correct answers, explanations, and difficulty levels.
 */
public final class CulturalQuizSeedData {

    private static final String EASY = QuizQuestion.DIFFICULTY_EASY;
    private static final String MEDIUM = QuizQuestion.DIFFICULTY_MEDIUM;
    private static final String HARD = QuizQuestion.DIFFICULTY_HARD;

    private CulturalQuizSeedData() {
        // Prevent instantiation
    }

    @NonNull
    public static List<QuizQuestion> getQuestions() {
        List<QuizQuestion> q = new ArrayList<>();

        // ==================== INDIAN (8) ====================
        q.add(new QuizQuestion("quiz-in-01", "Indian",
                "Which Indian festival is widely celebrated as the Festival of Lights?",
                "Holi", "Diwali", "Onam", "Bihu", 1,
                "Diwali celebrates the triumph of light over darkness through diyas, rangoli, and sweets.", EASY));
        q.add(new QuizQuestion("quiz-in-02", "Indian",
                "What colored powder is traditionally tossed during Holi celebrations?",
                "Kohl", "Gulal", "Henna", "Indigo", 1,
                "Gulal refers to the vibrant dry colored powders thrown during the spring festival of Holi.", EASY));
        q.add(new QuizQuestion("quiz-in-03", "Indian",
                "Which classical dance form from Kerala is famed for elaborate green face makeup?",
                "Bharatanatyam", "Kathak", "Kathakali", "Odissi", 2,
                "Kathakali combines vivid makeup, expressive eye movements, and percussion storytelling.", MEDIUM));
        q.add(new QuizQuestion("quiz-in-04", "Indian",
                "What fermented rice-and-lentil crepe is a staple breakfast across South India?",
                "Naan", "Dosa", "Paratha", "Samosa", 1,
                "Dosa batter ferments overnight and is traditionally served with chutney and sambar.", EASY));
        q.add(new QuizQuestion("quiz-in-05", "Indian",
                "In Tamil Nadu, what name is given to geometric threshold floor patterns drawn with rice flour?",
                "Kolam", "Madhubani", "Warli", "Pattachitra", 0,
                "Kolam patterns are drawn each morning to welcome prosperity and hospitality.", MEDIUM));
        q.add(new QuizQuestion("quiz-in-06", "Indian",
                "Which decorative stone-inlay technique adorns the white marble of the Taj Mahal?",
                "Fresco", "Pietra dura", "Impasto", "Cloisonné", 1,
                "Pietra dura embeds finely cut semiprecious stones into marble to form floral motifs.", HARD));
        q.add(new QuizQuestion("quiz-in-07", "Indian",
                "Which silk sari weaving heritage originates from the sacred city of Varanasi?",
                "Banarasi", "Paithani", "Bandhani", "Ikat", 0,
                "Banarasi saris are prized for their brocade zari work inspired by Mughal motifs.", MEDIUM));
        q.add(new QuizQuestion("quiz-in-08", "Indian",
                "What slow-cooking sealed-pot method is famously used in Hyderabadi biryani?",
                "Tandoor", "Tadka", "Dum pukht", "Bhuna", 2,
                "Dum pukht steams layered rice and spices inside a sealed vessel to lock in aroma.", HARD));

        // ==================== JAPANESE (7) ====================
        q.add(new QuizQuestion("quiz-jp-01", "Japanese",
                "What is the Japanese springtime custom of picnicking under cherry blossoms called?",
                "Tsukimi", "Hanami", "Setsubun", "Obon", 1,
                "Hanami ('flower viewing') appreciates sakura blossoms and the fleeting beauty of spring.", EASY));
        q.add(new QuizQuestion("quiz-jp-02", "Japanese",
                "Which wide sash is wrapped around the waist to secure a traditional kimono?",
                "Hakama", "Obi", "Tabi", "Haori", 1,
                "The obi holds the kimono closed and is tied in decorative knots reflecting formality.", EASY));
        q.add(new QuizQuestion("quiz-jp-03", "Japanese",
                "Which Japanese craft repairs broken ceramics using gold-dusted lacquer?",
                "Origami", "Ikebana", "Kintsugi", "Ukiyo-e", 2,
                "Kintsugi celebrates repaired cracks with gold, embodying the wabi-sabi aesthetic.", MEDIUM));
        q.add(new QuizQuestion("quiz-jp-04", "Japanese",
                "What vermilion gate marks the sacred entrance to a Shinto shrine?",
                "Torii", "Pagoda", "Fusuma", "Engawa", 0,
                "Torii gates represent the boundary between the everyday world and sacred shrine grounds.", EASY));
        q.add(new QuizQuestion("quiz-jp-05", "Japanese",
                "What type of finely powdered green tea is whisked during a traditional chanoyu ceremony?",
                "Sencha", "Genmaicha", "Matcha", "Hojicha", 2,
                "Matcha is shade-grown and stone-ground into a vivid powder whisked with a bamboo chasen.", MEDIUM));
        q.add(new QuizQuestion("quiz-jp-06", "Japanese",
                "In origami tradition, folding 1,000 paper cranes together is known as what?",
                "Senbazuru", "Shibori", "Kakejiku", "Bonsai", 0,
                "Senbazuru is a symbol of hope, peace, and longevity, often tied on strings.", HARD));
        q.add(new QuizQuestion("quiz-jp-07", "Japanese",
                "Which Japanese aesthetic concept translates roughly to gentle sadness at impermanence?",
                "Ikigai", "Kaizen", "Mono no aware", "Omotenashi", 2,
                "Mono no aware captures a poignant appreciation for fleeting moments like falling sakura petals.", HARD));

        // ==================== CHINESE (7) ====================
        q.add(new QuizQuestion("quiz-cn-01", "Chinese",
                "Which holiday marks the beginning of the traditional Chinese lunar calendar year?",
                "Dragon Boat Festival", "Lunar New Year", "Qingming", "Lantern Festival", 1,
                "Lunar New Year (Spring Festival) centers on family reunions, lanterns, and red envelopes.", EASY));
        q.add(new QuizQuestion("quiz-cn-02", "Chinese",
                "Which round pastries symbolize unity during the Mid-Autumn Festival?",
                "Baozi", "Mooncakes", "Zongzi", "Wontons", 1,
                "Mooncakes (yuebing) are shared beneath the full harvest moon with sweet or savory fillings.", EASY));
        q.add(new QuizQuestion("quiz-cn-03", "Chinese",
                "What traditional Chinese fitted dress features a high Mandarin collar?",
                "Hanbok", "Qipao", "Sari", "Ao dai", 1,
                "Also known as the cheongsam, the qipao blends silk embroidery with knotted frog buttons.", MEDIUM));
        q.add(new QuizQuestion("quiz-cn-04", "Chinese",
                "What is the traditional Chinese art of expressive brush-and-ink writing called?",
                "Shufa", "Guzheng", "Wushu", "Peking opera", 0,
                "Shufa (calligraphy) is revered alongside painting and poetry as a scholarly fine art.", MEDIUM));
        q.add(new QuizQuestion("quiz-cn-05", "Chinese",
                "Which emperor's tomb in Xi'an is guarded by the life-sized Terracotta Army?",
                "Kublai Khan", "Emperor Wu", "Qin Shi Huang", "Emperor Kangxi", 2,
                "Thousands of individualized clay soldiers were crafted for China's first unified emperor.", MEDIUM));
        q.add(new QuizQuestion("quiz-cn-06", "Chinese",
                "Why are jiaozi dumplings traditionally eaten on Chinese New Year's Eve?",
                "They resemble ancient gold ingots", "They keep insects away", "They cool spicy dishes", "They mark harvest end", 0,
                "Folding dumplings into crescent ingot shapes symbolizes wealth and prosperity for the new year.", HARD));
        q.add(new QuizQuestion("quiz-cn-07", "Chinese",
                "What ancient trade network connected dynastic China with Central Asia and the Mediterranean?",
                "Amber Road", "Incense Route", "Silk Road", "Spice Trail", 2,
                "The Silk Road carried silk, porcelain, tea, paper, and cultural ideas across Eurasia.", EASY));

        // ==================== AFRICAN (7) ====================
        q.add(new QuizQuestion("quiz-af-01", "African",
                "Which brightly woven strip-cloth from Ghana is linked to Akan royal heritage?",
                "Bogolan", "Kente", "Adire", "Kitenge", 1,
                "Kente weaves convey symbolic meanings through both geometric motifs and color choices.", EASY));
        q.add(new QuizQuestion("quiz-af-02", "African",
                "Which West African tomato-based one-pot rice dish is celebrated across Nigeria and Ghana?",
                "Jollof rice", "Couscous", "Sadza", "Bobotie", 0,
                "Simmered with tomatoes, peppers, and spices, Jollof rice is a centerpiece at gatherings.", EASY));
        q.add(new QuizQuestion("quiz-af-03", "African",
                "Which indigenous Ethiopian grain is fermented to make spongy injera flatbread?",
                "Barley", "Teff", "Quinoa", "Rye", 1,
                "Tiny iron-rich teff grains give injera its signature tangy flavor and flexible texture.", MEDIUM));
        q.add(new QuizQuestion("quiz-af-04", "African",
                "What goblet-shaped West African drum is traditionally carved from a single tree trunk?",
                "Djembe", "Tabla", "Koto", "Balalaika", 0,
                "Played bare-handed, the djembe creates distinct bass, tone, and slap rhythms.", EASY));
        q.add(new QuizQuestion("quiz-af-05", "African",
                "Which historic Malian city became famous for its medieval libraries and manuscripts?",
                "Carthage", "Timbuktu", "Luxor", "Zanzibar", 1,
                "Timbuktu preserved thousands of scholarly texts on astronomy, medicine, law, and poetry.", MEDIUM));
        q.add(new QuizQuestion("quiz-af-06", "African",
                "Which South African community is renowned for bold black-outlined geometric house murals?",
                "Ndebele", "Maasai", "Tuareg", "Berber", 0,
                "Ndebele women paint vibrant exterior murals expressing identity, pride, and milestones.", HARD));
        q.add(new QuizQuestion("quiz-af-07", "African",
                "What ancient Ethiopian Epiphany celebration features colorful robes and tabot processions?",
                "Timkat", "Fête de l'Aïd", "Umhlanga", "Durbar", 0,
                "Observed each January, Timkat includes hymns, drums, and ceremonial water blessings.", HARD));

        // ==================== EUROPEAN (7) ====================
        q.add(new QuizQuestion("quiz-eu-01", "European",
                "Which Italian city is globally famous for its ornate Carnival masks and costumes?",
                "Florence", "Venice", "Naples", "Turin", 1,
                "The Carnival of Venice celebrates centuries of theatrical mask craftsmanship before Lent.", EASY));
        q.add(new QuizQuestion("quiz-eu-02", "European",
                "What is the prized crispy toasted rice layer at the bottom of a traditional Spanish paella pan?",
                "Sofrito", "Socarrat", "Ganache", "Polenta", 1,
                "Socarrat forms when broth evaporates over steady heat, caramelizing the bottom grains.", HARD));
        q.add(new QuizQuestion("quiz-eu-03", "European",
                "Which pleated wool garment represents Scottish regional and clan heritage?",
                "Kilt", "Dirndl", "Toga", "Sarafan", 0,
                "Tartan stripe patterns on a kilt historically denote Scottish clans and districts.", EASY));
        q.add(new QuizQuestion("quiz-eu-04", "European",
                "Which passionate southern Spanish art form fuses guitar, clapping, song, and dance?",
                "Waltz", "Flamenco", "Fado", "Mazurka", 1,
                "Rooted in Andalusia, flamenco blends Romani, Moorish, Jewish, and Spanish influences.", MEDIUM));
        q.add(new QuizQuestion("quiz-eu-05", "European",
                "Which classical temple crowns the Acropolis citadel overlooking Athens?",
                "Pantheon", "Parthenon", "Colosseum", "Alhambra", 1,
                "Built in the 5th century BCE, the Parthenon exemplifies classical Doric marble architecture.", EASY));
        q.add(new QuizQuestion("quiz-eu-06", "European",
                "What baking technique creates the flaky butter layers inside a French croissant?",
                "Poaching", "Lamination", "Curing", "Tempering", 1,
                "Lamination repeatedly folds cold butter inside dough to build dozens of airy pastry layers.", MEDIUM));
        q.add(new QuizQuestion("quiz-eu-07", "European",
                "Which Dutch Post-Impressionist painted 'The Starry Night' in 1889?",
                "Rembrandt", "Vermeer", "Vincent van Gogh", "Mondrian", 2,
                "Van Gogh painted the swirling night sky while staying in Saint-Rémy-de-Provence.", EASY));

        // ==================== AMERICAN (6) ====================
        q.add(new QuizQuestion("quiz-am-01", "American",
                "Which flowers traditionally decorate altars during Mexico's Día de los Muertos?",
                "Tulips", "Marigolds (cempasúchil)", "Orchids", "Lilies of the valley", 1,
                "Bright orange marigolds are believed to guide departed loved ones home with color and scent.", MEDIUM));
        q.add(new QuizQuestion("quiz-am-02", "American",
                "Which American city is widely recognized as the birthplace of jazz?",
                "Seattle", "Boston", "New Orleans", "Denver", 2,
                "Early 20th-century New Orleans blended blues, ragtime, and brass bands into jazz.", EASY));
        q.add(new QuizQuestion("quiz-am-03", "American",
                "Which Indigenous civilization engineered the mountaintop citadel of Machu Picchu?",
                "Maya", "Aztec", "Inca", "Olmec", 2,
                "The Inca constructed Machu Picchu in the 15th century using mortar-free stone precision.", EASY));
        q.add(new QuizQuestion("quiz-am-04", "American",
                "What traditional culinary process treats corn with alkaline water to make taco tortillas?",
                "Nixtamalization", "Pasteurization", "Fermentation", "Distillation", 0,
                "Nixtamalization enhances flavor, aroma, and nutritional availability of niacin in maize.", HARD));
        q.add(new QuizQuestion("quiz-am-05", "American",
                "Which natural mountain fiber is prized in handwoven Andean ponchos from Peru and Bolivia?",
                "Jute", "Alpaca wool", "Hemp", "Mohair", 1,
                "Alpaca wool is warm, lightweight, and naturally water-resistant for high-altitude weather.", MEDIUM));
        q.add(new QuizQuestion("quiz-am-06", "American",
                "Which annual autumn holiday in the U.S. and Canada centers on gratitude and shared meals?",
                "Mardi Gras", "Thanksgiving", "Juneteenth", "Cinco de Mayo", 1,
                "Thanksgiving brings families together around seasonal harvest foods and hospitality.", EASY));

        return Collections.unmodifiableList(q);
    }
}
