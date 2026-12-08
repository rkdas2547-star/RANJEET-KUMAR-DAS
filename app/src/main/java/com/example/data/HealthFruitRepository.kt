package com.example.data

import com.example.model.FruitInfo
import com.example.model.FruitSeason

object HealthFruitRepository {

    private val fruits = listOf(
        // Summer / Heat fruits
        FruitInfo(
            id = "watermelon",
            nameHi = "तरबूज (Watermelon)",
            nameEn = "Watermelon",
            hindiEmoji = "🍉",
            seasonalSuitability = FruitSeason.SUMMER_HEAT,
            healthBenefitsHi = "इसमें 92% पानी होता है जो शरीर को लू और डिहाइड्रेशन से बचाता है। इसमें लाइकोपीन और इलेक्ट्रोलाइट्स भरपूर होते हैं जो तुरंत ठंडक पहुंचाते हैं।",
            healthBenefitsEn = "Contains 92% water to protect against heatstroke and dehydration. Rich in lycopene and essential electrolytes for instant cooling.",
            waterPercentage = 92,
            vitamins = listOf("विटामिन A", "विटामिन C", "पोटेशियम"),
            bestTimeToEatHi = "सुबह 10 बजे से दोपहर 2 बजे तक (धूप के समय)। रात में न खाएं।",
            bestTimeToEatEn = "Morning 10 AM to 2 PM during peak heat. Avoid late night.",
            whyGoodTodayHi = "धूप और गर्मी से शरीर के खोए हुए पानी की तुरंत भरपाई करता है।",
            whyGoodTodayEn = "Replenishes body fluids lost due to heat and sun exposure."
        ),
        FruitInfo(
            id = "muskmelon",
            nameHi = "खरबूजा (Muskmelon)",
            nameEn = "Muskmelon / Cantaloupe",
            hindiEmoji = "🍈",
            seasonalSuitability = FruitSeason.SUMMER_HEAT,
            healthBenefitsHi = "पेट को ठंडा रखता है, एसिडिटी दूर करता है और ब्लड प्रेशर को नियंत्रित रखता है।",
            healthBenefitsEn = "Cools the digestive tract, relieves acidity and maintains healthy blood pressure.",
            waterPercentage = 90,
            vitamins = listOf("विटामिन C", "विटामिन B6", "फाइबर"),
            bestTimeToEatHi = "नाश्ते के 1 घंटे बाद या दोपहर के नाश्ते में।",
            bestTimeToEatEn = "1 hour after breakfast or as afternoon snack.",
            whyGoodTodayHi = "गर्मी में पेट की जलन और बेचैनी शांत करने के लिए सर्वश्रेष्ठ।",
            whyGoodTodayEn = "Excellent for soothing heat-induced digestive stress."
        ),
        FruitInfo(
            id = "cucumber",
            nameHi = "खीरा / ककड़ी (Cucumber)",
            nameEn = "Cucumber",
            hindiEmoji = "🥒",
            seasonalSuitability = FruitSeason.SUMMER_HEAT,
            healthBenefitsHi = "शरीर को डिटॉक्स करता है, स्किन को हाइड्रेट रखता है और शरीर का आंतरिक तापमान कम करता है।",
            healthBenefitsEn = "Detoxifies kidneys, deeply hydrates skin, and lowers internal core temperature.",
            waterPercentage = 96,
            vitamins = listOf("विटामिन K", "विटामिन C", "मैग्नीशियम"),
            bestTimeToEatHi = "दोपहर के भोजन के साथ सलाद के रूप में या खाली पेट सुबह।",
            bestTimeToEatEn = "With lunch as salad or mid-morning refreshment.",
            whyGoodTodayHi = "96% पानी की मात्रा सूरज के तीखेपन और तपन से सुरक्षा देती है।",
            whyGoodTodayEn = "High water content keeps your cells refreshed under hot sun."
        ),
        FruitInfo(
            id = "coconut_water",
            nameHi = "नारियल पानी (Tender Coconut)",
            nameEn = "Coconut Water",
            hindiEmoji = "🥥",
            seasonalSuitability = FruitSeason.SUMMER_HEAT,
            healthBenefitsHi = "प्राकृतिक इलेक्ट्रोलाइट्स (सोडियम, पोटेशियम) से भरपूर, थकान मिटाता है और कमजोरी दूर करता है।",
            healthBenefitsEn = "Nature's best isotonic drink packed with potassium and natural minerals.",
            waterPercentage = 95,
            vitamins = listOf("पोटेशियम", "कैल्शियम", "एंटीऑक्सीडेंट"),
            bestTimeToEatHi = "सुबह खाली पेट या धूप से घर लौटने के 15 मिनट बाद।",
            bestTimeToEatEn = "Empty stomach in the morning or 15 mins after sun exposure.",
            whyGoodTodayHi = "पसीने से निकले प्राकृतिक मिनरल्स की तुरंत आपूर्ति करता है।",
            whyGoodTodayEn = "Quickly restores minerals and energy drained by outdoor heat."
        ),
        FruitInfo(
            id = "mango",
            nameHi = "आम / कच्चा कैरी पना (Mango)",
            nameEn = "Mango / Aam Panna",
            hindiEmoji = "🥭",
            seasonalSuitability = FruitSeason.SUMMER_HEAT,
            healthBenefitsHi = "कच्चा आम (कैरी पना) लू से 100% सुरक्षा देता है। पका आम ऊर्जा और रोग प्रतिरोधक क्षमता बढ़ाता है।",
            healthBenefitsEn = "Raw mango panna guards completely against heat exhaustion. Ripe mango boosts energy.",
            waterPercentage = 84,
            vitamins = listOf("विटामिन A", "विटामिन C", "फोलेट"),
            bestTimeToEatHi = "दोपहर में धूप में निकलने से पहले आम पना पिएं।",
            bestTimeToEatEn = "Drink chilled raw mango drink before stepping outdoors.",
            whyGoodTodayHi = "लू (Heatstroke) से अचूक सुरक्षा प्रदान करता है।",
            whyGoodTodayEn = "Best traditional remedy against intense sun strokes."
        ),

        // Winter / Cold fruits
        FruitInfo(
            id = "pomegranate",
            nameHi = "अनार (Pomegranate)",
            nameEn = "Pomegranate",
            hindiEmoji = "🫐",
            seasonalSuitability = FruitSeason.WINTER_COLD,
            healthBenefitsHi = "खून में हीमोग्लोबिन बढ़ाता है, हृदय को मजबूत करता है और सर्दियों में इम्युनिटी बढ़ाता है।",
            healthBenefitsEn = "Increases hemoglobin, strengthens cardiovascular health, and fortifies immunity.",
            waterPercentage = 78,
            vitamins = listOf("आयरन", "विटामिन C", "पॉलीफेनोल्स"),
            bestTimeToEatHi = "सुबह नाश्ते में या दोपहर से पहले।",
            bestTimeToEatEn = "During morning breakfast or mid-day.",
            whyGoodTodayHi = "ठंड के मौसम में रक्त संचार (Blood Circulation) को सुचारू बनाए रखता है।",
            whyGoodTodayEn = "Maintains warm blood circulation and fights winter lethargy."
        ),
        FruitInfo(
            id = "orange",
            nameHi = "संतरा / मौसमी (Orange & Citrus)",
            nameEn = "Orange / Citrus",
            hindiEmoji = "🍊",
            seasonalSuitability = FruitSeason.WINTER_COLD,
            healthBenefitsHi = "विटामिन C का पावरहाउस। सर्दी-जुकाम, खांसी और गले के संक्रमण से तुरंत सुरक्षा देता है।",
            healthBenefitsEn = "Immunity powerhouse full of Vitamin C. Guards against cold, cough, and viral infections.",
            waterPercentage = 87,
            vitamins = listOf("विटामिन C", "विटामिन A", "कैल्शियम"),
            bestTimeToEatHi = "दोपहर में धूप में बैठकर खाएं। शाम या रात में न खाएं।",
            bestTimeToEatEn = "Enjoy in the sunny afternoon. Avoid in cold evenings.",
            whyGoodTodayHi = "मौसम बदलने पर खांसी-जुकाम से प्राकृतिक ढाल बनता है।",
            whyGoodTodayEn = "Protects your respiratory system against chill and changing seasons."
        ),
        FruitInfo(
            id = "amla",
            nameHi = "आंवला (Indian Gooseberry)",
            nameEn = "Amla / Gooseberry",
            hindiEmoji = "🍏",
            seasonalSuitability = FruitSeason.WINTER_COLD,
            healthBenefitsHi = "संतरे से 20 गुना अधिक विटामिन C। फेफड़ों को मजबूत बनाता है, प्रदूषण व ठंड से बचाता है।",
            healthBenefitsEn = "20 times more Vitamin C than oranges. Strengthens lungs and combats winter smog.",
            waterPercentage = 82,
            vitamins = listOf("सुपर विटामिन C", "आयरन", "फाइबर"),
            bestTimeToEatHi = "सुबह एक चम्मच आंवला जूस या कच्चा आंवला शहद के साथ।",
            bestTimeToEatEn = "First thing in the morning with raw honey or as juice.",
            whyGoodTodayHi = "ठंडी हवा और स्मॉग में फेफड़ों की रक्षा करता है।",
            whyGoodTodayEn = "Guards throat and lungs from smog and cold air."
        ),
        FruitInfo(
            id = "guava",
            nameHi = "अमरूद (Guava)",
            nameEn = "Guava",
            hindiEmoji = "🍐",
            seasonalSuitability = FruitSeason.WINTER_COLD,
            healthBenefitsHi = "सर्दियों का सुपर-फ्रूट। पाचन तंत्र दुरुस्त रखता है और रोग प्रतिरोधक क्षमता कई गुना बढ़ाता है।",
            healthBenefitsEn = "Winter superfood high in fiber and pectin. Enhances gut health and immune defenses.",
            waterPercentage = 81,
            vitamins = listOf("विटामिन C", "डाइटरी फाइबर", "लाइकोपीन"),
            bestTimeToEatHi = "दोपहर के समय काले नमक के साथ खाएं।",
            bestTimeToEatEn = "In the afternoon with black salt.",
            whyGoodTodayHi = "ठंड में आलस्य दूर कर पेट को स्वस्थ रखता है।",
            whyGoodTodayEn = "Promotes strong digestion during cooler winter days."
        ),
        FruitInfo(
            id = "papaya",
            nameHi = "पपीता (Papaya)",
            nameEn = "Papaya",
            hindiEmoji = "🥭",
            seasonalSuitability = FruitSeason.ALL_SEASON,
            healthBenefitsHi = "पाचन एंजाइम (पपेन) से भरपूर। शरीर को गर्माहट देता है, त्वचा चमकदार बनाता है।",
            healthBenefitsEn = "Rich in digestive papain enzymes. Provides gentle warmth and glowing skin.",
            waterPercentage = 88,
            vitamins = listOf("विटामिन A", "विटामिन C", "पपेन एंजाइम"),
            bestTimeToEatHi = "सुबह खाली पेट या शाम को हल्का नाश्ता।",
            bestTimeToEatEn = "Empty stomach in morning or early evening.",
            whyGoodTodayHi = "हर मौसम में पेट और लिवर को पूरी तरह स्वस्थ रखता है।",
            whyGoodTodayEn = "Great digestive balancer for all weather conditions."
        ),
        FruitInfo(
            id = "apple",
            nameHi = "सेब (Apple)",
            nameEn = "Apple",
            hindiEmoji = "🍎",
            seasonalSuitability = FruitSeason.ALL_SEASON,
            healthBenefitsHi = "'एक सेब रोज खाओ, डॉक्टर को दूर भगाओ'। एंटीऑक्सीडेंट और फाइबर से भरपूर, दिल व दिमाग को तेज रखे।",
            healthBenefitsEn = "'An apple a day keeps the doctor away'. Rich in quercetin, supports heart, brain and lungs.",
            waterPercentage = 85,
            vitamins = listOf("विटामिन C", "क्वेरसेटिन", "पोटेशियम"),
            bestTimeToEatHi = "सुबह नाश्ते में छिलके सहित चबाकर खाएं।",
            bestTimeToEatEn = "Morning breakfast with skin on.",
            whyGoodTodayHi = "शरीर को संतुलित ऊर्जा और स्थिर स्टैमिना प्रदान करता है।",
            whyGoodTodayEn = "Provides steady cellular energy and sustained focus all day."
        )
    )

