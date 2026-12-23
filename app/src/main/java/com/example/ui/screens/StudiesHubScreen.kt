package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.studies.BiblicalMysteriesData
import com.example.data.studies.BiblicalMysteryArticle
import com.example.data.studies.ChristianTradition
import com.example.data.studies.ChristianTraditionsData
import com.example.data.studies.ExtraBiblicalBook
import com.example.data.studies.ExtraBiblicalData
import com.example.ui.theme.ScriptureSerifFont

@Composable
fun StudiesHubScreen(
    selectedTabIndex: Int, // 0 = Mistérios, 1 = Livros Relacionados (Enoque+), 2 = Vertentes Cristãs
    onSelectTabIndex: (Int) -> Unit,
    onPlayAudio: (String, String) -> Unit
) {
    var openMystery by remember { mutableStateOf<BiblicalMysteryArticle?>(null) }
    var openExtraBook by remember { mutableStateOf<ExtraBiblicalBook?>(null) }
    var openTradition by remember { mutableStateOf<ChristianTradition?>(null) }

    // Detail screens with BackHandler
    if (openMystery != null) {
        BackHandler { openMystery = null }
        MysteryDetailView(
            article = openMystery!!,
            onBack = { openMystery = null },
            onPlayAudio = onPlayAudio
        )
        return
    }
    if (openExtraBook != null) {
        BackHandler { openExtraBook = null }
        ExtraBiblicalBookDetailView(
            book = openExtraBook!!,
            onBack = { openExtraBook = null },
            onPlayAudio = onPlayAudio
        )
        return
    }
    if (openTradition != null) {
        BackHandler { openTradition = null }
        TraditionDetailView(
            tradition = openTradition!!,
            onBack = { openTradition = null }
        )
        return
    }

    val tabTitles = listOf("Mistérios Ocultos", "Livros Relacionados", "Vertentes Cristãs")

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text("Biblioteca & Estudos", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Conteúdo raro, histórico e profundo disponível 100% offline.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tabTitles.indices.toList()) { idx ->
                    FilterChip(
                        selected = selectedTabIndex == idx,
                        onClick = { onSelectTabIndex(idx) },
                        label = { Text(tabTitles[idx]) },
                        modifier = Modifier.testTag("studies_tab_$idx")
                    )
                }
            }
        }

        when (selectedTabIndex) {
            0 -> MysteriesListContent(onOpenArticle = { openMystery = it })
            1 -> ExtraBiblicalListContent(onOpenBook = { openExtraBook = it })
            else -> ChristianTraditionsListContent(onOpenTradition = { openTradition = it })
        }
    }
}

