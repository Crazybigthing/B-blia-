package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.bible.DownloadProgress
import com.example.data.local.BibleVersionEntity
import com.example.data.prefs.UserPreferences
import com.example.ui.theme.PastelThemeId
import com.example.ui.theme.ScriptureSerifFont

@Composable
fun VersionsAndThemesScreen(
    selectedTabIsThemes: Boolean,
    onSelectTabThemes: (Boolean) -> Unit,
    preferences: UserPreferences,
    versions: List<BibleVersionEntity>,
    downloadProgress: DownloadProgress?,
    downloadMessage: String?,
    onSelectVersion: (BibleVersionEntity) -> Unit,
    onDownloadVersion: (BibleVersionEntity) -> Unit,
    onRemoveVersion: (BibleVersionEntity) -> Unit,
    onDismissDownloadMessage: () -> Unit,
    onSelectTheme: (PastelThemeId) -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onTtsSpeedChange: (Float) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text("Versões & 12 Temas", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Baixe traduções para uso 100% offline e personalize sua paleta pastel.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = !selectedTabIsThemes,
                    onClick = { onSelectTabThemes(false) },
                    label = { Text("Versões & Traduções") },
                    modifier = Modifier.testTag("tab_versions")
                )
                FilterChip(
                    selected = selectedTabIsThemes,
                    onClick = { onSelectTabThemes(true) },
                    label = { Text("12 Temas Pastel") },
                    modifier = Modifier.testTag("tab_themes")
                )
            }
        }

        if (!selectedTabIsThemes) {
            VersionsAndAudioSettingsContent(
                preferences = preferences,
                versions = versions,
                downloadProgress = downloadProgress,
                downloadMessage = downloadMessage,
                onSelectVersion = onSelectVersion,
                onDownloadVersion = onDownloadVersion,
                onRemoveVersion = onRemoveVersion,
                onDismissDownloadMessage = onDismissDownloadMessage,
                onFontSizeChange = onFontSizeChange,
                onTtsSpeedChange = onTtsSpeedChange
            )
        } else {
            ThemesGalleryContent(
                selectedTheme = preferences.themeId,
                onSelectTheme = onSelectTheme
            )
        }
    }
}

