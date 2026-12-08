package com.example.data

data class City(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val stateHi: String,
    val stateEn: String,
    val latitude: Double,
    val longitude: Double
)

object CityRepository {
    val defaultCities = listOf(
        City("delhi", "नई दिल्ली", "New Delhi", "दिल्ली", "Delhi", 28.6139, 77.2090),
        City("mumbai", "मुंबई", "Mumbai", "महाराष्ट्र", "Maharashtra", 19.0760, 72.8777),
        City("jaipur", "जयपुर", "Jaipur", "राजस्थान", "Rajasthan", 26.9124, 75.7873),
        City("lucknow", "लखनऊ", "Lucknow", "उत्तर प्रदेश", "Uttar Pradesh", 26.8467, 80.9462),
        City("patna", "पटना", "Patna", "बिहार", "Bihar", 25.5941, 85.1376),
        City("bhopal", "भोपाल", "Bhopal", "मध्य प्रदेश", "Madhya Pradesh", 23.2599, 77.4126),
        City("kolkata", "कोलकाता", "Kolkata", "पश्चिम बंगाल", "West Bengal", 22.5726, 88.3639),
        City("bengaluru", "बेंगलुरु", "Bengaluru", "कर्नाटक", "Karnataka", 12.9716, 77.5946),
        City("ahmedabad", "अहमदाबाद", "Ahmedabad", "गुजरात", "Gujarat", 23.0225, 72.5714),
        City("varanasi", "वाराणसी (काशी)", "Varanasi", "उत्तर प्रदेश", "Uttar Pradesh", 25.3176, 82.9739),
        City("ranchi", "रांची", "Ranchi", "झारखंड", "Jharkhand", 23.3441, 85.3096),
        City("chandigarh", "चंडीगढ़", "Chandigarh", "पंजाब/हरियाणा", "Punjab/Haryana", 30.7333, 76.7794),
        City("shimla", "शिमला", "Shimla", "हिमाचल प्रदेश", "Himachal Pradesh", 31.1048, 77.1734),
        City("srinagar", "श्रीनगर", "Srinagar", "जम्मू और कश्मीर", "Jammu & Kashmir", 34.0837, 74.7973),
        City("pune", "पुणे", "Pune", "महाराष्ट्र", "Maharashtra", 18.5204, 73.8567),
        City("hyderabad", "हैदराबाद", "Hyderabad", "तेलंगाना", "Telangana", 17.3850, 78.4867),
        City("chennai", "चेन्नई", "Chennai", "तमिलनाडु", "Tamil Nadu", 13.0827, 80.2707),
        City("guwahati", "गुवाहाटी", "Guwahati", "असम", "Assam", 26.1445, 91.7362),
        City("indore", "इंदौर", "Indore", "मध्य प्रदेश", "Madhya Pradesh", 22.7196, 75.8577),
        City("dehradun", "देहरादून", "Dehradun", "उत्तराखंड", "Uttarakhand", 30.3165, 78.0322)
    )

    fun searchCities(query: String): List<City> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return defaultCities
        return defaultCities.filter {
            it.nameEn.lowercase().contains(trimmed) ||
            it.nameHi.contains(trimmed) ||
            it.stateEn.lowercase().contains(trimmed) ||
            it.stateHi.contains(trimmed)
        }
    }
}