@Composable
private fun MysteriesListContent(onOpenArticle: (BiblicalMysteryArticle) -> Unit) {
    val categories = listOf("Todos", "Seres & Origens", "Etimologia & Coincidências", "Códigos & Números", "Textos & Segredos", "Dicionário de Nomes")
    var selectedCat by remember { mutableStateOf("Todos") }
    var nameFilter by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_mysteries_banner_1798059012095),
                        contentDescription = "Ilustração editorial dos mistérios bíblicos",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text("O Que Quase Nenhum Púlpito Ensina", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Nephilins, Abadom vs. Shiva, raízes hebraicas, códigos de Gênesis 5 e segredos históricos.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = { selectedCat = cat },
                        label = { Text(cat) }
                    )
                }
            }
        }

        if (selectedCat == "Dicionário de Nomes") {
            item {
                OutlinedTextField(
                    value = nameFilter,
                    onValueChange = { nameFilter = it },
                    placeholder = { Text("Filtrar nome ou significado...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            val filteredNames = BiblicalMysteriesData.hiddenNamesDictionary.filter {
                nameFilter.isBlank() ||
                    it.name.contains(nameFilter, ignoreCase = true) ||
                    it.meaning.contains(nameFilter, ignoreCase = true) ||
                    it.surpriseFact.contains(nameFilter, ignoreCase = true)
            }
            items(filteredNames, key = { it.name }) { entry ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(entry.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                            Text(entry.originalScript, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text("Significado: ${entry.meaning}", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(entry.surpriseFact, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(4.dp))
                        Text(entry.reference, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        } else {
            val filtered = BiblicalMysteriesData.articles.filter {
                selectedCat == "Todos" || it.category == selectedCat
            }
            items(filtered, key = { it.id }) { article ->
                Card(
                    onClick = { onOpenArticle(article) },
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = article.category,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${article.readTimeMinutes} min",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(article.title, style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            article.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            article.primaryRefs,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MysteryDetailView(
    article: BiblicalMysteryArticle,
    onBack: () -> Unit,
    onPlayAudio: (String, String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar aos mistérios")
            }
            Text("Estudo Profundo", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            FilledTonalButton(
                onClick = {
                    val fullText = buildString {
                        append(article.title).append("\n\n")
                        article.sections.forEach { s ->
                            append(s.heading).append(".\n\n").append(s.body).append("\n\n")
                        }
                        append("Resumo chave: ").append(article.keyTakeaway)
                    }
                    onPlayAudio(article.title, fullText)
                }
            ) {
                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Ouvir")
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 6.dp, bottom = 110.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(article.category, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(4.dp))
                Text(article.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(6.dp))
                Text(article.primaryRefs, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                Spacer(Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                ) {
                    Text(
                        text = "“${article.hookQuote}”",
                        fontFamily = ScriptureSerifFont,
                        fontStyle = FontStyle.Italic,
                        fontSize = 16.sp,
                        lineHeight = 25.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(article.sections) { sec ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(sec.heading, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(
                        text = sec.body,
                        fontFamily = ScriptureSerifFont,
                        fontSize = 16.5.sp,
                        lineHeight = 27.sp
                    )
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(Modifier.width(8.dp))
                            Text("Ponto-Chave", style = MaterialTheme.typography.titleSmall)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(article.keyTakeaway, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExtraBiblicalListContent(onOpenBook: (ExtraBiblicalBook) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_extra_biblical_banner_1798059011578),
                        contentDescription = "Pergaminhos antigos e jarros de barro",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text("Livros Relacionados à Bíblia", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Obras antigas ligadas às Escrituras que ficaram fora do cânon principal de 66 livros.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        items(ExtraBiblicalData.books, key = { it.id }) { book ->
            Card(
                onClick = { onOpenBook(book) },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(book.category, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text(book.era, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(book.title, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    Text(book.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "${book.chapters.size} capítulo(s) disponível(is) para leitura e áudio offline",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Composable
private fun ExtraBiblicalBookDetailView(
    book: ExtraBiblicalBook,
    onBack: () -> Unit,
    onPlayAudio: (String, String) -> Unit
) {
    var activeChapterIndex by remember { mutableIntStateOf(0) }
    val currentChapter = book.chapters[activeChapterIndex.coerceIn(0, book.chapters.lastIndex)]

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar à lista de livros relacionados")
            }
            Text(book.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            FilledTonalButton(
                onClick = { onPlayAudio("${book.title} · ${currentChapter.title}", currentChapter.content) }
            ) {
                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Ouvir")
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 6.dp, bottom = 110.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("${book.originalTitle} · ${book.era}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Text("Status Canônico: ${book.canonicalStatus}", style = MaterialTheme.typography.bodySmall)
                        Text("Por que está fora do cânon de 66 livros: ${book.whyOutsideMainCanon}", style = MaterialTheme.typography.bodySmall)
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        Text("Conexões com a Bíblia:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        book.biblicalConnections.forEach { conn ->
                            Text("• $conn", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            if (book.chapters.size > 1) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(book.chapters.indices.toList()) { idx ->
                            FilterChip(
                                selected = idx == activeChapterIndex,
                                onClick = { activeChapterIndex = idx },
                                label = { Text("Cap. ${book.chapters[idx].number}") }
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(currentChapter.title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = currentChapter.content,
                            fontFamily = ScriptureSerifFont,
                            fontSize = 17.sp,
                            lineHeight = 28.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChristianTraditionsListContent(onOpenTradition: (ChristianTradition) -> Unit) {
    val branches = listOf(
        "Todas",
        "Raízes & Antigas",
        "Reforma Clássica",
        "Evangélicas Históricas",
        "Pentecostais & Carismáticas",
        "Linha do Tempo"
    )
    var selectedBranch by remember { mutableStateOf("Todas") }

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.HistoryEdu, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text("Panorama Histórico do Cristianismo", style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Entenda com respeito, clareza e rigor histórico as origens e crenças de 16 grandes vertentes cristãs — da Igreja Primitiva e Católica até Luteranos, Batistas, Assembleia de Deus e CCB.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(branches) { br ->
                    FilterChip(
                        selected = selectedBranch == br,
                        onClick = { selectedBranch = br },
                        label = { Text(br) }
                    )
                }
            }
        }

        if (selectedBranch == "Linha do Tempo") {
            items(ChristianTraditionsData.timeline) { ev ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                ev.year,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(ev.title, style = MaterialTheme.typography.titleSmall)
                            Spacer(Modifier.height(4.dp))
                            Text(ev.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        } else {
            val filtered = ChristianTraditionsData.traditions.filter {
                selectedBranch == "Todas" || it.branch == selectedBranch
            }
            items(filtered, key = { it.id }) { trad ->
                Card(
                    onClick = { onOpenTradition(trad) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(trad.branch, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            Text(trad.originYear, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(trad.name, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(trad.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun TraditionDetailView(
    tradition: ChristianTradition,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar às vertentes")
            }
            Text("Vertente Cristã", style = MaterialTheme.typography.titleMedium)
        }

        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 6.dp, bottom = 110.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(tradition.branch, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(4.dp))
                Text(tradition.name, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(6.dp))
                Text("Origem: ${tradition.originYear}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                Text("Figuras históricas: ${tradition.keyFigures}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(10.dp))
                Text(tradition.summary, fontFamily = ScriptureSerifFont, fontSize = 17.sp, lineHeight = 27.sp)
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Principais Crenças e Ênfases", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        tradition.coreBeliefs.forEach { belief ->
                            Text("• $belief", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Estilo de Culto e Prática", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Text(tradition.worshipAndPractice, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(6.dp))
                            Text("Relação com a Bíblia", style = MaterialTheme.typography.titleSmall)
                        }
                        Text(tradition.bibleEmphasis, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(4.dp))
                        Text("Presença atual: ${tradition.presenceNote}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
