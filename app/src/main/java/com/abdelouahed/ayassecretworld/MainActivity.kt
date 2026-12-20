
package com.abdelouahed.ayassecretworld

import android.content.ClipData
import android.content.Context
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
private val LightPink = Color(0xFFFFC5E1)
private val Dark = Color(0xFF100914)
private val Purple = Color(0xFF49243F)
private val CardDark = Color(0xFF211329)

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
            }

            if (!photos.contains(uri.toString())) {
                photos.add(uri.toString())

                prefs.edit()
                    .putStringSet("photos", photos.toSet())
                    .apply()
            }
        }
    }

    BackHandler(enabled = page != "home" && page != "splash") {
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
                            listOf(
                                Dark,
                                Color(0xFF25102C),
                                Color(0xFF32152F)
                            )
                        )
                    )
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(Modifier.height(12.dp))

                Text(
                    "✦  ♡  ✦",
                    color = Pink,
                    fontSize = 34.sp
                )

                Text(
                    "AYA'S SECRET WORLD",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    "A world made only for Aya",
                    color = LightPink,
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(24.dp))

                when (page) {

                    "splash" -> {

                        Text(
                            "WELCOME TO YOUR WORLD",
                            color = Pink,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(25.dp))

                        WorldCard {
                            Text(
                                "Welcome, Aya ♡",
                                color = Color.White,
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(15.dp))

                            Text(
                                "هذا العالم الصغير صُمّم ليحمل ذكرياتكِ ورسائلكِ وأسراركِ الجميلة.",
                                color = LightPink,
                                textAlign = TextAlign.Center,
                                fontSize = 16.sp
                            )

                            Spacer(Modifier.height(15.dp))

                            Text(
                                "كل ذكرى هنا لها حكاية.",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(Modifier.height(25.dp))

                        PinkButton("اكتشفي عالمكِ ♡") {
                            page = "home"
                        }
                    }

                    "home" -> {

                        Text(
                            "مرحباً بكِ يا آية",
                            color = Pink,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "اختاري القسم الذي تريدين اكتشافه",
                            color = LightPink,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(18.dp))

                        HomeItem("♡", "عالم آية", "ملفكِ الخاص") {
                            page = "profile"
                        }

                        HomeItem("▧", "ألبوم الذكريات", "صور ولحظات جميلة") {
                            page = "album"
                        }

                        HomeItem("🌹", "حديقة الورود", "رسائل مخبأة بين الورود") {
                            page = "garden"
                        }

                        HomeItem("♥", "قصتنا", "رحلة الذكريات") {
                            page = "story"
                        }

                        HomeItem("📖", "الرواية", "حكاية من عالم الأسرار") {
                            page = "novel"
                        }

                        HomeItem("🎁", "المفاجآت", "افتحي رسائلكِ") {
                            page = "surprises"
                        }

                        HomeItem("🔐", "اللغز السري", "هل تتذكرين البداية؟") {
                            page = "secret"
                        }
                    }

                    "profile" -> {

                        SectionTitle("عالم آية ♡")

                        WorldCard {
                            Text(
                                "AYA",
                                color = Pink,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                "شخصية ذكية وذاكرة قوية.",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )

                            ProfileLine("♡", "تحب الروايات والقراءة")
                            ProfileLine("✦", "تحب كوريا")
                            ProfileLine("🐱", "تحب القطط")
                            ProfileLine("🍔", "تحب البرغر")
                            ProfileLine("🌹", "تحب الأشياء الجميلة")

                            Spacer(Modifier.height(10.dp))

                            Text(
                                "حلمها أن تصبح محققة جنائية.",
                                color = Pink,
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        BackButton { page = "home" }
                    }

                    "album" -> {

                        SectionTitle("ألبوم الذكريات")

                        Text(
                            "مكان خاص للصور واللحظات الجميلة",
                            color = LightPink,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(16.dp))

                        PinkButton("＋ إضافة صورة من الهاتف") {
                            photoPicker.launch(arrayOf("image/*"))
                        }

                        Spacer(Modifier.height(15.dp))

                        Text(
                            "عدد الصور: ${photos.size}",
                            color = Pink,
                            fontWeight = FontWeight.Bold
                        )

                        if (photos.isEmpty()) {
                            WorldCard {
                                Text(
                                    "لم تضيفي صوراً بعد ♡",
                                    color = Pink,
                                    fontSize = 18.sp
                                )

                                Text(
                                    "ابدئي بإضافة أول ذكرى إلى ألبومكِ.",
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        photos.toList().forEachIndexed { index, photo ->

                            WorldCard {

                                AsyncImage(
                                    model = Uri.parse(photo),
                                    contentDescription = "ذكرى من ألبوم آية",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(210.dp),
                                    contentScale = ContentScale.Crop
                                )

                                Spacer(Modifier.height(12.dp))

                                Text(
                                    "الذكرى رقم ${index + 1} ♡",
                                    color = Pink,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {

                                    Button(
                                        onClick = {
                                            sharePhoto(context, photo)
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Pink
                                        )
                                    ) {
                                        Text(
                                            "مشاركة",
                                            color = Dark
                                        )
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            val uri = Uri.parse(photo)

                                            try {
                                                context.contentResolver
                                                    .releasePersistableUriPermission(
                                                        uri,
                                                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                                                    )
                                            } catch (_: Exception) {
                                            }

                                            photos.remove(photo)

                                            prefs.edit()
                                                .putStringSet("photos", photos.toSet())
                                                .apply()
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            "حذف",
                                            color = Pink
                                        )
                                    }
                                }
                            }
                        }

                        BackButton { page = "home" }
                    }

                    "garden" -> {

                        SectionTitle("حديقة الورود 🌹")

                        Text(
                            "اضغطي على الوردة لاكتشاف رسالتها",
                            color = LightPink
                        )

                        val roses = listOf(
                            "🌹" to "وردة الذكريات: لكل لحظة جميلة مكان في القلب.",
                            "🌷" to "وردة الأمل: القادم يحمل أياماً أجمل.",
                            "🌸" to "وردة السعادة: ابتسامتكِ تضيف جمالاً إلى العالم.",
                            "💗" to "وردة الوفاء: الذكريات الصادقة لا تُنسى.",
                            "🌺" to "وردة الأحلام: لا تتوقفي عن تحقيق أحلامكِ.",
                            "🌻" to "وردة النور: كوني دائماً مصدر نور لنفسكِ.",
                            "🪻" to "وردة الهدوء: تستحقين أياماً مليئة بالسلام."
                        )

                        roses.forEachIndexed { index, rose ->

                            var opened by rememberSaveable {
                                mutableStateOf(false)
                            }

                            WorldCard {

                                Text(
                                    rose.first,
                                    fontSize = 43.sp,
                                    modifier = Modifier.clickable {
                                        opened = !opened
                                    }
                                )

                                Text(
                                    "الوردة ${index + 1}",
                                    color = Pink,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(8.dp))

                                Text(
                                    if (opened) rose.second
                                    else "اضغطي لاكتشاف الرسالة",
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        BackButton { page = "home" }
                    }

                    "story" -> {

                        SectionTitle("قصتنا ♡")

                        Text(
                            "بعض التواريخ تصبح ذكريات لا تُنسى.",
                            color = LightPink,
                            textAlign = TextAlign.Center
                        )

                        StoryMemory(
                            "21 مايو 2026",
                            "بداية التعارف",
                            "اليوم الذي بدأ فيه تعارفنا عبر إنستغرام."
                        )

                        StoryMemory(
                            "21 يونيو 2026",
                            "شهر من الذكريات",
                            "شهر مليء بالتعارف واللحظات الجميلة."
                        )

                        StoryMemory(
                            "20 يوليو 2026",
                            "شهران معاً",
                            "محطة جميلة في طريق قصتنا."
                        )

                        StoryMemory(
                            "20 سبتمبر 2026",
                            "أربعة أشهر",
                            "أيام وذكريات أصبحت جزءاً من الحكاية."
                        )

                        StoryMemory(
                            "21 نوفمبر 2026",
                            "ستة أشهر",
                            "ستة أشهر من الذكريات والتجارب."
                        )

                        BackButton { page = "home" }
                    }

                    "novel" -> {

                        SectionTitle("روايتنا 📖")

                        WorldCard {
                            Text(
                                "عالم آية: ما وراء الذكريات",
                                color = Pink,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "في عالم مليء بالأسرار، كانت آية تملك ذاكرة لا تنسى التفاصيل. وكلما ظنت أن الحكاية انتهت، ظهر سر جديد ينتظر من يكتشفه.",
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                fontSize = 16.sp
                            )
                        }

                        Chapter(
                            "الفصل الأول",
                            "البداية التي لم تكن عادية",
                            "كل حكاية تبدأ بلحظة صغيرة، لكن بعض اللحظات تغير معنى الأيام كلها. كانت آية تظن أن يومها عادي، حتى ظهر شيء لم تستطع تفسيره."
                        )

                        Chapter(
                            "الفصل الثاني",
                            "سر الذكريات",
                            "كانت التفاصيل الصغيرة تقود آية إلى أسئلة أكبر مما تخيلت. ذاكرتها القوية جعلتها تلاحظ أشياء لم ينتبه إليها الآخرون."
                        )

                        Chapter(
                            "الفصل الثالث",
                            "الرسالة الغامضة",
                            "وصلت رسالة لم يكن عليها اسم مرسل. لم تكن طويلة، لكنها احتوت على تاريخ قديم جعل آية تتوقف وتفكر."
                        )

                        Chapter(
                            "الفصل الرابع",
                            "ما وراء الباب",
                            "لم يكن الخوف في المجهول، بل في الحقيقة التي تنتظر خلفه. اقتربت آية من الباب، وهي تعلم أن ما وراءه قد يغير كل شيء."
                        )

                        Chapter(
                            "الفصل الخامس",
                            "السر الذي لم ينتهِ",
                            "عندما ظنت آية أنها فهمت كل شيء، وجدت في آخر الصفحة جملة واحدة: بعض الحكايات لا تنتهي، بل تنتظر من يقرأها مرة أخرى."
                        )

                        BackButton { page = "home" }
                    }

                    "surprises" -> {

                        SectionTitle("المفاجآت السرية 🎁")

                        Text(
                            "كل صندوق يخفي رسالة مختلفة",
                            color = LightPink
                        )

                        val gifts = listOf(
                            "أنتِ تستحقين كل الأشياء الجميلة.",
                            "لا تنسي أن أحلامكِ تستحق المحاولة.",
                            "هناك ذكريات صغيرة تصبح كبيرة في قلوبنا.",
                            "ابتسامتكِ تضيف جمالاً إلى يومكِ.",
                            "كل صفحة جديدة تحمل فرصة جديدة.",
                            "كوني دائماً فخورة بنفسكِ.",
                            "هذا العالم الصغير يحمل لكِ الكثير من الذكريات.",
                            "لا تجعلي يوماً صعباً ينسيكِ كم أنتِ قادرة.",
                            "هناك دائماً بداية جديدة تنتظركِ."
                        )

                        gifts.forEachIndexed { index, gift ->

                            var opened by rememberSaveable {
                                mutableStateOf(false)
                            }

                            WorldCard {

                                PinkButton(
                                    if (opened) "إغلاق المفاجأة"
                                    else "🎁 المفاجأة ${index + 1}"
                                ) {
                                    opened = !opened
                                }

                                if (opened) {
                                    Spacer(Modifier.height(12.dp))

                                    Text(
                                        gift,
                                        color = Color.White,
                                        textAlign = TextAlign.Center,
                                        fontSize = 16.sp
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

                            Spacer(Modifier.height(15.dp))

                            Text(
                                "في أي يوم بدأ تعارفنا عبر إنستغرام؟",
                                color = Pink,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                fontSize = 18.sp
                            )

                            Spacer(Modifier.height(15.dp))

                            if (puzzleSolved) {

                                Text(
                                    "أحسنتِ! لقد اكتشفتِ السر ♡",
                                    color = Pink,
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )

                                Text(
                                    "كانت البداية يوم 21 مايو 2026.",
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )

                            } else {

                                OutlinedTextField(
                                    value = answer,
                                    onValueChange = { answer = it },
                                    label = {
                                        Text(
                                            "اكتبي التاريخ",
                                            color = Pink
                                        )
                                    },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = Pink,
                                        unfocusedBorderColor = Pink,
                                        focusedLabelColor = Pink,
                                        unfocusedLabelColor = LightPink
                                    )
                                )

                                Spacer(Modifier.height(12.dp))

                                var wrongAnswer by rememberSaveable {
                                    mutableStateOf(false)
                                }

                                PinkButton("تحقق من الإجابة") {

                                    if (isCorrectDate(answer)) {

                                        puzzleSolved = true
                                        wrongAnswer = false

                                        prefs.edit()
                                            .putBoolean("puzzle_solved", true)
                                            .apply()

                                    } else {
                                        wrongAnswer = true
                                    }
                                }

                                if (wrongAnswer) {
                                    Spacer(Modifier.height(10.dp))

                                    Text(
                                        "ليست الإجابة الصحيحة، حاولي مرة أخرى.",
                                        color = LightPink,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        BackButton { page = "home" }
                    }
                }

                Spacer(Modifier.height(25.dp))

                Text(
                    "✦ Made with love for Aya ✦",
                    color = LightPink,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(12.dp))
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
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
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
        Text(
            title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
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
            containerColor = CardDark
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                symbol,
                fontSize = 29.sp
            )

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    title,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    subtitle,
                    color = Pink,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun ProfileLine(symbol: String, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            symbol,
            color = Pink,
            fontSize = 19.sp
        )

        Spacer(Modifier.width(12.dp))

        Text(
            text,
            color = Color.White,
            fontSize = 15.sp
        )
    }
}

@Composable
fun BackButton(onClick: () -> Unit) {
    Spacer(Modifier.height(15.dp))

    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(25.dp)
    ) {
        Text(
            "العودة إلى القائمة الرئيسية",
            color = Pink
        )
    }
}

@Composable
fun StoryMemory(
    date: String,
    title: String,
    description: String
) {
    WorldCard {
        Text(
            date,
            color = Pink,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(6.dp))

        Text(
            title,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            description,
            color = LightPink,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun Chapter(
    title: String,
    name: String,
    content: String
) {
    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    WorldCard {

        Text(
            title,
            color = Pink,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(7.dp))

        Text(
            name,
            color = Color.White,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        TextButton(
            onClick = {
                expanded = !expanded
            }
        ) {
            Text(
                if (expanded) "إخفاء الفصل" else "قراءة الفصل",
                color = Pink
            )
        }

        if (expanded) {
            Text(
                content,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
        }
    }
}

private fun sharePhoto(context: Context, photo: String) {
    val uri = Uri.parse(photo)

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "image/*"
        putExtra(Intent.EXTRA_STREAM, uri)
        clipData = ClipData.newUri(
            context.contentResolver,
            "Aya memory",
            uri
        )
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    try {
        context.startActivity(
            Intent.createChooser(intent, "مشاركة الذكرى")
        )
    } catch (_: Exception) {
        android.widget.Toast.makeText(
            context,
            "تعذرت مشاركة الصورة",
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }
}

private fun isCorrectDate(value: String): Boolean {
    val normalized = value
        .trim()
        .lowercase()
        .replace("٠", "0")
        .replace("١", "1")
        .replace("٢", "2")
        .replace("٣", "3")
        .replace("٤", "4")
        .replace("٥", "5")
        .replace("٦", "6")
        .replace("٧", "7")
        .replace("٨", "8")
        .replace("٩", "9")
        .replace(" ", "")
        .replace("-", "")
        .replace("/", "")
        .replace(".", "")

    val accepted = setOf(
        "21مايو2026",
        "21ماي2026",
        "21may2026",
        "20260521",
        "21052026"
    )

    return normalized in accepted
}
