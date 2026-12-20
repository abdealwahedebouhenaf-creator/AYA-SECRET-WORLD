
package com.abdelouahed.ayassecretworld

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.abdelouahed.ayassecretworld.data.SecretWorldRepository
import com.abdelouahed.ayassecretworld.model.*
import com.abdelouahed.ayassecretworld.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(
                LocalLayoutDirection provides LayoutDirection.Rtl
            ) {
                AyaSecretWorldTheme {
                    AyaSecretWorldApp()
                }
            }
        }
    }
}

sealed class Screen(val route: String, val title: String) {
    data object Splash : Screen("splash", "البداية")
    data object Home : Screen("home", "الرئيسية")
    data object AyaWorld : Screen("aya_world", "عالم آية")
    data object Album : Screen("album", "الألبوم")
    data object RoseGarden : Screen("rose_garden", "حديقة الورد")
    data object OurStory : Screen("our_story", "حكايتنا")
    data object Novel : Screen("novel", "AYA'S STORY")
    data object Surprises : Screen("surprises", "الرسائل")
    data object Secret : Screen("secret", "السر المخفي")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AyaSecretWorldApp() {
    val navController = rememberNavController()
    val context = LocalContext.current

    var photos by remember {
        mutableStateOf(SecretWorldRepository.loadSavedPhotos(context))
    }

    var roses by remember {
        mutableStateOf(SecretWorldRepository.loadSavedRoses(context))
    }

    var chapters by remember {
        mutableStateOf(SecretWorldRepository.loadSavedChapters(context))
    }

