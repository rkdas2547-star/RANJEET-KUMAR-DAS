package com.example.data

import com.example.model.Festival
import com.example.model.FestivalCategory
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object FestivalRepository {

    // Master list of prominent Indian & International festivals / special dates
    private val allFestivals = listOf(
        // January
        Festival("jan_1", "नव वर्ष", "New Year's Day", "1 जनवरी", "1 January", 1, 1, false, "शुक्ल पक्ष", "Shukla Paksha", "नये साल का पहला दिन", "First day of the new year", "नए संकल्प लें और खुशियां बांटें", "Celebrate fresh beginnings and joy", FestivalCategory.INTERNATIONAL),
        Festival("jan_14", "मकर संक्रांति / पोंगल", "Makar Sankranti / Pongal", "14 जनवरी", "14 January", 1, 14, false, "सूर्य उत्तरायण", "Surya Uttarayan", "सूर्य देव का मकर राशि में प्रवेश", "Sun transitions into Capricorn, harvest celebration", "तिल-गुड़ और पतंग उत्सव", "Eat sesame sweets and fly kites", FestivalCategory.TRADITIONAL),
        Festival("jan_26", "गणतंत्र दिवस", "Republic Day", "26 जनवरी", "26 January", 1, 26, false, "राष्ट्रीय पर्व", "National Festival", "भारत के संविधान लागू होने का दिन", "Honoring the Constitution of India", "तिरंगा फहराएं और देशभक्ति गीत गाएं", "Salute the tricolor with pride", FestivalCategory.NATIONAL),
        
        // February
        Festival("feb_14", "बसंत पंचमी / सरस्वती पूजा", "Vasant Panchami / Saraswati Puja", "14 फ़रवरी", "14 February", 2, 14, false, "माघ शुक्ल पंचमी", "Magha Shukla Panchami", "ज्ञान व कला की देवी माँ सरस्वती की पूजा", "Worship of Goddess of Knowledge Saraswati", "पीले वस्त्र पहनें और किताबों की पूजा करें", "Wear yellow and venerate books and instruments", FestivalCategory.TRADITIONAL),
        Festival("feb_28", "राष्ट्रीय विज्ञान दिवस", "National Science Day", "28 फ़रवरी", "28 February", 2, 28, false, "विज्ञान दिवस", "Science Day", "सीवी रमन द्वारा रमन प्रभाव की खोज", "Discovery of Raman Effect by CV Raman", "वैज्ञानिक सोच अपनाएं", "Celebrate innovation and scientific temper", FestivalCategory.NATIONAL),

        // March
        Festival("mar_8", "महाशिवरात्रि", "Maha Shivratri", "8 मार्च", "8 March", 3, 8, false, "फाल्गुन कृष्ण चतुर्दशी", "Phalguna Krishna Chaturdashi", "भगवान शिव और माता पार्वती का पावन मिलन", "Great night of Lord Shiva", "शिव आराधना और ॐ नमः शिवाय का जाप", "Fast and meditate on inner peace", FestivalCategory.TRADITIONAL),
        Festival("mar_25", "होली (रंगोत्सव)", "Holi (Festival of Colors)", "25 मार्च", "25 March", 3, 25, false, "फाल्गुन पूर्णिमा", "Phalguna Purnima", "रंगों और प्रेम का महात्यौहार, बुराई पर अच्छाई की जीत", "Celebration of colors, love and triumph of good", "गुलाल लगाएं और गुजिया खाएं", "Spread colorful joy and sweets", FestivalCategory.TRADITIONAL),

        // April
        Festival("apr_9", "चैत्र नवरात्रि / गुड़ी पड़वा", "Chaitra Navratri / Gudi Padwa", "9 अप्रैल", "9 April", 4, 9, false, "चैत्र शुक्ल प्रतिपदा", "Chaitra Shukla Pratipada", "हिन्दू नववर्ष और माँ दुर्गा की आराधना", "Hindu New Year and Navratri worship begins", "घटस्थापना व उपवास", "Fast and invoke divine feminine strength", FestivalCategory.TRADITIONAL),
        Festival("apr_11", "ईद-उल-फ़ित्र", "Eid-ul-Fitr", "11 अप्रैल", "11 April", 4, 11, false, "शव्वाल पहली तारीख", "1st Shawwal", "रमज़ान के पवित्र महीने की समाप्ति पर खुशी का पर्व", "Joyful celebration concluding holy month of Ramadan", "गले मिलें, सेवइयां खाएं और ईदी दें", "Share sweet vermicelli, embrace peace and charity", FestivalCategory.TRADITIONAL),
        Festival("apr_17", "राम नवमी", "Ram Navami", "17 अप्रैल", "17 April", 4, 17, false, "चैत्र शुक्ल नवमी", "Chaitra Shukla Navami", "मर्यादा पुरुषोत्तम भगवान श्री राम का जन्मोत्सव", "Birth of Lord Rama", "रामायण पाठ व भजन", "Recite Ramayana and celebrate truth and virtue", FestivalCategory.TRADITIONAL),

        // August
        Festival("aug_15", "स्वतंत्रता दिवस", "Independence Day", "15 अगस्त", "15 August", 8, 15, false, "राष्ट्रीय पर्व", "National Day", "भारत की आजादी का पावन दिवस", "India's Independence Day celebration", "देश के वीरों को नमन करें", "Honor national freedom and progress", FestivalCategory.NATIONAL),
        Festival("aug_19", "रक्षाबंधन", "Raksha Bandhan", "19 अगस्त", "19 August", 8, 19, false, "श्रावण पूर्णिमा", "Shravana Purnima", "भाई-बहन के पवित्र प्रेम और रक्षा का संकल्प", "Sacred bond of brothers and sisters", "राखी बांधें और उपहार दें", "Tie sacred thread and share sweets", FestivalCategory.TRADITIONAL),
        Festival("aug_26", "श्री कृष्ण जन्माष्टमी", "Krishna Janmashtami", "26 अगस्त", "26 August", 8, 26, false, "भाद्रपद कृष्ण अष्टमी", "Bhadrapada Krishna Ashtami", "भगवान श्री कृष्ण का प्राकट्य दिवस", "Birth of Lord Krishna", "माखन-मिश्री का भोग और मटकी फोड़", "Fast till midnight and enjoy festive music", FestivalCategory.TRADITIONAL),

        // September
        Festival("sep_7", "गणेश चतुर्थी", "Ganesh Chaturthi", "7 सितंबर", "7 September", 9, 7, false, "भाद्रपद शुक्ल चतुर्थी", "Bhadrapada Shukla Chaturthi", "विघ्नहर्ता भगवान श्री गणेश का आगमन", "Arrival of Lord Ganesha, remover of obstacles", "मोदक का भोग और आरती", "Worship Lord Ganesha with sweet modaks", FestivalCategory.TRADITIONAL),
        Festival("sep_17", "अनंत चतुर्दशी / गणेश विसर्जन", "Anant Chaturdashi", "17 सितंबर", "17 September", 9, 17, false, "भाद्रपद शुक्ल चतुर्दशी", "Bhadrapada Shukla Chaturdashi", "गणपति बप्पा का विसर्जन और अनंत व्रत", "Ganesh Visarjan and vow of eternity", "गणपति बप्पा मोरया के जयकारे", "Joyous farewell to Lord Ganesha", FestivalCategory.TRADITIONAL),

        // October
        Festival("oct_2", "गांधी जयंती", "Gandhi Jayanti", "2 अक्टूबर", "2 October", 10, 2, false, "राष्ट्रीय पर्व", "National Day", "राष्ट्रपिता महात्मा गांधी का जन्मदिन - सत्य व अहिंसा", "Birthday of Mahatma Gandhi - Truth and Non-violence", "स्वच्छता और अहिंसा का संकल्प लें", "Practice truth, simplicity and cleanliness", FestivalCategory.NATIONAL),
        Festival("oct_3", "शारदीय नवरात्रि प्रारंभ", "Shardiya Navratri Begins", "3 अक्टूबर", "3 October", 10, 3, false, "आश्विन शुक्ल प्रतिपदा", "Ashwin Shukla Pratipada", "माँ दुर्गा के नौ रूपों की पावन भक्ति का आरंभ", "Commencement of 9 holy nights of Goddess Durga", "कलश स्थापना और डांडिया/गरबा", "Perform Kalash Sthapana and holy fast", FestivalCategory.TRADITIONAL),
        Festival("oct_4", "नवरात्रि द्वितीय दिवस (माँ ब्रह्मचारिणी पूजा)", "Navratri Day 2 (Maa Brahmacharini)", "4 अक्टूबर", "4 October", 10, 4, false, "आश्विन शुक्ल द्वितीया", "Ashwin Shukla Dwitiya", "तपस्या और संयम की देवी माँ ब्रह्मचारिणी की पूजा", "Worship of Maa Brahmacharini for discipline and penance", "माता को शक्कर व पंचामृत का भोग लगाएं", "Offer holy prayers for focus and wisdom", FestivalCategory.TRADITIONAL),
        Festival("oct_11", "महानवमी / दुर्गा पूजा", "Maha Navami / Durga Puja", "11 अक्टूबर", "11 October", 10, 11, false, "आश्विन शुक्ल नवमी", "Ashwin Shukla Navami", "माँ दुर्गा की महिषासुरमर्दिनी स्वरूप की विजय", "Victory of Goddess Durga, Kanya Pujan", "कन्या पूजन व हलवा-चना का प्रसाद", "Perform Kanya Pujan and distribute sweets", FestivalCategory.TRADITIONAL),
        Festival("oct_12", "विजयादशमी (दशहरा)", "Vijayadashami (Dussehra)", "12 अक्टूबर", "12 October", 10, 12, false, "आश्विन शुक्ल दशमी", "Ashwin Shukla Dashami", "बुराई पर अच्छाई और रावण पर श्री राम की विजय", "Victory of Lord Rama over Ravana, good over evil", "शस्त्र पूजा और रावण दहन दर्शन", "Celebrate righteousness and new auspicious ventures", FestivalCategory.TRADITIONAL),
        Festival("oct_20", "करवा चौथ", "Karwa Chauth", "20 अक्टूबर", "20 October", 10, 20, false, "कार्तिक कृष्ण चतुर्थी", "Kartika Krishna Chaturthi", "सुहाग की लंबी उम्र के लिए निर्जला व्रत", "Auspicious fasting for longevity of spouse", "चंद्रमा को अर्घ्य देकर व्रत खोलें", "Offer prayer to the moon and celebrate love", FestivalCategory.TRADITIONAL),
        Festival("oct_29", "धनतेरस", "Dhanteras", "29 अक्टूबर", "29 October", 10, 29, false, "कार्तिक कृष्ण त्रयोदशी", "Kartika Krishna Trayodashi", "आरोग्य के देवता भगवान धन्वंतरि की पूजा", "Festival of wealth and God of Health Dhanvantari", "बर्तन या सोने-चांदी की खरीदारी और दीपदान", "Light Yamadeep and buy auspicious utensils", FestivalCategory.TRADITIONAL),
        Festival("oct_31", "दीपावली (दिवाली)", "Diwali (Festival of Lights)", "31 अक्टूबर", "31 October", 10, 31, false, "कार्तिक अमावस्या", "Kartika Amavasya", "रोशनी का महापर्व, माँ लक्ष्मी और श्री गणेश पूजन", "Grand festival of lights, Goddess Lakshmi worship", "दीपक जलाएं, मिठाई बांटें और खुशियां फैलाएं", "Light clay lamps and share sweets with all", FestivalCategory.TRADITIONAL),

        // November
        Festival("nov_2", "गोवर्धन पूजा / भाई दूज", "Govardhan Puja / Bhai Dooj", "2 नवंबर", "2 November", 11, 2, false, "कार्तिक शुक्ल द्वितीया", "Kartika Shukla Dwitiya", "भगवान श्री कृष्ण की गोवर्धन लीला और भाई-बहन का प्रेम", "Lord Krishna's Govardhan worship and Bhai Dooj", "अन्नकूट का भोग और भाई को तिलक", "Celebrate fraternal affection and festive feast", FestivalCategory.TRADITIONAL),
        Festival("nov_7", "छठ पूजा (संध्या अर्घ्य)", "Chhath Puja (Sandhya Arghya)", "7 नवंबर", "7 November", 11, 7, false, "कार्तिक शुक्ल षष्ठी", "Kartika Shukla Shashthi", "सूर्य देव और छठी मइया का महापर्व", "Reverence to Sun God and Chhathi Maiya", "डूबते व उगते सूर्य को अर्घ्य और ठेकुआ प्रसाद", "Offer holy prayers to the rising and setting Sun", FestivalCategory.TRADITIONAL),
        Festival("nov_15", "गुरु नानक जयंती (प्रकाश पर्व)", "Guru Nanak Jayanti", "15 नवंबर", "15 November", 11, 15, false, "कार्तिक पूर्णिमा", "Kartika Purnima", "सिख धर्म के प्रथम गुरु, गुरु नानक देव जी का जन्मोत्सव", "Birth anniversary of Guru Nanak Dev Ji", "गुरुद्वारे में अरदास और लंगर सेवा", "Visit Gurdwara, attend kirtan and partake in langar", FestivalCategory.TRADITIONAL),

        // December
        Festival("dec_25", "क्रिसमस (बड़ा दिन)", "Christmas", "25 दिसंबर", "25 December", 12, 25, false, "25 दिसंबर", "25 December", "प्रभु यीशु मसीह का जन्मोत्सव - शांति और प्रेम का संदेश", "Birth of Jesus Christ - Message of peace and goodwill", "क्रिसमस ट्री सजाएं और केक बांटें", "Decorate tree, sing carols and share gifts", FestivalCategory.TRADITIONAL)
    )

    fun getTodayDetails(date: Date = Date()): TodayDateInfo {
        val cal = Calendar.getInstance().apply { time = date }
        val dayOfMonth = cal.get(Calendar.DAY_OF_MONTH)
        val month = cal.get(Calendar.MONTH) + 1 // 1-12
        val year = cal.get(Calendar.YEAR)
        val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)

        val daysHi = arrayOf("", "रविवार", "सोमवार", "मंगलवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार")
        val daysEn = arrayOf("", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")

        val monthsHi = arrayOf(
            "", "जनवरी", "फ़रवरी", "मार्च", "अप्रैल", "मई", "जून",
            "जुलाई", "अगस्त", "सितंबर", "अक्टूबर", "नवंबर", "दिसंबर"
        )
        val monthsEn = arrayOf(
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        )

        val dayNameHi = daysHi.getOrElse(dayOfWeek) { "आज" }
        val dayNameEn = daysEn.getOrElse(dayOfWeek) { "Today" }
        val monthNameHi = monthsHi.getOrElse(month) { "" }
        val monthNameEn = monthsEn.getOrElse(month) { "" }

        val formattedDateHi = "$dayOfMonth $monthNameHi $year"
        val formattedDateEn = "$monthNameEn $dayOfMonth, $year"

        // Search for festival on this date
        val todayFestival = allFestivals.firstOrNull { it.month == month && it.day == dayOfMonth }

        // Find upcoming festivals
        val upcomingFestivals = allFestivals.filter {
            it.month > month || (it.month == month && it.day > dayOfMonth)
        }.take(3)

        // Hindi Hindu month approximation
        val hinduCalendarTithi = getApproximateHinduPanchang(month, dayOfMonth)

        return TodayDateInfo(
            dayOfMonth = dayOfMonth,
            month = month,
            year = year,
            dayNameHi = dayNameHi,
            dayNameEn = dayNameEn,
            dateFormattedHi = formattedDateHi,
            dateFormattedEn = formattedDateEn,
            festivalToday = todayFestival,
            upcomingFestivals = upcomingFestivals,
            hinduTithiHi = hinduCalendarTithi.tithiHi,
            hinduTithiEn = hinduCalendarTithi.tithiEn,
            hinduMonthHi = hinduCalendarTithi.monthHi,
            hinduMonthEn = hinduCalendarTithi.monthEn
        )
    }

    private fun getApproximateHinduPanchang(month: Int, day: Int): HinduDateApprox {
        return when (month) {
            1 -> HinduDateApprox("पौष - माघ", "Pausha - Magha", "शुक्ल पक्ष", "Shukla Paksha")
            2 -> HinduDateApprox("माघ - फाल्गुन", "Magha - Phalguna", "कृष्ण/शुक्ल पक्ष", "Krishna/Shukla Paksha")
            3 -> HinduDateApprox("फाल्गुन - चैत्र", "Phalguna - Chaitra", "शुक्ल पक्ष (होली माह)", "Shukla Paksha (Holi)")
            4 -> HinduDateApprox("चैत्र - वैशाख", "Chaitra - Vaishakha", "नव संवत्सर", "Nav Samvatsar")
            5 -> HinduDateApprox("वैशाख - ज्येष्ठ", "Vaishakha - Jyeshtha", "शुक्ल पक्ष", "Shukla Paksha")
            6 -> HinduDateApprox("ज्येष्ठ - आषाढ़", "Jyeshtha - Ashadha", "ग्रीष्म ऋतु", "Summer Season")
            7 -> HinduDateApprox("आषाढ़ - श्रावण", "Ashadha - Shravana", "वर्षा ऋतु प्रारंभ", "Monsoon Begins")
            8 -> HinduDateApprox("श्रावण - भाद्रपद", "Shravana - Bhadrapada", "सावन मास / हर-हर महादेव", "Holy Sawan Month")
            9 -> HinduDateApprox("भाद्रपद - आश्विन", "Bhadrapada - Ashwin", "पितृ पक्ष / नवरात्र", "Pitru Paksha / Navratri")
            10 -> HinduDateApprox("आश्विन - कार्तिक", "Ashwin - Kartika", "शारदीय नवरात्र / दीपोत्सव", "Navratri / Festive Season")
            11 -> HinduDateApprox("कार्तिक - मार्गशीर्ष", "Kartika - Margashirsha", "कार्तिक पूर्णिमा", "Kartika Purnima")
            else -> HinduDateApprox("मार्गशीर्ष - पौष", "Margashirsha - Pausha", "हेमंत ऋतु", "Winter Season")
        }
    }
}

data class HinduDateApprox(
    val monthHi: String,
    val monthEn: String,
    val tithiHi: String,
    val tithiEn: String
)

data class TodayDateInfo(
    val dayOfMonth: Int,
    val month: Int,
    val year: Int,
    val dayNameHi: String,
    val dayNameEn: String,
    val dateFormattedHi: String,
    val dateFormattedEn: String,
    val festivalToday: Festival?,
    val upcomingFestivals: List<Festival>,
    val hinduTithiHi: String,
    val hinduTithiEn: String,
    val hinduMonthHi: String,
    val hinduMonthEn: String
)
