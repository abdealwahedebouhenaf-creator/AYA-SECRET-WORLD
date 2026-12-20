
package com.abdelouahed.ayassecretworld

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage

private val Pink = Color(0xFFFF72B6)
private val Dark = Color(0xFF100914)
private val Purple = Color(0xFF49243F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AyaSecretWorld()
        }
    }
}

@Composable
fun AyaSecretWorld() {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("aya_secret_world", 0)
    }

    var page by rememberSaveable { mutableStateOf("splash") }
    var answer by rememberSaveable { mutableStateOf("") }
    var puzzleSolved by rememberSaveable {
        mutableStateOf(prefs.getBoolean("puzzle_solved", false))
    }

    val photos = remember {
        mutableStateListOf<String>().apply {
            addAll(prefs.getStringSet("photos", emptySet()) ?: emptySet())
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) {
                // The selected image may still be available for this session.
            }

            if (!photos.contains(uri.toString())) {
                photos.add(uri.toString())
                prefs.edit()
                    .putStringSet("photos", photos.toSet())
                    .apply()
            }
        }
    }

    BackHandler(enabled = page != "splash" && page != "home") {
        page = "home"
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Dark
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Dark, Color(0xFF32152F))
                        )
                    )
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(18.dp))

                Text("✦  ♡  ✦", color = Pink, fontSize = 34.sp)

                Text(
                    "AYA'S SECRET WORLD",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(20.dp))

                when (page) {
                    "splash" -> {
                        Text(
                            "A little world made just for you",
                            color = Pink,
                            fontSize = 17.sp
                        )

                        Spacer(Modifier.height(30.dp))

                        WorldCard {
                            Text(
                                "Welcome, Aya ♡",
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "This is your own little secret world.",
                                color = Pink,
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(Modifier.height(30.dp))

                        PinkButton("اكتشفي عالمكِ ♡") {
                            page = "home"
                        }
                    }

                    "home" -> {
                        Text(
                            "مرحباً بكِ يا آية",
                            color = Pink,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "كل زاوية هنا تحمل ذكرى جميلة",
                            color = Color.LightGray,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(20.dp))

                        HomeItem("♡", "عالم آية", "profile") { page = "profile" }
                        HomeItem("▧", "ألبوم الذكريات", "album") { page = "album" }
                        HomeItem("🌹", "حديقة الورود", "garden") { page = "garden" }
                        HomeItem("♥", "قصتنا", "story") { page = "story" }
                        HomeItem("📖", "الرواية", "novel") { page = "novel" }
                        HomeItem("🎁", "المفاجآت", "surprises") { page = "surprises" }
                        HomeItem("🔐", "اللغز السري", "secret") { page = "secret" }
                    }

                    "profile" -> {
                        SectionTitle("عالم آية ♡")
                        WorldCard {
                            Text("AYA", color = Pink, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                            Text("فتاة ذكية، تحب القراءة والروايات وكوريا والقطط.",
                                color = Color.White, textAlign = TextAlign.Center)
                            Text("حلمها أن تصبح محققة جنائية.",
                                color = Pink, textAlign = TextAlign.Center)
                        }
                        BackButton { page = "home" }
                    }

                    "album" -> {
                        SectionTitle("ألبوم الذكريات")
                        Text(
                            "صوركِ وذكرياتكِ الجميلة في مكان واحد",
                            color = Color.LightGray
                        )
                        Spacer(Modifier.height(18.dp))

                        PinkButton("＋ إضافة صورة من الهاتف") {
                            photoPicker.launch(arrayOf("image/*"))
                        }

                        Spacer(Modifier.height(15.dp))

                        if (photos.isEmpty()) {
                            WorldCard {
                                Text(
                                    "لم تضيفي صوراً بعد ♡",
                                    color = Pink,
                                    fontSize = 18.sp
                                )
                            }
                        }

                        photos.forEach { photo ->
                            WorldCard {
                                AsyncImage(
                                    model = Uri.parse(photo),
                                    contentDescription = "ذكرى من ألبوم آية",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(190.dp),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(Modifier.height(10.dp))
                                Text("ذكرى جميلة ♡", color = Pink)
                                TextButton(
                                    onClick = {
                                        photos.remove(photo)
                                        prefs.edit()
                                            .putStringSet("photos", photos.toSet())
                                            .apply()
                                    }
                                ) {
                                    Text("حذف الصورة", color = Color.LightGray)
                                }
                            }
                        }
                        BackButton { page = "home" }
                    }

                    "garden" -> {
                        SectionTitle("حديقة الورود")
                        Text(
                            "اختاري وردة واكتشفي رسالتها",
                            color = Color.LightGray
                        )

                        val roses = listOf(
                            "🌹" to "وردة الذكريات: لكل لحظة جميلة مكان هنا.",
                            "🌷" to "وردة الأمل: القادم يحمل أياماً أجمل.",
                            "🌸" to "وردة السعادة: ابتسامتكِ ذكرى جميلة.",
                            "💗" to "وردة الوفاء: الذكريات الصادقة لا تُنسى.",
                            "🌺" to "وردة الأحلام: لا تتوقفي عن تحقيق أحلامكِ."
                        )

                        roses.forEachIndexed { index, rose ->
                            var opened by rememberSaveable {
                                mutableStateOf(false)
                            }
                            WorldCard {
                                Text(
                                    rose.first,
                                    fontSize = 38.sp,
                                    modifier = Modifier.clickable {
                                        opened = !opened
                                    }
                                )
                                Text(
                                    "الوردة ${index + 1}",
                                    color = Pink,
                                    fontWeight = FontWeight.Bold
                                )
                                if (opened) {
                                    Text(
                                        rose.second,
                                        color = Color.White,
                                        textAlign = TextAlign.Center
                                    )
                                } else {
                                    Text("اضغطي لاكتشاف الرسالة", color = Color.LightGray)
                                }
                            }
                        }
                        BackButton { page = "home" }
                    }

                    "story" -> {
                        SectionTitle("قصتنا ♡")
                        StoryMemory("21 مايو 2026", "بداية التعارف", "اليوم الذي بدأ فيه تعارفنا عبر إنستغرام.")
                        StoryMemory("21 يونيو 2026", "شهر من الذكريات", "شهر مليء بالتعارف واللحظات الجميلة.")
                        StoryMemory("20 يوليو 2026", "شهران معاً", "ذكرى جميلة في طريق قصتنا.")
                        StoryMemory("20 سبتمبر 2026", "أربعة أشهر", "أيام وذكريات أصبحت جزءاً من الحكاية.")
                        StoryMemory("21 نوفمبر 2026", "ستة أشهر", "محطة جميلة في قصتنا.")
                        BackButton { page = "home" }
                    }

                    "novel" -> {
                        SectionTitle("روايتنا")
                        WorldCard {
                            Text(
                                "عالم آية: ما وراء الذكريات",
                                color = Pink,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                "في عالم مليء بالأسرار، كانت آية تملك ذاكرة لا تنسى التفاصيل. وكلما ظنت أن الحكاية انتهت، ظهر سر جديد ينتظر من يكتشفه.",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                        Chapter("الفصل الأول", "البداية التي لم تكن عادية", "كل حكاية تبدأ بلحظة صغيرة، لكن بعض اللحظات تغير معنى الأيام كلها.")
                        Chapter("الفصل الثاني", "سر الذكريات", "كانت التفاصيل الصغيرة تقود آية إلى أسئلة أكبر مما تخيلت.")
                        Chapter("الفصل الثالث", "الرسالة الغامضة", "وصلت رسالة لم يكن عليها اسم مرسل، لكنها كانت تعرف شيئاً من الماضي.")
                        Chapter("الفصل الرابع", "ما وراء الباب", "لم يكن الخوف في المجهول، بل في الحقيقة التي تنتظر خلفه.")
                        BackButton { page = "home" }
                    }

                    "surprises" -> {
                        SectionTitle("المفاجآت السرية 🎁")
                        Text(
                            "افتحي الصناديق واحداً تلو الآخر",
                            color = Color.LightGray
                        )
                        val gifts = listOf(
                            "أنتِ تستحقين كل الأشياء الجميلة.",
                            "لا تنسي أن أحلامكِ تستحق المحاولة.",
                            "هناك ذكريات صغيرة تصبح كبيرة في قلوبنا.",
                            "ابتسامتكِ تضيف جمالاً إلى يومكِ.",
                            "كل صفحة جديدة تحمل فرصة جديدة.",
                            "كوني دائماً فخورة بنفسكِ.",
                            "هذا العالم الصغير يحمل لكِ الكثير من الذكريات."
                        )
                        gifts.forEachIndexed { index, gift ->
                            var opened by rememberSaveable {
                                mutableStateOf(false)
                            }
                            WorldCard {
                                PinkButton(
                                    if (opened) "إغلاق المفاجأة" else "🎁 المفاجأة ${index + 1}"
                                ) {
                                    opened = !opened
                                }
                                if (opened) {
                                    Text(
                                        gift,
                                        color = Color.White,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                        BackButton { page = "home" }
                    }

                    "secret" -> {
                        SectionTitle("اللغز السري 🔐")
                        WorldCard {
                            Text(
                                "سؤال لا يعرف جوابه إلا من يتذكر البداية...",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "في أي يوم بدأ تعارفنا عبر إنستغرام؟",
                                color = Pink,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(15.dp))

                            if (puzzleSolved) {
                                Text(
                                    "أحسنتِ! لقد اكتشفتِ السر ♡",
                                    color = Pink,
                                    fontSize = 20.sp,
                                    textAlign = TextAlign.Center
                                )
                            } else {
                                OutlinedTextField(
                                    value = answer,
                                    onValueChange = { answer = it },
                                    label = { Text("اكتبي التاريخ", color = Pink) },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = Pink,
                                        unfocusedBorderColor = Pink
                                    )
                                )
                                Spacer(Modifier.height(12.dp))
                                PinkButton("تحقق من الإجابة") {
                                    val normalized = answer.trim().lowercase()
                                    if (
                                        normalized.contains("21") &&
                                        normalized.contains("2026") &&
                                        (
                                            normalized.contains("may") ||
                                            normalized.contains("ماي") ||
                                            normalized.contains("مايو")
                                        )
                                    ) {
                                        puzzleSolved = true
                                        prefs.edit()
                                            .putBoolean("puzzle_solved", true)
                                            .apply()
                                    }
                                }
                            }
                        }
                        BackButton { page = "home" }
                    }
                }

                Spacer(Modifier.height(25.dp))
                Text(
                    "Made with love ♡",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(15.dp))
            }
        }
    }
}

@Composable
fun WorldCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Purple
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}

@Composable
fun PinkButton(
    title: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Pink,
            contentColor = Dark
        )
    ) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        title,
        color = Pink,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(18.dp))
}

@Composable
fun HomeItem(
    symbol: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Purple
        )
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(symbol, fontSize = 28.sp)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("اكتشفي هذا القسم", color = Pink, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun BackButton(onClick: () -> Unit) {
    Spacer(Modifier.height(15.dp))
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(25.dp)
    ) {
        Text("العودة إلى القائمة الرئيسية", color = Pink)
    }
}

@Composable
fun StoryMemory(date: String, title: String, description: String) {
    WorldCard {
        Text(date, color = Pink, fontSize = 14.sp)
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Color.LightGray, textAlign = TextAlign.Center)
    }
}

@Composable
fun Chapter(title: String, name: String, content: String) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    WorldCard {
        Text(title, color = Pink, fontSize = 14.sp)
        Text(name, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        TextButton(onClick = { expanded = !expanded }) {
            Text(
                if (expanded) "إخفاء الفصل" else "قراءة الفصل",
                color = Pink
            )
        }
        if (expanded) {
            Text(content, color = Color.White, textAlign = TextAlign.Center)
        }
    }
}