    fun getRecommendedFruits(temperatureCelsius: Double): WeatherFruitAdvice {
        val isVeryHot = temperatureCelsius >= 32.0
        val isHot = temperatureCelsius in 28.0..31.9
        val isModerate = temperatureCelsius in 20.0..27.9
        val isCold = temperatureCelsius in 12.0..19.9
        val isVeryCold = temperatureCelsius < 12.0

        val selectedFruits: List<FruitInfo> = when {
            isVeryHot || isHot -> {
                // Summer hydration fruits first
                fruits.filter { it.seasonalSuitability == FruitSeason.SUMMER_HEAT } +
                        fruits.filter { it.seasonalSuitability == FruitSeason.ALL_SEASON }
            }
            isCold || isVeryCold -> {
                // Winter immunity fruits first
                fruits.filter { it.seasonalSuitability == FruitSeason.WINTER_COLD } +
                        fruits.filter { it.seasonalSuitability == FruitSeason.ALL_SEASON }
            }
            else -> {
                // Pleasant moderate weather: mix of all season + citrus & apple
                fruits.filter { it.seasonalSuitability == FruitSeason.ALL_SEASON } +
                        fruits.filter { it.seasonalSuitability == FruitSeason.WINTER_COLD }.take(2) +
                        fruits.filter { it.seasonalSuitability == FruitSeason.SUMMER_HEAT }.take(2)
            }
        }

        val adviceHi = when {
            isVeryHot -> "आज बहुत तेज गर्मी और धूप है! शरीर में पानी की कमी (डिहाइड्रेशन) न होने दें। तरबूज, नारियल पानी और खीरा जरूर लें। अधिक पानी पिएं।"
            isHot -> "आज मध्यम गर्मी है। धूप में निकलने से पहले आम पना या नारियल पानी लें। रसीले मौसमी फल सेहत को तरोताजा रखेंगे।"
            isCold -> "आज मौसम में ठंडक बढ़ गई है। विटामिन C युक्त संतरा, आंवला और अनार खाएं ताकि जुकाम और ठंड से बचाव रहे।"
            isVeryCold -> "आज कड़ाके की ठंड है! गर्म तासीर वाले फल जैसे पपीता, खजूर, अनार और गुड़ का सेवन करें। ठंडे फल शाम को न खाएं।"
            else -> "आज मौसम बहुत सुहावना और अनुकूल है! सेब, संतरा और पपीता खाएं, यह पाचन और ताजगी के लिए श्रेष्ठ हैं।"
        }

        val adviceEn = when {
            isVeryHot -> "High heat alert! Prevent dehydration by enjoying watermelon, tender coconut, and cucumbers. Drink plenty of water."
            isHot -> "Warm sunny day! Enjoy hydrating juicy fruits and coconut water to stay refreshed and cool."
            isCold -> "Cooler weather today! Boost your immunity against cold and cough with Vitamin C rich oranges, amla and pomegranate."
            isVeryCold -> "Severe cold conditions! Prefer warm nourishing fruits like papaya, dates, and pomegranate. Avoid chilled fruits in evenings."
            else -> "Pleasant weather today! Apples, oranges and papayas are ideal for continuous energy and healthy digestion."
        }

        return WeatherFruitAdvice(
            weatherSummaryHi = adviceHi,
            weatherSummaryEn = adviceEn,
            fruits = selectedFruits,
            hydrationTipHi = if (isHot || isVeryHot) "आज कम से कम 3-4 लीटर पानी पिएं!" else "ठंड में भी कम से कम 2-2.5 लीटर गुनगुना पानी जरूर पिएं।",
            hydrationTipEn = if (isHot || isVeryHot) "Drink at least 3-4 liters of water today!" else "Drink at least 2-2.5 liters of warm water even in cool weather."
        )
    }
}

data class WeatherFruitAdvice(
    val weatherSummaryHi: String,
    val weatherSummaryEn: String,
    val hydrationTipHi: String,
    val hydrationTipEn: String,
    val fruits: List<FruitInfo>
)
