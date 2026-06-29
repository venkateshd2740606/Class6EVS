package com.class6evs.engine

import com.class6evs.domain.model.EvsCategory
import com.class6evs.domain.model.EvsLesson

object EvsLessonBank {

    val all: List<EvsLesson> = listOf(
        lesson(1, "Globe & Latitude-Longitude", EvsCategory.GEOGRAPHY, "🌍", "🧭",
            listOf(
                "A globe is a model of Earth shaped like a ball.",
                "Latitude lines run east-west and measure distance north or south of the equator.",
                "Longitude lines run north-south and measure distance east or west of the prime meridian.",
                "Priya finds her city using coordinates on a map.",
                "Maps and globes help us understand where places are on Earth."
            ),
            "Lines that measure distance north or south of the equator are called?",
            listOf("Latitude", "Longitude", "Equator only", "Border lines"), 0),
        lesson(2, "India's Physical Features", EvsCategory.GEOGRAPHY, "🏔️", "🗺️",
            listOf(
                "India has mountains, plains, plateaus, deserts, and coastal areas.",
                "The Himalayas in the north are young fold mountains with snow peaks.",
                "The Northern Plains are fertile and great for farming.",
                "The Deccan Plateau lies south of the Narmada River.",
                "Different landforms affect climate, crops, and how people live."
            ),
            "Which is a young fold mountain range in northern India?",
            listOf("Himalayas", "Aravalli", "Vindhya", "Satpura"), 0),
        lesson(3, "India's Climate", EvsCategory.GEOGRAPHY, "🌦️", "☀️",
            listOf(
                "Climate means the usual weather pattern of a place over many years.",
                "India has summer, monsoon, autumn, winter, and spring seasons.",
                "Monsoon winds bring most of India's rainfall.",
                "Coastal areas are often humid; deserts are dry and hot.",
                "Climate affects clothing, food, festivals, and farming."
            ),
            "Which season brings most rainfall to India?",
            listOf("Monsoon", "Summer only", "Winter only", "Spring only"), 0),
        lesson(4, "Natural Resources", EvsCategory.NATURE, "⛏️", "🌿",
            listOf(
                "Natural resources come from nature and help us live.",
                "Renewable resources like sunlight, wind, and water can be used again.",
                "Non-renewable resources like coal and petroleum take millions of years to form.",
                "Priya learns to save electricity and water at home.",
                "Using resources wisely keeps enough for future generations."
            ),
            "Which is a renewable natural resource?",
            listOf("Sunlight", "Coal", "Petroleum", "Iron ore"), 0),
        lesson(5, "Democracy", EvsCategory.CIVICS, "🗳️", "🏛️",
            listOf(
                "Democracy means people choose their leaders by voting.",
                "Every citizen has the right to vote after a certain age.",
                "Elections are held regularly in a democracy.",
                "Priya visits a mock election at school and learns to vote fairly.",
                "In democracy, everyone's opinion matters through the ballot."
            ),
            "In a democracy, leaders are chosen by?",
            listOf("Voting by citizens", "Birth only", "Lottery only", "No choice"), 0),
        lesson(6, "Government", EvsCategory.CIVICS, "🏛️", "📜",
            listOf(
                "Government makes rules and provides services like schools and hospitals.",
                "India has central, state, and local levels of government.",
                "Panchayats and municipalities work in villages and cities.",
                "Taxes help the government build roads, bridges, and parks.",
                "Good government listens to people and works for their welfare."
            ),
            "Who works at the village level in India?",
            listOf("Panchayat", "Only the President", "Only judges", "Foreign embassy"), 0),
        lesson(7, "Diversity in India", EvsCategory.SOCIETY, "🎭", "🌈",
            listOf(
                "India is home to many languages, religions, festivals, and food styles.",
                "People wear different clothes and celebrate unique traditions.",
                "Priya's class shares dishes from many states on culture day.",
                "Diversity makes our country colourful and interesting.",
                "Respecting differences helps everyone feel included."
            ),
            "What does diversity mean?",
            listOf("Many different cultures living together", "Everyone is the same", "Only one language", "No festivals"), 0),
        lesson(8, "Unity in Diversity", EvsCategory.SOCIETY, "🤝", "🇮🇳",
            listOf(
                "Though we are diverse, we are united as Indians.",
                "The national flag, anthem, and Constitution bind us together.",
                "During national events, people from all backgrounds join as one.",
                "Helping each other in floods or earthquakes shows unity.",
                "Unity in diversity is India's special strength."
            ),
            "What helps unite Indians despite differences?",
            listOf("Shared national symbols and values", "Ignoring each other", "Only one festival", "Closing schools"), 0),
        lesson(9, "Rural Life", EvsCategory.SOCIETY, "🌾", "🚜",
            listOf(
                "Villages have farms, ponds, and close-knit communities.",
                "Many families grow rice, wheat, vegetables, and raise animals.",
                "Bullock carts, tractors, and wells are common in rural areas.",
                "Priya visits her grandparents' village during harvest.",
                "Rural life depends on land, water, and seasons."
            ),
            "What is a main occupation in rural India?",
            listOf("Farming", "Only office work", "Space travel", "Deep-sea diving"), 0),
        lesson(10, "Urban Life", EvsCategory.SOCIETY, "🏙️", "🚌",
            listOf(
                "Cities have tall buildings, offices, markets, and busy roads.",
                "People use buses, metros, and autos to travel.",
                "Hospitals, universities, and museums are often in cities.",
                "Cities offer many jobs but also face traffic and pollution.",
                "Both rural and urban areas are important for the country."
            ),
            "Which is common in urban areas?",
            listOf("Apartments and offices", "Only farms", "No roads", "No schools"), 0),
        lesson(11, "Media", EvsCategory.SOCIETY, "📺", "📰",
            listOf(
                "Media includes newspapers, TV, radio, and the internet.",
                "News keeps us informed about events in our country and world.",
                "Priya reads a children's newspaper and watches an educational programme.",
                "Media can teach, entertain, and spread important messages.",
                "We should check if news is true before sharing it."
            ),
            "What does media help us do?",
            listOf("Stay informed", "Sleep only", "Avoid reading", "Hide facts"), 0),
        lesson(12, "Advertising", EvsCategory.SOCIETY, "📢", "🛒",
            listOf(
                "Advertisements tell people about products and services.",
                "Ads appear on TV, billboards, newspapers, and online.",
                "Some ads use cartoons and songs to attract children.",
                "Priya learns to ask parents before buying something shown in ads.",
                "Not everything in an advertisement may be exactly as shown."
            ),
            "Why should children be careful about ads?",
            listOf("Ads may make products look better than they are", "Ads are always false", "Ads are illegal", "Ads never use pictures"), 0),
        lesson(13, "Consumer Rights", EvsCategory.CIVICS, "🛡️", "⚖️",
            listOf(
                "Consumers are people who buy and use goods and services.",
                "We have the right to safe products and correct information.",
                "If a shop sells spoiled food, we can complain.",
                "Priya's mother keeps bills to return a faulty mixer.",
                "Consumer forums help solve problems between buyers and sellers."
            ),
            "What should you keep when buying something costly?",
            listOf("Bill or receipt", "Only the box", "Nothing", "A story book"), 0),
        lesson(14, "Historical Places", EvsCategory.HISTORY, "🏰", "🕌",
            listOf(
                "Historical places tell us about life in the past.",
                "Forts, temples, and monuments show art and architecture of old times.",
                "Priya visits a fort and learns how kings protected their kingdoms.",
                "Protecting heritage sites keeps history alive for future visitors.",
                "Many tourists come to India to see its rich heritage."
            ),
            "Why should we protect historical monuments?",
            listOf("They teach us about our past", "To break them", "To paint them black", "To sell stones"), 0),
        lesson(15, "Freedom Fighters", EvsCategory.HISTORY, "✊", "🇮🇳",
            listOf(
                "Freedom fighters worked bravely to free India from British rule.",
                "Mahatma Gandhi taught non-violence and led salt marches.",
                "Many leaders went to jail but never gave up hope.",
                "Priya acts in a school play about Rani Lakshmibai.",
                "We honour them on days like Independence Day."
            ),
            "Who is known for the principle of non-violence in India's freedom struggle?",
            listOf("Mahatma Gandhi", "A British general", "A film actor", "A cricket player"), 0),
        lesson(16, "UN & India Relations", EvsCategory.CIVICS, "🌐", "🕊️",
            listOf(
                "The United Nations (UN) was formed to promote peace among countries.",
                "India is a founding member of the UN.",
                "UN agencies help with health, food, education, and refugees.",
                "Countries discuss problems and try to solve them together.",
                "India sends peacekeepers to help in troubled regions."
            ),
            "What is a main goal of the United Nations?",
            listOf("World peace and cooperation", "Only sports", "Selling toys", "Building malls"), 0),
        lesson(17, "Disaster Preparedness", EvsCategory.SOCIETY, "🚨", "🏥",
            listOf(
                "Disasters like floods, earthquakes, and cyclones can harm people.",
                "Preparedness means planning before disaster strikes.",
                "Schools practice fire drills and earthquake safety.",
                "Priya packs an emergency kit with torch, water, and first-aid.",
                "Knowing helpline numbers and safe places saves lives."
            ),
            "What should be in a basic emergency kit?",
            listOf("Torch, water, and first-aid", "Only toys", "Only books", "Nothing"), 0),
        lesson(18, "Sustainability", EvsCategory.NATURE, "🌱", "♻️",
            listOf(
                "Sustainability means using resources so future generations can live well.",
                "Reduce, reuse, and recycle waste every day.",
                "Priya composts kitchen waste and carries a cloth bag.",
                "Solar panels and rainwater harvesting save energy and water.",
                "Small green habits protect our planet for all."
            ),
            "What are the three R's of sustainability?",
            listOf("Reduce, Reuse, Recycle", "Run, Rest, Repeat", "Read, Write, Remember", "Rain, River, Rock"), 0)
    )

    fun byId(id: Int): EvsLesson = all.first { it.id == id }

    fun byIndex(index: Int): EvsLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: EvsCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): EvsLesson = EvsLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