@Composable
private fun VersionsAndAudioSettingsContent(
    preferences: UserPreferences,
    versions: List<BibleVersionEntity>,
    downloadProgress: DownloadProgress?,
    downloadMessage: String?,
    onSelectVersion: (BibleVersionEntity) -> Unit,
    onDownloadVersion: (BibleVersionEntity) -> Unit,
    onRemoveVersion: (BibleVersionEntity) -> Unit,
    onDismissDownloadMessage: () -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onTtsSpeedChange: (Float) -> Unit
) {
    val uriHandler = LocalUriHandler.current
    val privacyPolicyUrl = stringResource(id = R.string.privacy_policy_url)
    var showOfflinePrivacyDialog by remember { mutableStateOf(false) }

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.OfflinePin, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "A internet é usada apenas aqui quando você quiser baixar versões completas (31.102 versículos). Todo o restante do app funciona 100% offline.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        if (downloadMessage != null) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(downloadMessage, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                        TextButton(onClick = onDismissDownloadMessage) {
                            Text("OK")
                        }
                    }
                }
            }
        }

        items(versions, key = { it.versionCode }) { version ->
            val isActive = version.versionCode == preferences.activeVersionCode
            val isDownloadingThis = downloadProgress?.versionCode == version.versionCode

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isActive) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.surfaceContainerLowest
                ),
                border = BorderStroke(
                    width = if (isActive) 1.5.dp else 1.dp,
                    color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(version.versionCode, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                                ) {
                                    Text(
                                        version.language,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Text(version.name, style = MaterialTheme.typography.titleSmall)
                        }

                        if (isActive) {
                            Icon(
                                Icons.Filled.CheckCircle,
                                contentDescription = "Versão ativa",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Spacer(Modifier.height(6.dp))
                    Text(version.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = when {
                            version.isFullTextDownloaded -> "Completa offline (${version.verseCount} versículos salvos no aparelho)"
                            version.isBuiltIn -> "Pacote essencial offline (${version.verseCount} versículos) · Baixe para ter todos os 31.102"
                            else -> "Disponível para download (31.102 versículos)"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (version.isFullTextDownloaded) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (isDownloadingThis && downloadProgress != null) {
                        Spacer(Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { downloadProgress.progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(downloadProgress.statusText, style = MaterialTheme.typography.labelSmall)
                    } else {
                        Spacer(Modifier.height(12.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (version.isDownloaded && !isActive) {
                                FilledTonalButton(
                                    onClick = { onSelectVersion(version) },
                                    modifier = Modifier.testTag("select_version_${version.versionCode}")
                                ) {
                                    Text("Usar esta versão")
                                }
                            }
                            if (!version.isFullTextDownloaded) {
                                Button(
                                    onClick = { onDownloadVersion(version) },
                                    enabled = downloadProgress == null,
                                    modifier = Modifier.testTag("download_version_${version.versionCode}")
                                ) {
                                    Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (version.isBuiltIn) "Baixar Completa" else "Baixar Offline")
                                }
                            } else {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.secondaryContainer
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Filled.CloudDone, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Offline Completo", style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                                Spacer(Modifier.weight(1f))
                                IconButton(onClick = { onRemoveVersion(version) }) {
                                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Remover tradução baixada")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Reading & Audio Preferences Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Leitura e Áudio Offline", style = MaterialTheme.typography.titleMedium)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Tamanho da letra", style = MaterialTheme.typography.bodyMedium)
                        Text("${preferences.scriptureFontSizeSp.toInt()} sp", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Slider(
                        value = preferences.scriptureFontSizeSp,
                        onValueChange = onFontSizeChange,
                        valueRange = 14f..26f,
                        steps = 5
                    )
                    Text(
                        text = "“No princípio criou Deus os céus e a terra.”",
                        fontFamily = ScriptureSerifFont,
                        fontSize = preferences.scriptureFontSizeSp.sp,
                        lineHeight = (preferences.scriptureFontSizeSp * 1.45f).sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Velocidade do áudio (TTS)", style = MaterialTheme.typography.bodyMedium)
                        Text("${"%.2f".format(preferences.ttsSpeed)}×", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Slider(
                        value = preferences.ttsSpeed,
                        onValueChange = onTtsSpeedChange,
                        valueRange = 0.75f..1.5f,
                        steps = 2
                    )
                }
            }
        }

        // Google Play Console Privacy Policy Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.testTag("privacy_policy_card")
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.PrivacyTip,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = stringResource(id = R.string.privacy_policy_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Text(
                        text = "A Melhor Bíblia funciona 100% offline e não coleta, vende ou compartilha dados pessoais. A internet é usada apenas sob demanda para baixar traduções públicas da Bíblia.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { runCatching { uriHandler.openUri(privacyPolicyUrl) } },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("privacy_policy_web_link_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(id = R.string.privacy_policy_open_web))
                    }
                    OutlinedButton(
                        onClick = { showOfflinePrivacyDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("privacy_policy_offline_button")
                    ) {
                        Text(stringResource(id = R.string.privacy_policy_read_offline))
                    }
                }
            }
        }
    }

    if (showOfflinePrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showOfflinePrivacyDialog = false },
            title = { Text(stringResource(id = R.string.privacy_policy_title)) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Aplicativo: A Melhor Bíblia\nConformidade: Google Play Console e LGPD (Lei nº 13.709/2018)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "1. Coleta de Dados: Não coletamos, armazenamos em servidores externos, vendemos ou compartilhamos nenhum dado pessoal. Não há cadastro, login, rastreamento ou anúncios.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "2. Armazenamento Local: Seus favoritos, planos de leitura, progresso dos 70 quizzes, histórico de provas semanais, tema escolhido e traduções baixadas ficam salvos apenas no armazenamento interno do seu dispositivo.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "3. Uso de Internet: As permissões de rede são usadas somente quando você escolhe baixar versões adicionais da Bíblia. Todo o restante do aplicativo opera 100% offline.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "4. Áudio Offline: A leitura em voz alta usa o motor nativo Text-to-Speech do próprio Android sem envio de áudio para a nuvem.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "5. Link oficial configurado:\n$privacyPolicyUrl",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { runCatching { uriHandler.openUri(privacyPolicyUrl) } }) {
                    Text("Abrir no navegador")
                }
            },
            dismissButton = {
                TextButton(onClick = { showOfflinePrivacyDialog = false }) {
                    Text("Fechar")
                }
            }
        )
    }
}

@Composable
private fun ThemesGalleryContent(
    selectedTheme: PastelThemeId,
    onSelectTheme: (PastelThemeId) -> Unit
) {
    val rows = PastelThemeId.entries.chunked(2)

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Escolha entre 12 temas pastel aconchegantes (incluindo Vigília Noturna para leitura à noite).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(rows) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { theme ->
                    val isSelected = theme == selectedTheme
                    Card(
                        onClick = { onSelectTheme(theme) },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = theme.swatchBackground),
                        border = BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) theme.swatchPrimary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("theme_card_${theme.id}")
                    ) {
                        val textColor = if (theme.isDark) {
                            androidx.compose.ui.graphics.Color(0xFFEDE6DC)
                        } else {
                            androidx.compose.ui.graphics.Color(0xFF28221D)
                        }
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(theme.swatchPrimary)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(theme.swatchSecondary)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(theme.swatchBackground)
                                            .border(1.dp, theme.swatchPrimary.copy(alpha = 0.5f), CircleShape)
                                    )
                                }
                                if (isSelected) {
                                    Icon(
                                        Icons.Filled.CheckCircle,
                                        contentDescription = "Tema selecionado",
                                        tint = theme.swatchPrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = theme.displayName,
                                style = MaterialTheme.typography.titleSmall,
                                color = textColor
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = theme.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = textColor.copy(alpha = 0.72f),
                                minLines = 2
                            )
                        }
                    }
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
