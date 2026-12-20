
package com.abdelouahed.ayassecretworld.data

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.core.content.FileProvider
import com.abdelouahed.ayassecretworld.model.*
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object SecretWorldRepository {

    const val SECRET_QUESTION = "في أي يوم بدأ تعارفنا عبر إنستغرام؟"

    val ACCEPTED_ANSWERS = listOf(
        "21 مايو 2026",
        "21 ماي 2026",
        "21/05/2026",
        "21-05-2026",
        "may 21 2026",
        "21 may 2026"
    )

    const val MASTER_SECRET_LETTER = """إلى آيتي، إلى Ayoooochtyy…
لا أعرف من أين أبدأ، ولا كيف أشرح لكِ ما بداخلي من كلمات، لكنني أعرف شيئاً واحداً: أنكِ لستِ مجرد شخص مرّ في حياتي، بل أصبحتِ جزءاً من تفاصيل أيامي، ومن الأشياء التي تجعل للحياة معنى أجمل.
منذ ذلك اليوم، 21 مايو 2026، حين بدأ تعارفنا، لم أكن أعلم أن محادثة بسيطة على إنستغرام ستصبح بداية حكاية تحمل كل هذه المشاعر والذكريات. لم أكن أعلم أنني سأحفظ تاريخاً كهذا في قلبي، وأن اسمكِ سيصبح من الأسماء التي أحب رؤيتها حتى في أبسط تفاصيل يومي.
آية، أحب فيكِ أشياء كثيرة؛ أحب عالمكِ الصغير، حبكِ للكتب والروايات، الورد، القطط، اللون الأسود، وحتى الطاكوس الذي تصنعينه بيديكِ. أحب أحلامكِ وطموحكِ، وأتمنى أن أراكِ يوماً تحققين حلمكِ وتصبحين المحققة الجنائية التي تتمنين أن تكونيها. أريدكِ أن تعرفي أن أحلامكِ تستحق أن تتحقق، وأنكِ قادرة على الوصول إليها.
ربما لا أستطيع أن أكون بجانبكِ في كل لحظة، وربما تفصل بيننا المسافات، لكن المسافة لا تستطيع أن تمحو قيمة إنسان أصبح عزيزاً إلى هذا الحد. أتمنى أن أكون الشخص الذي تجدين عنده الأمان والصدق، والذي تستطيعين أن تتحدثي معه دون خوف من أن يحكم عليكِ.
لم أصنع لكِ هذا التطبيق لأنه مجرد هدية، بل لأنني أردت أن أترك لكِ شيئاً يحمل اسمكِ، شيئاً تستطيعين فتحه في أي وقت، فتجدين فيه ذكرياتنا ورسائلي وبعض التفاصيل الصغيرة التي أحببتها فيكِ. أردت أن يكون لكِ عالم خاص، عالم لا يشبه أي مكان آخر، لأنكِ بالنسبة إليّ لستِ شخصاً عادياً.
وإذا جاء يوم شعرتِ فيه بالتعب أو نسيتِ كم أنتِ مميزة، افتحي هذه الرسالة وتذكري أن هناك شخصاً رأى فيكِ أشياء جميلة، وأراد أن يحفظها في هدية صنعها خصيصاً لكِ.
آية، لا أعدكِ بأن الحياة ستكون دائماً سهلة، لكنني أتمنى أن تبقى بيننا الصراحة والاحترام والوفاء، وأن لا نسمح للخلافات الصغيرة أن تنسينا قيمة اللحظات الجميلة التي عشناها.
وفي النهاية، أريدكِ أن تعرفي أن أجمل ما في هذه الهدية ليس القمر ولا النجوم ولا الصور ولا الكلمات، بل أنها صُنعت من أجلكِ أنتِ.
من عبد الواحد إلى آية.
ستبقين صاحبة هذا العالم، وستبقى هذه الصفحات شاهدة على حكاية بدأت يوم 21 مايو 2026."""

    val ayaTraits = listOf(
        TraitCardItem("اللون المفضل", "الأسود الأنيق الذي يعكس هدوءكِ وغموضكِ الجميل.", Icons.Rounded.DarkMode),
        TraitCardItem("الأكلات المفضلة", "عاشقة الماكلة، البرغر، والطاكوس الذي تصنعينه بيديكِ.", Icons.Rounded.Restaurant),
        TraitCardItem("الكتب والروايات", "عالم القراءة والخيال والقصص التي تأخذكِ بعيداً.", Icons.Rounded.MenuBook),
        TraitCardItem("حب الورد", "ورود ناعمة وهادئة تليق بقلبكِ.", Icons.Rounded.LocalFlorist),
        TraitCardItem("حب كوريا", "تفاصيل وثقافة وأجواء كوريا التي تحبينها.", Icons.Rounded.AutoAwesome),
        TraitCardItem("قططكِ الغالية", "قططكِ التي تعتبرينها مثل بناتكِ بكل حنان.", Icons.Rounded.Pets),
        TraitCardItem("أغنيتكِ المفضلة", "It's You", Icons.Rounded.MusicNote),
        TraitCardItem("المغنون المفضلون", "شيرين و Blok3", Icons.Rounded.Headphones),
        TraitCardItem("حلم المحققة الجنائية", "ذكاء حاد، ذاكرة قوية، وشغف بكشف الأسرار والحقائق.", Icons.Rounded.Search)
    )

    val initialRoses = listOf(
        RoseMemory("r1", "وردة البداية", "21 مايو 2026", "من أول رسالة على إنستغرام والقلب اختار أن يحفظ تفاصيلكِ."),
        RoseMemory("r2", "وردة الذاكرة القوية", "همسة لـ Ayoooochtyy", "أحب كيف تتذكرين أدق التفاصيل؛ وأنا أحفظ كل لحظة معكِ."),
        RoseMemory("r3", "وردة الطاكوس والبرغر", "تفصيل صغير", "حتى الطاكوس الذي تصنعينه بيديكِ له مكانة خاصة في ذاكرتي."),
        RoseMemory("r4", "وردة المحققة المستقبلية", "حلمكِ الكبير", "بعقلكِ وذكائكِ، ستصلين إلى حلمكِ وتكونين محققة جنائية رائعة."),
        RoseMemory("r5", "وردة الأمان", "من عبد الواحد إلى آية ❤️", "مهما باعدت المسافات، ستبقين عزيزة جداً ومميزة.")
    )

    val timelineMilestones = listOf(
        TimelineMilestone("21 مايو 2026", "بداية التعارف", "اليوم الذي بدأت فيه حكايتنا عبر إنستغرام."),
        TimelineMilestone("21 يونيو 2026", "مرور شهر على بداية الحكاية", "شهر أول مليء بالكلام والتقارب واكتشاف التفاصيل."),
        TimelineMilestone("20 يوليو 2026", "مرور شهرين", "شهران من الحكاية والود والذكريات الجميلة."),
        TimelineMilestone("20 سبتمبر 2026", "مرور أربعة أشهر", "أربعة أشهر ونحن نكتب فصولاً أعمق في حكايتنا."),
        TimelineMilestone("21 نوفمبر 2026", "إكمال ستة أشهر معاً", "نصف عام كامل من الحكاية التي أعتز بها."),
        TimelineMilestone("ذكريات قادمة ✨", "مكان للصور والرسائل المستقبلية", "مخصص لإضافة صورنا معاً، ورسائل ومناسبات الأيام القادمة.", isFuturePlaceholder = true)
    )

    val initialChapters = listOf(
        StoryChapter(
            partLabel = "الجزء الأول — الفصل 1",
            title = "خيط في ليلة وهرانية هادئة",
            body = """في مدينة وهران، حيث يلتقي هدوء الليل بذاكرة لا تنسى شيئاً، كانت آية تملك موهبة نادرة: عقل يقظ يربط الخيوط الصغيرة، وذاكرة تحتفظ بأدق التفاصيل التي يغفل عنها الآخرون.

كانت تحب الكتب والروايات، وتجد في أجواء كوريا سحراً خاصاً، لكنها كانت تخشى المرتفعات وتتعامل معها بحذر شديد. ومع ذلك، كان في داخلها طموح كبير بأن تصبح يوماً محققة جنائية قادرة على قراءة ما وراء السطور.

وفي قلب هذا العالم الهادئ، ظهر عبد الواحد؛ شخص دخل الحكاية بصدق وهدوء، ليكون رفيقاً قريباً يفهم عمق تفكيرها ويقدّر عالمها الصغير دون أن يثقل عليه."""
        ),
        StoryChapter(
            partLabel = "الجزء الأول — الفصل 2",
            title = "ظلال القمر ورسالة لم تُكتب بعد",
            body = """وصلت إلى آية قضية غامضة تتعلق بوثيقة قديمة ورسالة مشفّرة تركها شخص يراقب المكان من بعيد. لم يكن هناك خطر مداهم، بل توتر خفيف وتشويق يجعل كل خطوة محسوبة.

أخذت آية دفترها الأسود، وبدأت بمطابقة التواريخ والرموز. بينما كانت تراجع التفاصيل، ساندها عبد الواحد برؤية هادئة وملاحظة دقيقة فتحت باباً لم يكن يخطر على بال.

وعندما اقتربت من حل اللغز، وجدت في نهاية الصفحات سطراً مكتوباً بخط ناعم: "بعض الأسرار لا تُكشف بالعجلة، بل بمن يحفظ الوفاء والذاكرة... ابحثي عن النجمة الأقرب إلى الهلال" — رسالة مخفية تمهّد للجزء الثاني."""
        )
    )

    val surpriseMessages = listOf(
        SurpriseMessage("s1", "رسالة صباحية", "صباح النور يا Ayoooochtyy", "أتمنى لكِ يوماً هادئاً وجميلاً، مليئاً بالراحة واللحظات اللطيفة.", isSecret = false),
        SurpriseMessage("s2", "رسالة مسائية", "مساء الهدوء والقمر", "مع حلول المساء، تذكري أن هناك من يتمنى لكِ دائماً الطمأنينة والخير.", isSecret = false),
        SurpriseMessage("s3", "عند فتح التطبيق", "أهلاً بكِ في عالمكِ", "هذا العالم صُنع ليكون مساحة هادئة لكِ وحدكِ، بكل تفاصيله.", isSecret = false),
        SurpriseMessage("s4", "نجمة أو وردة", "همسة بين السطور", "في ذكائكِ وذاكرتكِ القوية ما يجعلكِ قادرة على تجاوز أي صعوبة.", isSecret = false),
        SurpriseMessage("s5", "مناسبة خاصة", "إلى 28 يناير وما بعدها", "كل عام وأنتِ بخير وطمأنينة، وطموحكِ يزداد وضوحاً وقوة.", isSecret = false),
        SurpriseMessage("sec1", "سر مخفي #1", "رسالة من وراء النجوم", "الوفاء الحقيقي يظهر في التفاصيل الصغيرة التي لا يراها الجميع.", isSecret = true),
        SurpriseMessage("sec2", "سر مخفي #2", "وعد هادئ", "سيبقى هذا التطبيق شاهداً على حكاية بدأت يوم 21 مايو 2026 بكل احترام وصدق.", isSecret = true)
    )

    // صور افتراضية: لا تحتاج إلى ملفات صور خارجية حتى ينجح البناء.
    fun defaultPhotos(): List<MemoryPhoto> = listOf(
        MemoryPhoto(
            id = "aya_1",
            title = "صورة آية — Ayoooochtyy",
            caption = "صورة أصلية لآية محفوظة كما أُرسلت دون أي تعديل على ملامح الوجه.",
            dateText = "صور آية",
            category = AlbumCategory.AYA,
            placeholderKey = "aya_portrait"
        ),
        MemoryPhoto(
            id = "aya_cat_1",
            title = "آية مع قطتها البيضاء الصغيرة",
            caption = "صورة أصلية لآية وهي تحتضن قطتها البيضاء الصغيرة دون أي تعديل.",
            dateText = "صور آية • القطط",
            category = AlbumCategory.AYA,
            placeholderKey = "aya_white_kitten"
        ),
        MemoryPhoto(
            id = "cat_1",
            title = "قط صغير أبيض وأسود مع قط فاتح",
            caption = "من عالم القطط التي تحبها آية — محفوظة كما هي دون تعديل.",
            dateText = "القطط",
            category = AlbumCategory.CATS,
            placeholderKey = "cats_black_white"
        ),
        MemoryPhoto(
            id = "cat_2",
            title = "قط كريمي بأطراف سوداء",
            caption = "من عالم القطط التي تحبها آية — محفوظة كما هي دون تعديل.",
            dateText = "القطط",
            category = AlbumCategory.CATS,
            placeholderKey = "cream_cat"
        ),
        MemoryPhoto(
            id = "abdel_future",
            title = "صور عبد الواحد وصورنا معاً",
            caption = "مساحة جاهزة لإضافة صور عبد الواحد وصوركما معاً من معرض الهاتف مباشرة.",
            dateText = "الذكريات",
            category = AlbumCategory.TOGETHER,
            placeholderKey = "future_slot"
        )
    )

    private fun stateFile(context: Context): File =
        File(context.filesDir, "aya_secret_world_state.json")

    private fun readRoot(context: Context): JSONObject {
        val file = stateFile(context)
        return try {
            if (file.exists()) {
                JSONObject(file.readText(Charsets.UTF_8))
            } else {
                JSONObject()
            }
        } catch (_: Exception) {
            JSONObject()
        }
    }

    private fun writeRoot(context: Context, root: JSONObject) {
        try {
            stateFile(context).writeText(root.toString(), Charsets.UTF_8)
        } catch (_: Exception) {
            // نتجنب إيقاف التطبيق إذا تعذر الحفظ.
        }
    }

    fun loadSavedPhotos(context: Context): List<MemoryPhoto> {
        val arr = readRoot(context).optJSONArray("photos")
            ?: return defaultPhotos()

        return try {
            val list = mutableListOf<MemoryPhoto>()

            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val catName = obj.optString("category", AlbumCategory.MEMORIES.name)
                val category = runCatching {
                    AlbumCategory.valueOf(catName)
                }.getOrDefault(AlbumCategory.MEMORIES)

                list.add(
                    MemoryPhoto(
                        id = obj.getString("id"),
                        title = obj.optString("title", ""),
                        caption = obj.optString("caption", ""),
                        dateText = obj.optString("dateText", ""),
                        category = category,
                        localUri = obj.optString("localUri", "").ifBlank { null },
                        placeholderKey = obj.optString("placeholderKey", "").ifBlank { null },
                        drawableRes = obj.optInt("drawableRes", 0).takeIf { it != 0 }
                    )
                )
            }

            if (list.isEmpty()) defaultPhotos() else list
        } catch (_: Exception) {
            defaultPhotos()
        }
    }

    fun savePhotos(context: Context, photos: List<MemoryPhoto>) {
        val arr = JSONArray()

        photos.forEach { p ->
            val obj = JSONObject().apply {
                put("id", p.id)
                put("title", p.title)
                put("caption", p.caption)
                put("dateText", p.dateText)
                put("category", p.category.name)
                put("localUri", p.localUri ?: "")
                put("placeholderKey", p.placeholderKey ?: "")
                put("drawableRes", p.drawableRes ?: 0)
            }
            arr.put(obj)
        }

        val root = readRoot(context)
        root.put("photos", arr)
        writeRoot(context, root)
    }

    fun loadSavedRoses(context: Context): List<RoseMemory> {
        val arr = readRoot(context).optJSONArray("roses")
            ?: return initialRoses

        return try {
            val result = mutableListOf<RoseMemory>()

            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                result.add(
                    RoseMemory(
                        id = obj.getString("id"),
                        title = obj.optString("title", ""),
                        dateLabel = obj.optString("dateLabel", ""),
                        shortMessage = obj.optString("shortMessage", "")
                    )
                )
            }

            if (result.isEmpty()) initialRoses else result
        } catch (_: Exception) {
            initialRoses
        }
    }

    fun saveRoses(context: Context, roses: List<RoseMemory>) {
        val arr = JSONArray()

        roses.forEach { rose ->
            arr.put(
                JSONObject().apply {
                    put("id", rose.id)
                    put("title", rose.title)
                    put("dateLabel", rose.dateLabel)
                    put("shortMessage", rose.shortMessage)
                }
            )
        }

        val root = readRoot(context)
        root.put("roses", arr)
        writeRoot(context, root)
    }

    fun loadSavedChapters(context: Context): List<StoryChapter> {
        val arr = readRoot(context).optJSONArray("chapters")
            ?: return initialChapters

        return try {
            val result = mutableListOf<StoryChapter>()

            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                result.add(
                    StoryChapter(
                        partLabel = obj.optString("partLabel", ""),
                        title = obj.optString("title", ""),
                        body = obj.optString("body", "")
                    )
                )
            }

            if (result.isEmpty()) initialChapters else result
        } catch (_: Exception) {
            initialChapters
        }
    }

    fun saveChapters(context: Context, chapters: List<StoryChapter>) {
        val arr = JSONArray()

        chapters.forEach { chapter ->
            arr.put(
                JSONObject().apply {
                    put("partLabel", chapter.partLabel)
                    put("title", chapter.title)
                    put("body", chapter.body)
                }
            )
        }

        val root = readRoot(context)
        root.put("chapters", arr)
        writeRoot(context, root)
    }

    fun loadUnlockedSecrets(context: Context): Set<String> {
        val arr = readRoot(context).optJSONArray("unlockedSecrets")
            ?: return emptySet()

        return try {
            buildSet {
                for (i in 0 until arr.length()) {
                    add(arr.getString(i))
                }
            }
        } catch (_: Exception) {
            emptySet()
        }
    }

    fun saveUnlockedSecrets(context: Context, secrets: Set<String>) {
        val arr = JSONArray()
        secrets.forEach { arr.put(it) }

        val root = readRoot(context)
        root.put("unlockedSecrets", arr)
        writeRoot(context, root)
    }

    fun importPhotoToLocalStorage(
        context: Context,
        sourceUri: Uri,
        title: String,
        caption: String,
        dateText: String,
        category: AlbumCategory
    ): MemoryPhoto? {
        return try {
            val photosDir = File(context.filesDir, "local_album").apply {
                mkdirs()
            }

            val timestamp = System.currentTimeMillis()
            val outFile = File(photosDir, "aya_$timestamp.jpg")

            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            } ?: return null

            MemoryPhoto(
                id = "local_$timestamp",
                title = title.ifBlank { "ذكرى جديدة" },
                caption = caption,
                dateText = dateText.ifBlank {
                    SimpleDateFormat("dd MMM yyyy", Locale("ar")).format(Date())
                },
                category = category,
                localUri = Uri.fromFile(outFile).toString()
            )
        } catch (_: Exception) {
            null
        }
    }

    fun exportPhotoToDevice(context: Context, photo: MemoryPhoto): String? {
        val path = photo.localUri?.removePrefix("file://") ?: return null
        val src = File(path)

        if (!src.exists()) return null

        return try {
            val exportDir = File(
                context.getExternalFilesDir(null),
                "AYA_SECRET_WORLD_EXPORTS"
            ).apply {
                mkdirs()
            }

            val dst = File(exportDir, "exported_${src.name}")
            src.copyTo(dst, overwrite = true)
            dst.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    fun sharePhotoIntent(context: Context, photo: MemoryPhoto): Intent? {
        val path = photo.localUri?.removePrefix("file://") ?: return null
        val file = File(path)

        if (!file.exists()) return null

        val bmp: Bitmap? = BitmapFactory.decodeFile(file.absolutePath)
        if (bmp == null) return null

        val shareDir = File(context.cacheDir, "shared_memories").apply {
            mkdirs()
        }

        val shareFile = File(shareDir, "share_${file.name}")
        shareFile.writeBytes(file.readBytes())

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            shareFile
        )

        return Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(
                Intent.EXTRA_TEXT,
                "${photo.title}\n${photo.caption}\nمن عبد الواحد إلى آية ❤️"
            )
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
}
