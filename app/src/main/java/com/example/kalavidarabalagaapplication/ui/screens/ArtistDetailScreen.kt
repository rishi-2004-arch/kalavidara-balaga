package com.example.kalavidarabalagaapplication.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalavidarabalagaapplication.data.Artist
import com.example.kalavidarabalagaapplication.data.SampleData
import com.example.kalavidarabalagaapplication.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtistDetailScreen(artistId: Int, onBackClick: () -> Unit) {
    val artist = SampleData.artists.find { it.id == artistId } ?: return
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val artFormEmoji = getArtFormEmoji(artist.artForm)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${artist.contactNumber}")
                    }
                    context.startActivity(intent)
                },
                containerColor = SaffronPrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Filled.Call, contentDescription = "Call")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Contact Troupe", fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Hero Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(SaffronDark, SaffronPrimary, MaroonSecondary)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top = 40.dp, start = 20.dp, end = 20.dp)
                ) {
                    // Large emoji avatar
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = artFormEmoji, fontSize = 40.sp)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = artist.troupeName,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            shadow = Shadow(Color.Black.copy(0.3f), Offset(1f, 2f), 4f)
                        ),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = artist.artForm,
                        style = MaterialTheme.typography.titleMedium,
                        color = GoldLight,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    // Rating & Location row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Star, null, Modifier.size(18.dp), tint = StarFilled)
                            Spacer(Modifier.width(4.dp))
                            Text(
                                "${artist.rating} (${artist.performanceCount} shows)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(0.9f)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocationOn, null, Modifier.size(18.dp), tint = Color.White.copy(0.8f))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                artist.district,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(0.9f)
                            )
                        }
                    }
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .offset(y = (-20).dp)
            ) {
                // Quick Info Cards Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickInfoCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Group,
                        value = "${artist.memberCount}",
                        label = "Members"
                    )
                    QuickInfoCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.WorkHistory,
                        value = artist.experience,
                        label = "Experience"
                    )
                    QuickInfoCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.CurrencyRupee,
                        value = artist.priceRange.take(10),
                        label = "Price Range"
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // About Section
                SectionCard(title = "📜 About the Troupe") {
                    Text(
                        text = artist.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                        lineHeight = 22.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Lead Artist & Contact
                SectionCard(title = "👤 Lead Artist & Contact") {
                    DetailRow(Icons.Outlined.Person, "Lead Artist", artist.leadArtist)
                    DetailRow(Icons.Outlined.Phone, "Contact", artist.contactNumber)
                    DetailRow(Icons.Outlined.Language, "Languages", artist.languages.joinToString(", "))
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Instruments & Equipment
                SectionCard(title = "🥁 Instruments & Equipment") {
                    artist.instruments.forEach { instrument ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 3.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(SaffronPrimary, CircleShape)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = instrument,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    if (artist.hasOwnSoundSystem) {
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            color = ForestGreen.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🔊", fontSize = 16.sp)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Has own sound system",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ForestGreen,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Service Area
                SectionCard(title = "📍 Service Area") {
                    Text(
                        text = artist.serviceArea,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(0.8f)
                    )
                    if (artist.availableForTravel) {
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            color = TealAccent.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("✈️", fontSize = 16.sp)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Available for travel outside service area",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TealAccent,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Video Links
                if (artist.videoLinks.isNotEmpty()) {
                    SectionCard(title = "🎥 Performance Videos") {
                        artist.videoLinks.forEachIndexed { index, link ->
                            Surface(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                                    context.startActivity(intent)
                                },
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(0.5f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Filled.PlayCircle,
                                        null,
                                        tint = SaffronPrimary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Text(
                                        "Performance Video ${index + 1}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Spacer(Modifier.weight(1f))
                                    Icon(
                                        Icons.Filled.OpenInNew,
                                        null,
                                        modifier = Modifier.size(18.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                // Bottom spacing for FAB
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun QuickInfoCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    value: String,
    label: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon, null,
                modifier = Modifier.size(22.dp),
                tint = SaffronPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                value,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun DetailRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon, null,
            modifier = Modifier.size(20.dp),
            tint = SaffronPrimary
        )
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

private fun getArtFormEmoji(artForm: String): String {
    return when {
        artForm.contains("Dollu", ignoreCase = true) -> "🥁"
        artForm.contains("Pooja", ignoreCase = true) -> "🙏"
        artForm.contains("Goravara", ignoreCase = true) -> "🎵"
        artForm.contains("Yaksha", ignoreCase = true) -> "🎭"
        artForm.contains("Veeragase", ignoreCase = true) -> "⚔️"
        artForm.contains("Suggi", ignoreCase = true) -> "🌾"
        artForm.contains("Kamsale", ignoreCase = true) -> "🔔"
        artForm.contains("Pata", ignoreCase = true) -> "🏴"
        artForm.contains("Janapada", ignoreCase = true) -> "🎶"
        artForm.contains("Somana", ignoreCase = true) -> "🎪"
        else -> "🎨"
    }
}
