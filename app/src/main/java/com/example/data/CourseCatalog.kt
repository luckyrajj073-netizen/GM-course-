package com.example.data

import com.example.R

object CourseCatalog {

    val chapters: List<Chapter> = listOf(
        Chapter(
            id = "ch1",
            number = 1,
            title = "YouTube चैनल की शुरुआत",
            subtitle = "नया चैनल बनाना और प्रोफेशनल सेटअप करना",
            artworkRes = R.drawable.img_chapter_setup_1798082464364,
        ),
        Chapter(
            id = "ch2",
            number = 2,
            title = "वीडियो बनाना और मोबाइल एडिटिंग",
            subtitle = "शूटिंग, साफ़ आवाज़ और मोबाइल पर आसान एडिटिंग",
            artworkRes = R.drawable.img_chapter_editing_1798082463621,
        ),
        Chapter(
            id = "ch3",
            number = 3,
            title = "थंबनेल, टाइटल और अपलोड",
            subtitle = "क्लिक-योग्य थंबनेल, SEO और सही अपलोड तरीका",
            artworkRes = R.drawable.img_chapter_editing_1798082463621,
        ),
        Chapter(
            id = "ch4",
            number = 4,
            title = "व्यूज़ और सब्सक्राइबर्स बढ़ाएं",
            subtitle = "ग्रोथ रणनीति, Shorts और नियमित अपलोड",
            artworkRes = R.drawable.img_chapter_growth_1798082465941,
        ),
        Chapter(
            id = "ch5",
            number = 5,
            title = "मोनेटाइजेशन और कमाई",
            subtitle = "YouTube के नियम और कमाई के असली तरीके",
            artworkRes = R.drawable.img_chapter_growth_1798082465941,
        ),
    )

    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "l1",
            chapterId = "ch1",
            chapterNumber = 1,
            lessonNumber = 1,
            title = "YouTube चैनल कैसे बनाएं",
            shortSummary = "मोबाइल से सिर्फ 5 मिनट में सुरक्षित Google अकाउंट और अपना पहला ब्रांड चैनल बनाएं।",
            durationMinutes = 8,
            isFreePreview = true,
            thumbnailRes = R.drawable.img_chapter_setup_1798082464364,
            slides = listOf(
                LessonSlide(
                    title = "सही विषय (Niche) चुनें",
                    body = "चैनल बनाने से पहले तय करें कि आप किस विषय पर वीडियो बनाएंगे — जैसे पढ़ाई, कुकिंग, टेक टिप्स, ब्लॉग या मोटिवेशन।",
                    tip = "ऐसा विषय चुनें जिस पर आप बिना थके 50 से ज्यादा वीडियो बना सकें।",
                ),
                LessonSlide(
                    title = "नया Google अकाउंट बनाएं",
                    body = "अपने चैनल के लिए एक अलग और सुरक्षित Gmail बनाएं। पासवर्ड मजबूत रखें और 2-Step Verification तुरंत चालू करें।",
                    tip = "चैनल का ईमेल किसी अनजान व्यक्ति या कमेंट में कभी शेयर न करें।",
                ),
                LessonSlide(
                    title = "आसान और याद रहने वाला नाम",
                    body = "चैनल का नाम छोटा, हिंदी या आसान अंग्रेज़ी में रखें जिसे लोग बोलकर आसानी से खोज सकें।",
                    tip = "नाम रखने से पहले YouTube पर सर्च करें कि वही नाम किसी बड़े चैनल का तो नहीं है।",
                ),
                LessonSlide(
                    title = "चैनल बनाकर हैंडल (@) सेट करें",
                    body = "YouTube ऐप में 'You' टैब पर जाकर 'Create a channel' चुनें, नाम लिखें और एक साफ़ हैंडल सेट करें।",
                    tip = "हैंडल और चैनल का नाम एक जैसा रखने से पहचान जल्दी बनती है।",
                ),
            ),
            keyTakeaways = listOf(
                "चैनल का विषय हमेशा एक साफ फोकस में रखें।",
                "2-Step Verification पहले दिन से ऑन करना ज़रूरी है।",
                "छोटा और आसान नाम दर्शकों को याद रहता है।",
            ),
            actionChecklist = listOf(
                "अपना मुख्य विषय (Niche) कॉपी में लिखें",
                "चैनल के लिए सुरक्षित Gmail और 2-Step Verification सेट करें",
                "3 अच्छे चैनल नाम सोचकर सबसे आसान नाम चुनें",
                "YouTube ऐप में अपना चैनल और @handle बनाएं",
            ),
            copyableTemplateTitle = "चैनल बायो (About) टेम्पलेट",
            copyableTemplate = "नमस्ते दोस्तों! [चैनल का नाम] में आपका स्वागत है। इस चैनल पर आपको हर हफ्ते [आपका विषय] से जुड़े आसान हिंदी वीडियो मिलेंगे। नए वीडियो के लिए Subscribe ज़रूर करें!",
            youtubeSearchQuery = "how to create youtube channel on mobile hindi beginner",
        ),
        Lesson(
            id = "l2",
            chapterId = "ch1",
            chapterNumber = 1,
            lessonNumber = 2,
            title = "YouTube चैनल कैसे सेटअप करें",
            shortSummary = "प्रोफ़ाइल फोटो, बैनर, डिस्क्रिप्शन, कीवर्ड्स और फोन नंबर वेरिफिकेशन पूरा करें।",
            durationMinutes = 11,
            isFreePreview = true,
            thumbnailRes = R.drawable.img_chapter_setup_1798082464364,
            slides = listOf(
                LessonSlide(
                    title = "प्रोफ़ाइल फोटो और चैनल बैनर",
                    body = "साफ़ चेहरे वाली फोटो या सरल लोगो लगाएं। बैनर में एक लाइन में बताएं कि दर्शक को चैनल पर क्या मिलेगा।",
                    tip = "बैनर में ज़रूरी टेक्स्ट हमेशा बीच वाले हिस्से में रखें ताकि मोबाइल पर कटे नहीं।",
                ),
                LessonSlide(
                    title = "फोन नंबर वेरिफिकेशन करें",
                    body = "YouTube Studio → Settings → Channel → Feature eligibility में जाकर Intermediate features चालू करें।",
                    tip = "वेरिफाई किए बिना आप कस्टम थंबनेल और 15 मिनट से लंबे वीडियो अपलोड नहीं कर पाएंगे।",
                ),
                LessonSlide(
                    title = "चैनल कीवर्ड्स और देश चुनें",
                    body = "Basic Info में अपना देश India चुनें और अपने विषय से जुड़े 8 से 12 आसान हिंदी-अंग्रेज़ी कीवर्ड जोड़ें।",
                    tip = "कीवर्ड्स से YouTube को समझ आता है कि आपका चैनल किस दर्शक को दिखाना है।",
                ),
                LessonSlide(
                    title = "Upload Defaults सेट करें",
                    body = "डिस्क्रिप्शन के नीचे रहने वाली जानकारी, सोशल लिंक और भाषा (Hindi) को डिफ़ॉल्ट में सेव कर दें।",
                    tip = "इससे हर बार वीडियो अपलोड करते समय आपका काफी समय बचेगा।",
                ),
            ),
            keyTakeaways = listOf(
                "कस्टम थंबनेल के लिए फोन नंबर वेरिफाई करना सबसे ज़रूरी कदम है।",
                "चैनल बैनर को मोबाइल व्यू के हिसाब से साफ और बड़ा बनाएं।",
                "Upload Defaults से आपका काम तेज़ और प्रोफेशनल बनता है।",
            ),
            actionChecklist = listOf(
                "साफ़ प्रोफ़ाइल फोटो या लोगो अपलोड करें",
                "चैनल का फोन नंबर वेरिफिकेशन पूरा करें",
                "चैनल देश (India) और 10 विषय कीवर्ड्स डालें",
                "Upload Defaults में भाषा Hindi सेट करें",
            ),
            youtubeSearchQuery = "youtube channel full setup settings mobile hindi",
        ),
        Lesson(
            id = "l3",
            chapterId = "ch2",
            chapterNumber = 2,
            lessonNumber = 3,
            title = "YouTube वीडियो कैसे बनाएं",
            shortSummary = "कम बजट में मोबाइल कैमरे से साफ़ और आकर्षक वीडियो प्लान व शूट करना सीखें।",
            durationMinutes = 12,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_editing_1798082463621,
            slides = listOf(
                LessonSlide(
                    title = "पहले 3 लाइन की स्क्रिप्ट लिखें",
                    body = "हर वीडियो को तीन हिस्सों में बांटें — हुक (शुरुआती 15 सेकंड), मुख्य बात (Step-by-step), और निष्कर्ष।",
                    tip = "पहले 10 सेकंड में ही बताएं कि इस वीडियो से दर्शक को क्या फायदा मिलेगा।",
                ),
                LessonSlide(
                    title = "मोबाइल कैमरा सेटिंग्स",
                    body = "हमेशा 16:9 (आड़ा/Landscape) लंबे वीडियो के लिए और 9:16 (खड़ा/Portrait) Shorts के लिए शूट करें।",
                    tip = "रिकॉर्डिंग शुरू करने से पहले कैमरे का लेंस मुलायम कपड़े से ज़रूर साफ़ करें।",
                ),
                LessonSlide(
                    title = "प्राकृतिक रोशनी (Lighting) का इस्तेमाल",
                    body = "महंगी लाइट ज़रूरी नहीं — खिड़की के सामने खड़े होकर शूट करें ताकि रोशनी सीधे आपके चेहरे पर पड़े।",
                    tip = "रोशनी कभी भी आपके पीछे नहीं होनी चाहिए, वरना चेहरा काला दिखेगा।",
                ),
                LessonSlide(
                    title = "साफ़ आवाज़ सबसे जरूरी है",
                    body = "कमरे का पंखा बंद रखें और फोन को पास रखें या एक बजट कॉलर माइक का इस्तेमाल करें।",
                    tip = "दर्शक हल्की वीडियो क्वालिटी सह लेते हैं, लेकिन खराब आवाज़ पर तुरंत वीडियो छोड़ देते हैं।",
                ),
            ),
            keyTakeaways = listOf(
                "लंबे वीडियो के लिए फोन हमेशा Landscape (आड़ा) रखें।",
                "शुरुआती 15 सेकंड का हुक वॉच टाइम बढ़ाता है।",
                "अच्छी रोशनी और साफ़ आवाज़ महंगे कैमरे से ज्यादा ज़रूरी हैं।",
            ),
            actionChecklist = listOf(
                "अगले वीडियो के लिए 3-हिस्सों वाली स्क्रिप्ट लिखें",
                "कैमरा लेंस साफ़ करके खिड़की की रोशनी में टेस्ट क्लिप लें",
                "पंखा बंद करके 30 सेकंड का ऑडियो टेस्ट सुनें",
            ),
            youtubeSearchQuery = "how to shoot youtube video with mobile phone hindi",
        ),
        Lesson(
            id = "l4",
            chapterId = "ch2",
            chapterNumber = 2,
            lessonNumber = 4,
            title = "मोबाइल से वीडियो एडिटिंग कैसे करें",
            shortSummary = "मुफ़्त मोबाइल एडिटिंग ऐप्स में कट लगाना, आवाज़ साफ़ करना, टेक्स्ट और म्यूज़िक जोड़ना सीखें।",
            durationMinutes = 15,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_editing_1798082463621,
            slides = listOf(
                LessonSlide(
                    title = "फालतू हिस्से (Dead Space) काटें",
                    body = "वीडियो टाइमलाइन पर 'Split' और 'Delete' का उपयोग करके चुप रहने वाले और गलत बोले गए हिस्से हटा दें।",
                    tip = "तेज़ और साफ कट लगाने से दर्शक वीडियो पूरा देखते हैं।",
                ),
                LessonSlide(
                    title = "टेक्स्ट और B-Roll जोड़ें",
                    body = "महत्वपूर्ण शब्दों को स्क्रीन पर बड़े, साफ हिंदी/अंग्रेज़ी अक्षरों में लिखें और बीच-बीच में संबंधित फोटो/क्लिप लगाएं।",
                    tip = "टेक्स्ट को स्क्रीन पर कम से कम 2–3 सेकंड रखें ताकि पढ़ा जा सके।",
                ),
                LessonSlide(
                    title = "बैकग्राउंड म्यूज़िक और वॉल्यूम बैलेंस",
                    body = "केवल YouTube Audio Library से कॉपीराइट-फ्री संगीत लें और उसका वॉल्यूम 8% से 12% के बीच रखें।",
                    tip = "आपकी आवाज़ हमेशा संगीत से बहुत साफ़ और ऊँची सुनाई देनी चाहिए।",
                ),
                LessonSlide(
                    title = "सही क्वालिटी में Export करें",
                    body = "वीडियो को हमेशा 1080p (Full HD) और 30fps पर सेव करें ताकि क्वालिटी भी बढ़िया रहे और फ़ाइल बहुत भारी न हो।",
                    tip = "Export करने के बाद पूरा वीडियो एक बार हेडफोन लगाकर चेक करें।",
                ),
            ),
            keyTakeaways = listOf(
                "चुप रहने वाले हिस्से हटाने से ऑडियंस रिटेंशन बढ़ता है।",
                "सिर्फ कॉपीराइट-फ्री म्यूज़िक ही उपयोग करें।",
                "1080p 30fps YouTube के लिए सबसे संतुलित Export सेटिंग है।",
            ),
            actionChecklist = listOf(
                "अपनी टेस्ट क्लिप को मोबाइल एडिटर में इम्पोर्ट करें",
                "सभी खाली/गलत हिस्से Split करके हटाएं",
                "हल्का कॉपीराइट-फ्री बैकग्राउंड म्यूज़िक (10% वॉल्यूम) जोड़ें",
                "1080p में वीडियो Export करके पूरा चेक करें",
            ),
            youtubeSearchQuery = "mobile video editing tutorial for youtube beginners hindi",
        ),
        Lesson(
            id = "l5",
            chapterId = "ch2",
            chapterNumber = 2,
            lessonNumber = 5,
            title = "आवाज़ और लाइटिंग को प्रो बनाएं",
            shortSummary = "बिना महंगे स्टूडियो के घर की लाइट और फोन से क्रिस्प ऑडियो-वीडियो क्वालिटी तैयार करें।",
            durationMinutes = 9,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_editing_1798082463621,
            slides = listOf(
                LessonSlide(
                    title = "इको (गूँज) कम करने का देसी तरीका",
                    body = "खाली कमरे में आवाज़ गूँजती है। पर्दे, बिस्तर या कुशन वाले कमरे में रिकॉर्डिंग करें।",
                    tip = "एक छोटी सी तौलिया या कंबल पास होने से भी गूँज आधी हो जाती है।",
                ),
                LessonSlide(
                    title = "एक जैसी रोशनी रखें",
                    body = "चेहरे पर 45-डिग्री एंगल से सॉफ्ट लाइट दें ताकि एक तरफ हल्की परछाई और गहराई दिखे।",
                    tip = "बैकग्राउंड में एक छोटा वॉर्म लैंप रखने से वीडियो तुरंत प्रोफेशनल लगता है।",
                ),
                LessonSlide(
                    title = "फ्रेमिंग और Eye Contact",
                    body = "मोबाइल को अपनी आँखों की ऊँचाई पर रखें और स्क्रीन के बजाय सीधे कैमरा लेंस में देखकर बोलें।",
                    tip = "ऐसा करने से दर्शक को लगता है आप सीधे उनसे बात कर रहे हैं।",
                ),
            ),
            keyTakeaways = listOf(
                "पर्दे और कुशन कमरे की गूँज को कम करते हैं।",
                "हमेशा आँखों की ऊँचाई पर कैमरा रखें और लेंस में देखें।",
            ),
            actionChecklist = listOf(
                "कमरे में गूँज कम करने वाला सबसे शांत कोना चुनें",
                "ट्राइपॉड या किताबों के सहारे फोन को आँखों की सीध में रखें",
            ),
            youtubeSearchQuery = "budget youtube lighting and audio tips mobile hindi",
        ),
        Lesson(
            id = "l6",
            chapterId = "ch3",
            chapterNumber = 3,
            lessonNumber = 6,
            title = "आकर्षक थंबनेल कैसे बनाएं",
            shortSummary = "मोबाइल पर ही ऐसे हाई-CTR थंबनेल बनाएं जिन्हें देखते ही दर्शक क्लिक करें।",
            durationMinutes = 13,
            isFreePreview = true,
            thumbnailRes = R.drawable.img_chapter_setup_1798082464364,
            slides = listOf(
                LessonSlide(
                    title = "सिर्फ 3 से 4 बड़े शब्द लिखें",
                    body = "थंबनेल पर पूरा टाइटल मत लिखिए। केवल 3–4 बड़े, साफ शब्द लिखें जो उत्सुकता जगाएं।",
                    tip = "मोबाइल पर थंबनेल छोटा दिखता है, इसलिए अक्षर मोटे और साफ चुनें।",
                ),
                LessonSlide(
                    title = "रंगों का सही कॉन्ट्रास्ट चुनें",
                    body = "गहरे बैकग्राउंड पर सफेद या पीला टेक्स्ट और हल्के बैकग्राउंड पर काला या लाल टेक्स्ट सबसे ज्यादा चमकता है।",
                    tip = "पूरी इमेज में 2 से 3 मुख्य रंग ही रखें — भीड़ बिल्कुल न करें।",
                ),
                LessonSlide(
                    title = "चेहरे के भाव (Emotion) दिखाएं",
                    body = "अगर आपका फेस वीडियो है तो हैरानी, खुशी या फोकस वाला साफ़ क्लोज़-अप चेहरा जोड़ें।",
                    tip = "निचले दाएँ कोने में YouTube समय दिखाता है, वहाँ कोई महत्वपूर्ण शब्द न रखें।",
                ),
                LessonSlide(
                    title = "1280 × 720 (16:9) साइज में सेव करें",
                    body = "थंबनेल हमेशा HD 16:9 अनुपात और 2MB से कम साइज में सेव करें ताकि साफ और तेज लोड हो।",
                    tip = "बनाने के बाद फोन की स्क्रीन से थोड़ी दूर रखकर देखें — क्या 1 सेकंड में समझ आया?",
                ),
            ),
            keyTakeaways = listOf(
                "3–4 बड़े शब्द + साफ़ चेहरा + तेज़ कॉन्ट्रास्ट = ज़्यादा क्लिक।",
                "निचले दाएँ कोने को हमेशा खाली छोड़ें।",
                "थंबनेल को हमेशा 16:9 HD (1280×720) में बनाएं।",
            ),
            actionChecklist = listOf(
                "अपने विषय के 3 बड़े YouTube थंबनेल ध्यान से देखें",
                "मोबाइल पर 1280×720 साइज का पहला थंबनेल बनाएं",
                "फोन को 2 फीट दूर रखकर जांचें कि टेक्स्ट साफ़ पढ़ा जा रहा है",
            ),
            youtubeSearchQuery = "how to make clickable youtube thumbnail on mobile hindi",
        ),
        Lesson(
            id = "l7",
            chapterId = "ch3",
            chapterNumber = 3,
            lessonNumber = 7,
            title = "टाइटल और डिस्क्रिप्शन कैसे लिखें",
            shortSummary = "सर्च में आने वाले आसान हिंदी-अंग्रेज़ी टाइटल, डिस्क्रिप्शन और हैशटैग लिखना सीखें।",
            durationMinutes = 10,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_editing_1798082463621,
            slides = listOf(
                LessonSlide(
                    title = "टाइटल में मुख्य कीवर्ड सबसे पहले रखें",
                    body = "उदाहरण: 'YouTube चैनल कैसे बनाएं (2026) | मोबाइल से 5 मिनट में' — इससे सर्च और क्लिक दोनों मिलते हैं।",
                    tip = "टाइटल को 60–70 अक्षरों के अंदर रखें ताकि मोबाइल पर कटे नहीं।",
                ),
                LessonSlide(
                    title = "डिस्क्रिप्शन की पहली 2 लाइनें",
                    body = "शुरुआती 2 लाइनों में सरल शब्दों में बताएं कि दर्शक इस वीडियो में क्या सीखेंगे, और मुख्य कीवर्ड शामिल करें।",
                    tip = "डिस्क्रिप्शन में कीवर्ड्स की सूची न ठूँसें, साफ वाक्यों में लिखें।",
                ),
                LessonSlide(
                    title = "हैशटैग और टैग्स का संतुलित उपयोग",
                    body = "डिस्क्रिप्शन के नीचे 3 से 5 प्रासंगिक हैशटैग (जैसे #YouTubeTips #HindiTutorial) लगाएं।",
                    tip = "15 से ज़्यादा हैशटैग लगाने से YouTube उन्हें अनदेखा कर सकता है।",
                ),
            ),
            keyTakeaways = listOf(
                "टाइटल ऐसा हो जो इंसान को पसंद आए और सर्च में भी मिले।",
                "डिस्क्रिप्शन में हमेशा 3–5 साफ हैशटैग ही लगाएं।",
            ),
            actionChecklist = listOf(
                "अपने अगले वीडियो के लिए 3 टाइटल विकल्प लिखें",
                "नीचे दिए गए टेम्पलेट से डिस्क्रिप्शन तैयार करें",
            ),
            copyableTemplateTitle = "वीडियो डिस्क्रिप्शन SEO टेम्पलेट",
            copyableTemplate = "इस वीडियो में आप सीखेंगे [मुख्य विषय] बिल्कुल आसान हिंदी में स्टेप-बाय-स्टेप।\n\nइस वीडियो के मुख्य हिस्से:\n00:00 परिचय\n01:00 पहला कदम\n03:30 प्रो टिप्स\n\nअगर वीडियो मददगार लगे तो Like और Subscribe ज़रूर करें!\n\n#CreatorSikho #YouTubeTips #HindiTutorial",
            youtubeSearchQuery = "how to write youtube title description seo hindi",
        ),
        Lesson(
            id = "l8",
            chapterId = "ch3",
            chapterNumber = 3,
            lessonNumber = 8,
            title = "वीडियो अपलोड करने का सही तरीका",
            shortSummary = "Unlisted से Public तक, ऑडियंस सेटिंग, प्लेलिस्ट, कार्ड्स और सही पब्लिश चेकलिस्ट।",
            durationMinutes = 9,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_setup_1798082464364,
            slides = listOf(
                LessonSlide(
                    title = "हमेशा पहले Unlisted अपलोड करें",
                    body = "सीधे Public न करें। पहले Unlisted में अपलोड करें ताकि HD प्रोसेसिंग और कॉपीराइट चेक पूरा हो जाए।",
                    tip = "इससे गलती होने पर आप पब्लिश करने से पहले सब कुछ ठीक कर सकते हैं।",
                ),
                LessonSlide(
                    title = "Audience सेटिंग सही चुनें",
                    body = "अगर वीडियो बच्चों के लिए नहीं है, तो हमेशा 'No, it's not made for kids' चुनें ताकि कमेंट्स चालू रहें।",
                    tip = "गलत चुनाव करने से नोटिफिकेशन और कमाई पर असर पड़ सकता है।",
                ),
                LessonSlide(
                    title = "प्लेलिस्ट और End Screen जोड़ें",
                    body = "हर वीडियो को एक सही प्लेलिस्ट में डालें और आखिरी 20 सेकंड में अपना अगला उपयोगी वीडियो जोड़ें।",
                    tip = "इससे एक दर्शक आपके 2 या 3 वीडियो लगातार देखता है।",
                ),
            ),
            keyTakeaways = listOf(
                "Unlisted अपलोड करके पहले चेक करें, फिर Schedule या Public करें।",
                "प्लेलिस्ट और End Screen से व्यूज़ लगातार बढ़ते रहते हैं।",
            ),
            actionChecklist = listOf(
                "वीडियो हमेशा Unlisted करके कॉपीराइट चेक करें",
                "Audience में सही विकल्प और Language में Hindi चुनें",
                "संबंधित प्लेलिस्ट और End Screen जोड़कर Public करें",
            ),
            youtubeSearchQuery = "right way to upload youtube video from mobile hindi",
        ),
        Lesson(
            id = "l9",
            chapterId = "ch4",
            chapterNumber = 4,
            lessonNumber = 9,
            title = "व्यूज़ और सब्सक्राइबर्स कैसे बढ़ाएं",
            shortSummary = "YouTube एल्गोरिथ्म की सीधी भाषा: CTR, Watch Time और नियमित अपलोड की शक्ति।",
            durationMinutes = 14,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_growth_1798082465941,
            slides = listOf(
                LessonSlide(
                    title = "दो सबसे बड़ी संख्याएं समझें",
                    body = "YouTube मुख्य रूप से दो चीज़ें देखता है — कितने लोगों ने क्लिक किया (CTR) और कितनी देर देखा (Retention)।",
                    tip = "5% से ऊपर CTR और 40%+ रिटेंशन शुरुआती चैनल के लिए बहुत अच्छा संकेत है।",
                ),
                LessonSlide(
                    title = "पहले 30 वीडियो सीखने के लिए होते हैं",
                    body = "हर हफ्ते कम से कम 1–2 अच्छे वीडियो बनाएं। हर वीडियो के साथ अपनी बोलने की शैली और थंबनेल 1% बेहतर करें।",
                    tip = "छोटे-बड़े हर कमेंट का प्यार से जवाब दें ताकि दर्शक आपका परिवार बनें।",
                ),
                LessonSlide(
                    title = "Searchable + Trending संतुलन",
                    body = "शुरुआत में ऐसे वीडियो बनाएं जो लोग हर दिन सर्च करते हैं (How-to / Tutorial) ताकि लगातार नए व्यूज़ आएं।",
                    tip = "YouTube Studio → Analytics → Research टैब से लोगों के असली सवाल खोजें।",
                ),
            ),
            keyTakeaways = listOf(
                "क्लिक थ्रू रेट (CTR) थंबनेल से और रिटेंशन स्क्रिप्ट से बढ़ता है।",
                "नियमित अपलोड से YouTube आपके चैनल पर भरोसा बढ़ाता है।",
            ),
            actionChecklist = listOf(
                "अगले 4 हफ्तों का एक आसान अपलोड शेड्यूल तय करें",
                "अपने पिछले वीडियो के शुरुआती 30 सेकंड का Retention चेक करें",
            ),
            youtubeSearchQuery = "how to increase youtube views and subscribers hindi tips",
        ),
        Lesson(
            id = "l10",
            chapterId = "ch4",
            chapterNumber = 4,
            lessonNumber = 10,
            title = "YouTube Shorts और तेज़ ग्रोथ",
            shortSummary = "कम समय में ज़्यादा लोगों तक पहुँचने के लिए Shorts का स्मार्ट उपयोग करना सीखें।",
            durationMinutes = 8,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_growth_1798082465941,
            slides = listOf(
                LessonSlide(
                    title = "पहले 2 सेकंड में ध्यान खींचें",
                    body = "Shorts में लोग बहुत तेज़ी से स्क्रॉल करते हैं। सीधे मुख्य बात या दिलचस्प सवाल से शुरुआत करें।",
                    tip = "Shorts में लंबे नमस्ते या इंट्रो की बिल्कुल ज़रूरत नहीं है।",
                ),
                LessonSlide(
                    title = "Shorts को लंबे वीडियो से जोड़ें",
                    body = "Related Video फीचर का इस्तेमाल करके Shorts देखने वालों को अपने मुख्य लंबे वीडियो पर भेजें।",
                    tip = "इससे सब्सक्राइबर्स के साथ-साथ अच्छा वॉच टाइम भी मिलता है।",
                ),
            ),
            keyTakeaways = listOf(
                "तेज़ शुरुआत और साफ हिंदी कैप्शन Shorts को वायरल बनाने में मदद करते हैं।",
                "Related Video लिंक से Shorts के व्यूज़ लंबे वीडियो में बदलते हैं।",
            ),
            actionChecklist = listOf(
                "अपने एक लंबे वीडियो की सबसे बढ़िया 45 सेकंड की क्लिप चुनें",
                "उसमें Related Video लिंक जोड़कर Short पब्लिश करें",
            ),
            youtubeSearchQuery = "how to grow youtube shorts channel hindi",
        ),
        Lesson(
            id = "l11",
            chapterId = "ch5",
            chapterNumber = 5,
            lessonNumber = 11,
            title = "YouTube मोनेटाइजेशन कैसे काम करता है",
            shortSummary = "YouTube Partner Program के ताज़ा नियम, 500/1000 सब्सक्राइबर माइलस्टोन और AdSense समझें।",
            durationMinutes = 12,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_growth_1798082465941,
            slides = listOf(
                LessonSlide(
                    title = "दो चरणों में मोनेटाइजेशन नियम",
                    body = "फैन फंडिंग (Membership, Super Thanks) के लिए 500 सब्सक्राइबर्स + 3,000 घंटे वॉच टाइम (या 30 लाख Shorts व्यूज़) चाहिए।",
                    tip = "विज्ञापन कमाई (Watch Page Ads) के लिए 1,000 सब्सक्राइबर्स + 4,000 घंटे वॉच टाइम (या 1 करोड़ Shorts व्यूज़) ज़रूरी हैं।",
                ),
                LessonSlide(
                    title = "अपना असली कंटेंट ही बनाएं",
                    body = "दूसरों के वीडियो कॉपी करने या बार-बार री-अपलोड करने से चैनल मोनेटाइज नहीं होता। हमेशा अपनी आवाज़ व एडिटिंग जोड़ें।",
                    tip = "कम्युनिटी गाइडलाइन और कॉपीराइट स्ट्राइक से चैनल को हमेशा साफ़ रखें।",
                ),
                LessonSlide(
                    title = "Google AdSense से भुगतान प्रक्रिया",
                    body = "मोनेटाइजेशन मंजूर होने के बाद पहचान सत्यापन, PIN वेरिफिकेशन और बैंक खाता जोड़कर $100 पूरे होने पर सीधा भुगतान आता है।",
                    tip = "AdSense में हमेशा अपना असली कानूनी नाम और पता ही भरें।",
                ),
            ),
            keyTakeaways = listOf(
                "Ad कमाई के लिए 1,000 सब्सक्राइबर्स + 4,000 वॉच घंटे या 10M Shorts व्यूज़ चाहिए।",
                "असली और कॉपीराइट-फ्री कंटेंट ही लंबे समय तक सुरक्षित कमाई देता है।",
            ),
            actionChecklist = listOf(
                "YouTube Studio → Earn टैब में अपना ताज़ा माइलस्टोन प्रोग्रेस देखें",
                "चैनल पर कोई कॉपीराइट या गाइडलाइन समस्या न हो, यह जांचें",
            ),
            youtubeSearchQuery = "youtube monetization rules explained hindi",
        ),
        Lesson(
            id = "l12",
            chapterId = "ch5",
            chapterNumber = 5,
            lessonNumber = 12,
            title = "YouTube से पैसे कैसे कमाएं",
            shortSummary = "सिर्फ विज्ञापनों के अलावा Sponsorship, Affiliate, डिजिटल प्रोडक्ट और कोर्स से कमाई के रास्ते।",
            durationMinutes = 11,
            isFreePreview = false,
            thumbnailRes = R.drawable.img_chapter_growth_1798082465941,
            slides = listOf(
                LessonSlide(
                    title = "1. YouTube विज्ञापन (AdSense)",
                    body = "वीडियो चलने के दौरान दिखने वाले विज्ञापनों से YouTube हर महीने कमाई का हिस्सा क्रिएटर को देता है।",
                    tip = "पढ़ाई, फाइनेंस और टेक जैसे विषयों में प्रति 1,000 व्यूज़ (RPM) अक्सर ज्यादा होता है।",
                ),
                LessonSlide(
                    title = "2. Affiliate Marketing (लिंक से कमाई)",
                    body = "जो माइक, ट्राइपॉड या किताब आप इस्तेमाल करते हैं, उनका Affiliate लिंक डिस्क्रिप्शन में दें — बिक्री पर कमीशन मिलता है।",
                    tip = "हमेशा वही उत्पाद सुझाएं जो सच में उपयोगी हों ताकि दर्शकों का भरोसा बना रहे।",
                ),
                LessonSlide(
                    title = "3. Brand Sponsorship और अपने प्रोडक्ट",
                    body = "एक समर्पित ऑडियंस बनने के बाद कंपनियाँ आपको अपने प्रोडक्ट के प्रचार के लिए सीधे भुगतान करती हैं।",
                    tip = "ईमेल संपर्क डिस्क्रिप्शन में रखें ताकि अच्छे ब्रांड आपसे आसानी से जुड़ सकें।",
                ),
            ),
            keyTakeaways = listOf(
                "सफल क्रिएटर्स AdSense के साथ-साथ Affiliate और Sponsorship से कमाई बढ़ाते हैं।",
                "दर्शकों का भरोसा आपकी सबसे बड़ी पूँजी है।",
            ),
            actionChecklist = listOf(
                "अपने चैनल के लिए 2 असली कमाई के तरीके (जैसे Ads + Affiliate) चुनें",
                "बिज़नेस पूछताछ के लिए About सेक्शन में एक अलग ईमेल लिखें",
            ),
            youtubeSearchQuery = "how to earn money from youtube india hindi",
        ),
    )

    val benefits: List<CourseBenefit> = listOf(
        CourseBenefit(
            title = "सिर्फ मोबाइल से सीखें",
            description = "कोई लैपटॉप या महंगा कैमरा नहीं — सब कुछ आपके स्मार्टफोन से।",
            iconName = "phone",
        ),
        CourseBenefit(
            title = "आसान हिंदी भाषा",
            description = "बिल्कुल शुरुआत से सरल हिंदी में स्टेप-बाय-स्टेप ट्रेनिंग।",
            iconName = "language",
        ),
        CourseBenefit(
            title = "हिंदी ऑडियो + नोट्स",
            description = "हर लेसन में सुनने की सुविधा, स्लाइड्स और प्रैक्टिकल चेकलिस्ट।",
            iconName = "headphones",
        ),
        CourseBenefit(
            title = "थंबनेल से कमाई तक",
            description = "चैनल सेटअप, एडिटिंग, SEO, ग्रोथ और मोनेटाइजेशन — सब एक जगह।",
            iconName = "trending",
        ),
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            id = "f1",
            question = "GM Course (Creator Sikho) का सब्सक्रिप्शन शुल्क कितना है?",
            answer = "पहले महीने का सब्सक्रिप्शन सिर्फ ₹99 है (30 दिन पूर्ण एक्सेस)। इसके बाद अगर आप जारी रखते हैं तो नवीनीकरण शुल्क ₹199 प्रति माह रहेगा। कोई छिपा शुल्क नहीं है।",
        ),
        FaqItem(
            id = "f2",
            question = "पेमेंट और फुल कोर्स एक्सेस कैसे मिलेगा?",
            answer = "अभी ऐप के अंदर डायरेक्ट पेमेंट गेटवे सेटअप में है, इसलिए कोई नकली पेमेंट स्क्रीन नहीं दिखाई जाती। आप 'अभी जुड़ें — ₹99' पर जाकर अपनी एनरोलमेंट रिक्वेस्ट भेज सकते हैं या सीधे WhatsApp सपोर्ट बटन से सत्यापित भुगतान लिंक और एक्सेस की जानकारी पा सकते हैं।",
        ),
        FaqItem(
            id = "f3",
            question = "क्या मैं बिना भुगतान किए कुछ लेसन देख सकता हूँ?",
            answer = "हाँ! शुरुआत के 3 महत्वपूर्ण लेसन (चैनल बनाना, चैनल सेटअप और थंबनेल बनाना) बिल्कुल मुफ़्त हैं ताकि आप पहले क्वालिटी परख सकें।",
        ),
        FaqItem(
            id = "f4",
            question = "क्या यह कोर्स बिल्कुल नए लोगों (Beginners) के लिए सही है?",
            answer = "जी हाँ! यह कोर्स ज़ीरो से एडवांस तक आसान हिंदी में बनाया गया है। अगर आपने पहले कभी YouTube चैनल नहीं बनाया है तो भी आप आसानी से सीख सकते हैं।",
        ),
        FaqItem(
            id = "f5",
            question = "क्या मेरे पास कंप्यूटर या महंगा कैमरा होना ज़रूरी है?",
            answer = "बिल्कुल नहीं। आप सिर्फ अपने Android मोबाइल फोन से वीडियो शूट, एडिट, थंबनेल डिजाइन और अपलोड करना सीखेंगे।",
        ),
        FaqItem(
            id = "f6",
            question = "क्या मैं सब्सक्रिप्शन कभी भी रद्द कर सकता हूँ?",
            answer = "हाँ, कोई लंबा लॉक-इन कॉन्ट्रैक्ट नहीं है। आप अपने 30 दिन की अवधि से पहले WhatsApp सपोर्ट पर संदेश भेजकर कभी भी नवीनीकरण रोक सकते हैं।",
        ),
        FaqItem(
            id = "f7",
            question = "कोई सवाल आने पर सहायता कैसे मिलेगी?",
            answer = "आप सीधे 'सहायता' टैब से WhatsApp पर बात कर सकते हैं या हमें support@gmcourse.in पर ईमेल भेज सकते हैं। सहायता समय: सोमवार से शनिवार, सुबह 9:00 से रात 8:00 बजे तक।",
        ),
    )

    fun getLessonById(id: String): Lesson? = lessons.firstOrNull { it.id == id }

    fun getChapterById(id: String): Chapter? = chapters.firstOrNull { it.id == id }

    fun getLessonsForChapter(chapterId: String): List<Lesson> =
        lessons.filter { it.chapterId == chapterId }
}
