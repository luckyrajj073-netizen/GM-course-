package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.EnrollmentRequestEntity
import com.example.data.StudentProfileEntity
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.CreatorRed
import com.example.ui.theme.CreatorRedDeep
import com.example.ui.theme.DisplayLatinFontFamily
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioWhite
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.util.AppIntents

@Composable
fun PricingScreen(
    profile: StudentProfileEntity,
    enrollmentRequest: EnrollmentRequestEntity?,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onSubmitRequest: (fullName: String, phone: String, goal: String) -> Unit,
    onCancelRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (showBackButton) {
        BackHandler(onBack = onBack)
    }

    val context = LocalContext.current
    var nameInput by remember(profile.name) {
        mutableStateOf(if (profile.name == "नया क्रिएटर") "" else profile.name)
    }
    var phoneInput by remember { mutableStateOf("") }
    var goalInput by remember(profile.learningGoal) { mutableStateOf(profile.learningGoal) }
    var validationError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (showBackButton) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("pricing_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "कोर्स सदस्यता प्लान",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "पारदर्शी कीमत • कोई छिपा शुल्क नहीं",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            // Pricing Hero Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = StudioBlack,
                    shadowElevation = 6.dp,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(StudioBlack, StudioBlack, CreatorRedDeep.copy(alpha = 0.72f)),
                                ),
                            )
                            .padding(22.dp),
                    ) {
                        Column {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = AmberHighlight,
                            ) {
                                Text(
                                    text = "GM Course • पहला महीना ऑफर",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = StudioBlack,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                verticalAlignment = Alignment.Bottom,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "₹99",
                                    style = MaterialTheme.typography.displaySmall.copy(
                                        fontFamily = DisplayLatinFontFamily,
                                        fontSize = 46.sp,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = StudioWhite,
                                )
                                Text(
                                    text = "/ पहला महीना (30 दिन)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = StudioWhite.copy(alpha = 0.85f),
                                    modifier = Modifier.padding(bottom = 8.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "पहले महीने के बाद नवीनीकरण: ₹199 प्रति माह",
                                style = MaterialTheme.typography.bodyMedium,
                                color = StudioWhite.copy(alpha = 0.8f),
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            val inclusions = listOf(
                                "सभी 5 अध्याय और 12 स्टेप-बाय-स्टेप लेसन",
                                "चैनल बनाना, सेटअप, एडिटिंग, थंबनेल और SEO",
                                "व्यूज़ ग्रोथ, Shorts और मोनेटाइजेशन गाइड",
                                "हर लेसन के साथ हिंदी ऑडियो + कॉपी टेम्पलेट",
                                "WhatsApp सपोर्ट और प्रश्नोत्तर सहायता",
                            )
                            inclusions.forEach { item ->
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = SuccessEmerald,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = item,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = StudioWhite,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Clear Renewal & Duration Terms
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = CreatorRed,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "अवधि और नवीनीकरण की शर्तें",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Text(
                            text = "• पहला महीना: ₹99 (पूरे 30 दिनों का कोर्स एक्सेस)।\n• अगला नवीनीकरण: यदि आप जारी रखना चाहें तो ₹199 प्रति माह।\n• बिना सहमति कोई ऑटो-कटौती नहीं — रिन्यूअल से पहले WhatsApp पर पुष्टि ली जाती है।\n• कभी भी रद्द कर सकते हैं।",
                            style = MaterialTheme.typography.bodySmall.copy(lineHeight = 20.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            // Honest Payment Notice + Enrollment Request Flow
            item {
                if (enrollmentRequest != null) {
                    // Pending Verification Card (NO fake payment success!)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pending_verification_card"),
                        shape = RoundedCornerShape(20.dp),
                        color = AmberSoft,
                        border = BorderStroke(1.dp, AmberHighlight),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.HourglassTop,
                                    contentDescription = null,
                                    tint = Color(0xFF92400E),
                                    modifier = Modifier.size(24.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "एनरोलमेंट रिक्वेस्ट दर्ज — सत्यापन लंबित",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFF78350F),
                                )
                            }
                            Text(
                                text = "नाम: ${enrollmentRequest.fullName}\nमोबाइल: ${enrollmentRequest.phoneNumber}\nप्लान: ${enrollmentRequest.planName}\nस्थिति: पेमेंट सत्यापन की प्रतीक्षा (Pending Verification)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF78350F),
                            )
                            Text(
                                text = "ध्यान दें: यह पेमेंट सफलता की रसीद नहीं है। असली कोर्स एक्सेस के लिए नीचे WhatsApp पर भुगतान लिंक और सत्यापन पूरा करें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF92400E),
                            )
                            Button(
                                onClick = {
                                    AppIntents.openWhatsAppSupport(
                                        context,
                                        "नमस्ते GM Course टीम! मैंने ₹99 प्लान के लिए रिक्वेस्ट भेजी है। नाम: ${enrollmentRequest.fullName}, मोबाइल: ${enrollmentRequest.phoneNumber}, लक्ष्य: ${enrollmentRequest.learningGoal}। कृपया सत्यापित भुगतान लिंक और एक्सेस विवरण भेजें।",
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("pending_whatsapp_followup_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = WhatsAppGreen,
                                    contentColor = StudioWhite,
                                ),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Chat,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("WhatsApp पर भुगतान लिंक पाएं")
                            }
                            OutlinedButton(
                                onClick = onCancelRequest,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("cancel_request_button"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color(0xFF92400E)),
                            ) {
                                Text("रिक्वेस्ट बदलें या रद्द करें", color = Color(0xFF78350F))
                            }
                        }
                    }
                } else {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.VerifiedUser,
                                    contentDescription = null,
                                    tint = CreatorRed,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "अभी जुड़ें — ₹99 एनरोलमेंट रिक्वेस्ट",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                            ) {
                                Text(
                                    text = "ऑनलाइन पेमेंट गेटवे अभी सेटअप में है। हम कोई नकली पेमेंट सफलता नहीं दिखाते। नीचे विवरण भरकर असली रिक्वेस्ट भेजें या सीधे WhatsApp से जुड़ें।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(12.dp),
                                )
                            }
                            OutlinedTextField(
                                value = nameInput,
                                onValueChange = {
                                    nameInput = it
                                    validationError = null
                                },
                                label = { Text("आपका पूरा नाम") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("enroll_name_input"),
                            )
                            OutlinedTextField(
                                value = phoneInput,
                                onValueChange = {
                                    phoneInput = it.filter { ch -> ch.isDigit() }.take(10)
                                    validationError = null
                                },
                                label = { Text("मोबाइल / WhatsApp नंबर (10 अंक)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("enroll_phone_input"),
                            )
                            OutlinedTextField(
                                value = goalInput,
                                onValueChange = { goalInput = it },
                                label = { Text("आप YouTube पर क्या सीखना चाहते हैं?") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("enroll_goal_input"),
                            )
                            validationError?.let { err ->
                                Text(
                                    text = err,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CreatorRed,
                                )
                            }
                            Button(
                                onClick = {
                                    when {
                                        nameInput.trim().length < 2 ->
                                            validationError = "कृपया अपना सही नाम लिखें।"
                                        phoneInput.length != 10 ->
                                            validationError = "कृपया 10 अंकों का मोबाइल नंबर लिखें।"
                                        else -> onSubmitRequest(nameInput, phoneInput, goalInput)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("submit_enrollment_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CreatorRed,
                                    contentColor = StudioWhite,
                                ),
                            ) {
                                Text(
                                    text = stringResource(R.string.cta_join_now),
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    val msgName = nameInput.ifBlank { "छात्र" }
                                    AppIntents.openWhatsAppSupport(
                                        context,
                                        "नमस्ते GM Course टीम! मेरा नाम $msgName है। मुझे ₹99 पहले महीने का YouTube क्रिएटर कोर्स जॉइन करना है। कृपया भुगतान प्रक्रिया बताएं।",
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("pricing_whatsapp_button"),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, WhatsAppGreen),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Chat,
                                    contentDescription = null,
                                    tint = WhatsAppGreen,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "WhatsApp पर भुगतान लिंक मांगें",
                                    color = WhatsAppGreen,
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