    var unlockedSecrets by remember {
        mutableStateOf(SecretWorldRepository.loadUnlockedSecrets(context))
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
        ?: Screen.Splash.route

    val bottomItems = listOf(
        Screen.Home to Icons.Rounded.Home,
        Screen.AyaWorld to Icons.Rounded.Favorite,
        Screen.Album to Icons.Rounded.PhotoLibrary,
        Screen.RoseGarden to Icons.Rounded.LocalFlorist,
        Screen.Novel to Icons.Rounded.MenuBook
    )

    Scaffold(
        containerColor = ObsidianBlack,
        topBar = {
            if (currentRoute != Screen.Splash.route) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = ObsidianBlack,
                        titleContentColor = BlushMist
                    ),
                    title = {
                        Column {
                            Text(
                                text = "AYA'S SECRET WORLD",
                                color = SoftRose,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Ayoooochtyy",
                                color = BlushMist,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = {
                                navController.navigate(Screen.OurStory.route)
                            }
                        ) {
                            Icon(
                                Icons.Rounded.Timeline,
                                contentDescription = "حكايتنا",
                                tint = SoftRose
                            )
                        }

                        IconButton(
                            onClick = {
                                navController.navigate(Screen.Surprises.route)
                            }
                        ) {
                            Icon(
                                Icons.Rounded.Mail,
                                contentDescription = "الرسائل المفاجئة",
                                tint = SoftRose
                            )
                        }

                        IconButton(
                            onClick = {
                                navController.navigate(Screen.Secret.route)
                            }
                        ) {
                            Icon(
                                Icons.Rounded.Lock,
                                contentDescription = "السر المخفي",
                                tint = BrightPink
                            )
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (currentRoute != Screen.Splash.route) {
                NavigationBar(
                    containerColor = MidnightCard,
                    contentColor = SoftRose
                ) {
                    bottomItems.forEach { (screen, icon) ->
                        val selected = currentRoute == screen.route

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(Screen.Home.route) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(icon, contentDescription = screen.title)
                            },
                            label = {
                                Text(screen.title, fontSize = 11.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = BrightPink,
                                selectedTextColor = SoftRose,
                                unselectedIconColor = MutedText,
                                unselectedTextColor = MutedText,
                                indicatorColor = ElevatedCard
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onEnterWorld = {
                        Toast.makeText(
                            context,
                            "تم الضغط! جارٍ فتح عالم آية...",
                            Toast.LENGTH_LONG
                        ).show()

                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Splash.route) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeHubScreen(
                    navController = navController,
                    unlockedSecretsCount = unlockedSecrets.size
                )
            }

            composable(Screen.AyaWorld.route) {
                AyaWorldScreen()
            }

            composable(Screen.Album.route) {
                AlbumScreen(
                    photos = photos,
                    onPhotosChanged = { updated ->
                        photos = updated
                        SecretWorldRepository.savePhotos(context, updated)
                    }
                )
            }

            composable(Screen.RoseGarden.route) {
                RoseGardenScreen(
                    roses = roses,
                    onAddRose = { title, dateLabel, msg ->
                        val updated = roses + RoseMemory(
                            id = "r_${System.currentTimeMillis()}",
                            title = title.ifBlank { "وردة جديدة" },
                            dateLabel = dateLabel.ifBlank { "ذكرى خاصة" },
                            shortMessage = msg
                        )

                        roses = updated
                        SecretWorldRepository.saveRoses(context, updated)
                    }
                )
            }

            composable(Screen.OurStory.route) {
                OurStoryScreen()
            }

            composable(Screen.Novel.route) {
                NovelScreen(
                    chapters = chapters,
                    onAddChapter = { part, title, body ->
                        val updated = chapters + StoryChapter(
                            partLabel = part.ifBlank { "فصل جديد" },
                            title = title.ifBlank { "فصل في عالم آية" },
                            body = body
                        )

                        chapters = updated
                        SecretWorldRepository.saveChapters(context, updated)
                    }
                )
            }

            composable(Screen.Surprises.route) {
                SurprisesScreen(unlockedSecrets = unlockedSecrets)
            }

            composable(Screen.Secret.route) {
                SecretPuzzleScreen(
                    alreadyUnlocked = unlockedSecrets.contains("sec1"),
                    onSecretUnlocked = {
                        val updated = unlockedSecrets + setOf("sec1", "sec2")
                        unlockedSecrets = updated
                        SecretWorldRepository.saveUnlockedSecrets(
                            context,
                            updated
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun StarrySkyBackground(
    modifier: Modifier = Modifier,
    starAlphaMultiplier: Float = 1f
) {
    val infiniteTransition = rememberInfiniteTransition(label = "stars")

    val drift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(6000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "drift"
    )

    val stars = remember {
        listOf(
            Triple(0.12f, 0.16f, 2.5f),
            Triple(0.28f, 0.09f, 1.8f),
            Triple(0.45f, 0.22f, 2.2f),
            Triple(0.76f, 0.14f, 2.8f),
            Triple(0.88f, 0.28f, 2.0f),
            Triple(0.18f, 0.44f, 2.1f),
            Triple(0.68f, 0.48f, 1.9f),
            Triple(0.84f, 0.62f, 2.4f),
            Triple(0.24f, 0.74f, 2.6f),
            Triple(0.56f, 0.82f, 1.8f)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(color = ObsidianBlack)

        stars.forEachIndexed { index, (fx, fy, radius) ->
            val offsetY = if (index % 2 == 0) {
                drift * 10f
            } else {
                -drift * 10f
            }

            val center = Offset(
                size.width * fx,
                size.height * fy + offsetY
            )

            drawCircle(
                color = SoftRose.copy(
                    alpha = (0.55f * starAlphaMultiplier).coerceIn(0f, 1f)
                ),
                radius = radius.dp.toPx(),
                center = center
            )
        }
    }
}

@Composable
fun SplashScreen(onEnterWorld: () -> Unit) {
    var showMoonAndTitle by remember { mutableStateOf(false) }
    var showNickname by remember { mutableStateOf(false) }
    var showWelcomeAndButton by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(350)
        showMoonAndTitle = true

        kotlinx.coroutines.delay(750)
        showNickname = true

        kotlinx.coroutines.delay(750)
        showWelcomeAndButton = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        StarrySkyBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = showMoonAndTitle,
                enter = fadeIn(tween(900))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Rounded.NightsStay,
                        contentDescription = "هلال وردي مضيء",
                        tint = BrightPink,
                        modifier = Modifier.size(84.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "AYA'S SECRET WORLD",
                        color = SoftRose,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedVisibility(
                visible = showNickname,
                enter = fadeIn(tween(900))
            ) {
                Text(
                    text = "Ayoooochtyy",
                    color = BlushMist,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            AnimatedVisibility(
                visible = showWelcomeAndButton,
                enter = fadeIn(tween(900))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "مرحباً بكِ في عالمكِ الصغير، هذا المكان صُنع من أجلكِ.",
                        color = BlushMist,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 26.sp
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(
                        onClick = onEnterWorld,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrightPink,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                            .height(52.dp)
                    ) {
                        Text(
                            text = "اكتشفي عالمكِ",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "من عبد الواحد إلى آية ❤️",
                        color = SoftRose,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun HomeHubScreen(
    navController: NavHostController,
    unlockedSecretsCount: Int
) {
    Box(modifier = Modifier.fillMaxSize()) {
        StarrySkyBackground(starAlphaMultiplier = 0.55f)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MidnightCard
                    ),
                    border = BorderStroke(1.dp, BorderRose),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "مرحباً بكِ يا Ayoooochtyy 🌙",
                            color = SoftRose,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "عالمكِ الخاص يعمل بالكامل دون إنترنت، بلا إعلانات ولا تسجيل دخول، محفوظ بهدوء على هاتفكِ.",
                            color = BlushMist,
                            fontSize = 14.sp,
                            lineHeight = 22.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "صُنع خصيصاً من أجلكِ يا Ayoooochtyy.",
                            color = MutedText,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            item {
                val quickLinks = listOf(
                    Triple("عالم آية", "شخصيتكِ، اهتماماتكِ، وحلمكِ", Screen.AyaWorld.route),
                    Triple("ألبوم الذكريات", "الصور، المجموعات، وإضافة صوركِ", Screen.Album.route),
                    Triple("حديقة الورد", "كل وردة تحمل ذكرى أو رسالة", Screen.RoseGarden.route),
                    Triple("حكايتنا", "21 مايو 2026 والخط الزمني", Screen.OurStory.route),
                    Triple("الرواية — AYA'S STORY", "قصة غموض وتشويق من أجلكِ", Screen.Novel.route),
                    Triple("الرسائل المفاجئة", "صباحية، مسائية، وأسرار ($unlockedSecretsCount مفعّلة)", Screen.Surprises.route),
                    Triple("السر المخفي", "لغز صغير يفتح الرسالة الكاملة", Screen.Secret.route)
                )

                quickLinks.forEach { (title, desc, route) ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = ElevatedCard
                        ),
                        border = BorderStroke(1.dp, BorderRose),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                navController.navigate(route)
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    title,
                                    color = BlushMist,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    desc,
                                    color = MutedText,
                                    fontSize = 13.sp
                                )
                            }

                            Icon(
                                Icons.Rounded.ChevronLeft,
                                contentDescription = null,
                                tint = SoftRose
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "من عبد الواحد إلى آية ❤️",
                    color = SoftRose,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun AyaWorldScreen() {
    var selectedTrait by remember {
        mutableStateOf<TraitCardItem?>(null)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MidnightCard
                ),
                border = BorderStroke(1.dp, BorderRose),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "بطاقة آية — Ayoooochtyy",
                        color = SoftRose,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "وهران، الجزائر • عيد الميلاد: 28 يناير • السنة الثانية ثانوي (شعبة آداب) • ذاكرة قوية وذكاء لافت.",
                        color = BlushMist,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )
                }
            }
        }

        items(SecretWorldRepository.ayaTraits) { trait ->
            val isExpanded = selectedTrait?.title == trait.title

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (isExpanded) ElevatedCard else MidnightCard
                ),
                border = BorderStroke(
                    1.dp,
                    if (isExpanded) BrightPink else BorderRose
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedTrait = if (isExpanded) null else trait
                    }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(BrightPink.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            trait.icon,
                            contentDescription = trait.title,
                            tint = SoftRose
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            trait.title,
                            color = BlushMist,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            trait.subtitle,
                            color = MutedText,
                            fontSize = 13.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "صُنع خصيصاً من أجلكِ يا Ayoooochtyy.",
                color = SoftRose,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
fun AlbumScreen(
    photos: List<MemoryPhoto>,
    onPhotosChanged: (List<MemoryPhoto>) -> Unit
) {
    val context = LocalContext.current

    var selectedCategory by remember {
        mutableStateOf(AlbumCategory.ALL)
    }

    var inspectedPhoto by remember {
        mutableStateOf<MemoryPhoto?>(null)
    }

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var pendingPickedUri by remember {
        mutableStateOf<String?>(null)
    }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            pendingPickedUri = uri.toString()
            showAddDialog = true
        }
    }

    val filtered = remember(photos, selectedCategory) {
        if (selectedCategory == AlbumCategory.ALL) {
            photos
        } else {
            photos.filter { it.category == selectedCategory }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ألبوم الذكريات",
                color = SoftRose,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    imagePicker.launch("image/*")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrightPink
                )
            ) {
                Icon(
                    Icons.Rounded.AddPhotoAlternate,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text("إضافة صورة", fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(AlbumCategory.entries) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                    },
                    label = {
                        Text(category.arabicLabel, fontSize = 12.sp)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.id }) { photo ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MidnightCard
                    ),
                    border = BorderStroke(1.dp, BorderRose),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            inspectedPhoto = photo
                        }
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        if (photo.localUri != null || photo.drawableRes != null) {
                            AsyncImage(
                                model = photo.localUri ?: photo.drawableRes,
                                contentDescription = photo.title,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(230.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(ObsidianBlack)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(ElevatedCard),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "إطار محفوظ للصورة الأصلية\n(دون تعديل ملامح الوجه)",
                                    color = SoftRose,
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            photo.title,
                            color = BlushMist,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        if (photo.dateText.isNotBlank()) {
                            Text(
                                photo.dateText,
                                color = SoftRose,
                                fontSize = 12.sp
                            )
                        }

                        if (photo.caption.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                photo.caption,
                                color = MutedText,
                                fontSize = 13.sp,
                                lineHeight = 20.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (photo.localUri != null) {
                                OutlinedButton(
                                    onClick = {
                                        val savedPath =
                                            SecretWorldRepository.exportPhotoToDevice(
                                                context,
                                                photo
                                            )

                                        Toast.makeText(
                                            context,
                                            if (savedPath != null) {
                                                "تم حفظ نسخة على الهاتف"
                                            } else {
                                                "تعذر الحفظ"
                                            },
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                ) {
                                    Text(
                                        "حفظ نسخة",
                                        fontSize = 12.sp,
                                        color = SoftRose
                                    )
                                }

                                OutlinedButton(
                                    onClick = {
                                        val intent =
                                            SecretWorldRepository.sharePhotoIntent(
                                                context,
                                                photo
                                            )

                                        if (intent != null) {
                                            context.startActivity(
                                                Intent.createChooser(
                                                    intent,
                                                    "مشاركة الصورة"
                                                )
                                            )
                                        } else {
                                            Toast.makeText(
                                                context,
                                                "تعذرت مشاركة الصورة",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                ) {
                                    Text(
                                        "مشاركة",
                                        fontSize = 12.sp,
                                        color = SoftRose
                                    )
                                }
                            }

                            TextButton(
                                onClick = {
                                    onPhotosChanged(
                                        photos.filterNot {
                                            it.id == photo.id
                                        }
                                    )
                                }
                            ) {
                                Text(
                                    "حذف",
                                    fontSize = 12.sp,
                                    color = BrightPink
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog && pendingPickedUri != null) {
        var titleInput by remember { mutableStateOf("") }
        var captionInput by remember { mutableStateOf("") }
        var dateInput by remember { mutableStateOf("") }

        var chosenCategory by remember {
            mutableStateOf(AlbumCategory.MEMORIES)
        }

        var categoryMenuExpanded by remember {
            mutableStateOf(false)
        }

        AlertDialog(
            onDismissRequest = {
                showAddDialog = false
                pendingPickedUri = null
            },
            containerColor = MidnightCard,
            title = {
                Text("حفظ ذكرى جديدة", color = SoftRose)
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text("عنوان الصورة") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = dateInput,
                        onValueChange = { dateInput = it },
                        label = { Text("التاريخ") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = captionInput,
                        onValueChange = { captionInput = it },
                        label = { Text("وصف أو تعليق") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                categoryMenuExpanded = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "التصنيف: ${chosenCategory.arabicLabel}",
                                color = SoftRose
                            )
                        }

                        DropdownMenu(
                            expanded = categoryMenuExpanded,
                            onDismissRequest = {
                                categoryMenuExpanded = false
                            }
                        ) {
                            AlbumCategory.entries
                                .filter { it != AlbumCategory.ALL }
                                .forEach { category ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(category.arabicLabel)
                                        },
                                        onClick = {
                                            chosenCategory = category
                                            categoryMenuExpanded = false
                                        }
                                    )
                                }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val uriString = pendingPickedUri

                        if (uriString != null) {
                            val imported =
                                SecretWorldRepository.importPhotoToLocalStorage(
                                    context = context,
                                    sourceUri = android.net.Uri.parse(uriString),
                                    title = titleInput,
                                    caption = captionInput,
                                    dateText = dateInput,
                                    category = chosenCategory
                                )

                            if (imported != null) {
                                onPhotosChanged(listOf(imported) + photos)
                            } else {
                                Toast.makeText(
                                    context,
                                    "تعذرت إضافة الصورة",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                        showAddDialog = false
                        pendingPickedUri = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrightPink
                    )
                ) {
                    Text("حفظ")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showAddDialog = false
                        pendingPickedUri = null
                    }
                ) {
                    Text("إلغاء", color = MutedText)
                }
            }
        )
    }

    inspectedPhoto?.let { photo ->
        AlertDialog(
            onDismissRequest = {
                inspectedPhoto = null
            },
            containerColor = MidnightCard,
            title = {
                Text(photo.title, color = SoftRose)
            },
            text = {
                Column {
                    if (photo.localUri != null || photo.drawableRes != null) {
                        AsyncImage(
                            model = photo.localUri ?: photo.drawableRes,
                            contentDescription = photo.title,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(280.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Text(
                        photo.caption,
                        color = BlushMist,
                        fontSize = 14.sp
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        inspectedPhoto = null
                    }
                ) {
                    Text("إغلاق", color = SoftRose)
                }
            }
        )
    }
}

@Composable
fun RoseGardenScreen(
    roses: List<RoseMemory>,
    onAddRose: (String, String, String) -> Unit
) {
    var activeRose by remember {
        mutableStateOf<RoseMemory?>(null)
    }

    var showAddRose by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "حديقة الورد",
                color = SoftRose,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    showAddRose = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrightPink
                )
            ) {
                Text("إضافة وردة", fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "اضغطي على أي وردة لتقرئي الذكرى أو الرسالة المخبأة فيها.",
            color = MutedText,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(roses, key = { it.id }) { rose ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MidnightCard
                    ),
                    border = BorderStroke(1.dp, BorderRose),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            activeRose = rose
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.LocalFlorist,
                            contentDescription = null,
                            tint = BrightPink,
                            modifier = Modifier.size(28.dp)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                rose.title,
                                color = BlushMist,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                rose.dateLabel,
                                color = SoftRose,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }

    activeRose?.let { rose ->
        AlertDialog(
            onDismissRequest = {
                activeRose = null
            },
            containerColor = MidnightCard,
            title = {
                Text("🌹 ${rose.title}", color = SoftRose)
            },
            text = {
                Column {
                    Text(
                        rose.shortMessage,
                        color = BlushMist,
                        fontSize = 15.sp,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "من عبد الواحد إلى آية ❤️",
                        color = SoftRose,
                        fontSize = 12.sp
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        activeRose = null
                    }
                ) {
                    Text("إغلاق", color = SoftRose)
                }
            }
        )
    }

    if (showAddRose) {
        var rTitle by remember { mutableStateOf("") }
        var rDate by remember { mutableStateOf("") }
        var rMsg by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = {
                showAddRose = false
            },
            containerColor = MidnightCard,
            title = {
                Text("إضافة وردة جديدة", color = SoftRose)
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = rTitle,
                        onValueChange = { rTitle = it },
                        label = { Text("اسم الوردة") }
                    )

                    OutlinedTextField(
                        value = rDate,
                        onValueChange = { rDate = it },
                        label = { Text("التاريخ أو المناسبة") }
                    )

                    OutlinedTextField(
                        value = rMsg,
                        onValueChange = { rMsg = it },
                        label = { Text("الرسالة القصيرة") }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (rMsg.isNotBlank()) {
                            onAddRose(rTitle, rDate, rMsg)
                            showAddRose = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrightPink
                    )
                ) {
                    Text("حفظ")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showAddRose = false
                    }
                ) {
                    Text("إلغاء", color = MutedText)
                }
            }
        )
    }
}

@Composable
fun OurStoryScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MidnightCard
                ),
                border = BorderStroke(1.dp, BorderRose),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "21 مايو 2026، اليوم الذي بدأت فيه حكايتنا.",
                        color = SoftRose,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "بداية التعارف عبر إنستغرام، وخط زمني يحفظ محطات حكايتنا مع مكان للذكريات القادمة.",
                        color = BlushMist,
                        fontSize = 13.sp,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        items(SecretWorldRepository.timelineMilestones) { item ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (item.isFuturePlaceholder) {
                        ElevatedCard
                    } else {
                        MidnightCard
                    }
                ),
                border = BorderStroke(1.dp, BorderRose),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = if (item.isFuturePlaceholder) {
                            Icons.Rounded.StarBorder
                        } else {
                            Icons.Rounded.Favorite
                        },
                        contentDescription = null,
                        tint = BrightPink,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            item.date,
                            color = SoftRose,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            item.title,
                            color = BlushMist,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            item.description,
                            color = MutedText,
                            fontSize = 13.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NovelScreen(
    chapters: List<StoryChapter>,
    onAddChapter: (String, String, String) -> Unit
) {
    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    var showNewChapterDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(chapters.size) {
        if (chapters.isNotEmpty() && selectedIndex >= chapters.size) {
            selectedIndex = chapters.lastIndex
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "AYA'S STORY",
                color = SoftRose,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    showNewChapterDialog = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrightPink
                )
            ) {
                Text("فصل جديد", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(chapters.indices.toList()) { idx ->
                FilterChip(
                    selected = selectedIndex == idx,
                    onClick = {
                        selectedIndex = idx
                    },
                    label = {
                        Text(chapters[idx].partLabel, fontSize = 12.sp)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        val chapter = chapters.getOrNull(selectedIndex)

        if (chapter != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(18.dp))
                    .background(ParchmentCream)
                    .padding(20.dp)
            ) {
                item {
                    Text(
                        chapter.partLabel,
                        color = BrightPink,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        chapter.title,
                        color = ParchmentInk,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = chapter.body,
                        color = ParchmentInk,
                        fontSize = 16.sp,
                        lineHeight = 30.sp
                    )
                }
            }
        }
    }

    if (showNewChapterDialog) {
        var partInput by remember {
            mutableStateOf("الجزء الثاني")
        }

        var titleInput by remember {
            mutableStateOf("")
        }

        var bodyInput by remember {
            mutableStateOf("")
        }

        AlertDialog(
            onDismissRequest = {
                showNewChapterDialog = false
            },
            containerColor = MidnightCard,
            title = {
                Text("إضافة جزء أو فصل جديد", color = SoftRose)
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = partInput,
                        onValueChange = { partInput = it },
                        label = { Text("الجزء / الفصل") }
                    )

                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text("عنوان الفصل") }
                    )

                    OutlinedTextField(
                        value = bodyInput,
                        onValueChange = { bodyInput = it },
                        label = { Text("نص الفصل") },
                        modifier = Modifier.height(140.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (bodyInput.isNotBlank()) {
                            onAddChapter(
                                partInput,
                                titleInput,
                                bodyInput
                            )

                            selectedIndex = chapters.size
                            showNewChapterDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrightPink
                    )
                ) {
                    Text("إضافة")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showNewChapterDialog = false
                    }
                ) {
                    Text("إلغاء", color = MutedText)
                }
            }
        )
    }
}

@Composable
fun SurprisesScreen(unlockedSecrets: Set<String>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "الرسائل المفاجئة والأسرار",
                color = SoftRose,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        items(SecretWorldRepository.surpriseMessages) { msg ->
            val isLocked = msg.isSecret &&
                !unlockedSecrets.contains(msg.id)

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MidnightCard
                ),
                border = BorderStroke(1.dp, BorderRose),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        msg.tag,
                        color = SoftRose,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        msg.title,
                        color = BlushMist,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isLocked) {
                            "رسالة مخفية — اكتشفيها من قسم السر المخفي ✨"
                        } else {
                            msg.content
                        },
                        color = if (isLocked) MutedText else BlushMist,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

@Composable
fun SecretPuzzleScreen(
    alreadyUnlocked: Boolean,
    onSecretUnlocked: () -> Unit
) {
    var answerInput by remember {
        mutableStateOf("")
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    var unlocked by remember(alreadyUnlocked) {
        mutableStateOf(alreadyUnlocked)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MidnightCard
                ),
                border = BorderStroke(1.dp, BorderRose),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        "السر المخفي ✨",
                        color = SoftRose,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = SecretWorldRepository.SECRET_QUESTION,
                        color = BlushMist,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = answerInput,
                        onValueChange = {
                            answerInput = it
                            errorMessage = null
                        },
                        placeholder = {
                            Text("مثال: 21 مايو 2026")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            val normalized =
                                answerInput.trim().lowercase()

                            val isCorrect =
                                SecretWorldRepository.ACCEPTED_ANSWERS.any {
                                    normalized.contains(it) ||
                                        normalized == it
                                }

                            if (isCorrect) {
                                if (!unlocked) {
                                    unlocked = true
                                    onSecretUnlocked()
                                }

                                errorMessage = null
                            } else {
                                errorMessage =
                                    "تلميح لطيف: اليوم الذي بدأنا فيه الكلام على إنستغرام."
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrightPink
                        )
                    ) {
                        Icon(
                            Icons.Rounded.Favorite,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text("اكتشاف الرسالة")
                    }

                    errorMessage?.let {
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            it,
                            color = SoftRose,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        if (unlocked) {
            item {
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn(tween(900))
                ) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = ElevatedCard
                        ),
                        border = BorderStroke(1.dp, BrightPink),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = BrightPink
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    "رسالة عبد الواحد إلى آية",
                                    color = SoftRose,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = SecretWorldRepository.MASTER_SECRET_LETTER,
                                color = BlushMist,
                                fontSize = 15.sp,
                                lineHeight = 28.sp
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "من عبد الواحد إلى آية ❤️",
                                color = SoftRose,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
