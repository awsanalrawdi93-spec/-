package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.EnjazRoute
import com.example.model.SessionMode
import com.example.model.SpecialNeedsSpecialty
import com.example.model.Tutor
import com.example.ui.components.EnjazAppShellHeader
import com.example.ui.components.EnjazBottomNav
import com.example.ui.components.EnjazBottomTab
import com.example.ui.theme.EnjazThemeDefaults

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpecialNeedsScreen(
    mode: SessionMode,
    selectedSpecialty: SpecialNeedsSpecialty,
    tutors: List<Tutor>,
    favoritesCount: Int,
    onBack: () -> Unit,
    onSelectMode: (SessionMode) -> Unit,
    onSelectSpecialty: (SpecialNeedsSpecialty) -> Unit,
    onOpenTutorProfile: (String) -> Unit,
    onBookTutor: (String) -> Unit,
    onBottomTabSelected: (EnjazRoute) -> Unit,
) {
    BackHandler(onBack = onBack)
    val semantic = EnjazThemeDefaults.semanticColors

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            EnjazAppShellHeader(
                title = "إنجاز",
                subtitle = "قسم الاحتياجات الخاصة • صنعاء",
                trailingContent = {
                    Surface(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onBack)
                            .testTag("special_needs_all_tutors_button"),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        shape = CircleShape,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = "كل المدرسين",
                                style = MaterialTheme.typography.labelSmall,
                            )
                        }
                    }
                },
            )
        },
        bottomBar = {
            EnjazBottomNav(
                activeTab = EnjazBottomTab.SEARCH,
                onTabSelected = onBottomTabSelected,
                favoritesCount = favoritesCount,
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Disclaimer Banner
                item {
                    Surface(
                        color = semantic.skyContainer,
                        contentColor = semantic.onSkyContainer,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AccessibilityNew,
                                contentDescription = null,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(22.dp),
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "دعم تعليمي وتربوي مخصص",
                                    style = MaterialTheme.typography.labelLarge,
                                )
                                Text(
                                    text = "توفّر المنصة مدرسين مؤهلين لدعم التعلم الفردي وتطوير المهارات، ولا تقدّم المنصة تشخيصًا أو علاجًا طبيًا. تبقى بيانات الطالب محمية بخصوصية تامة.",
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        }
                    }
                }

                // Mode Toggle
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ModeToggleButton(
                            label = "حضوري في صنعاء",
                            icon = Icons.Filled.HomeWork,
                            selected = mode == SessionMode.IN_PERSON,
                            onClick = { onSelectMode(SessionMode.IN_PERSON) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("special_mode_in_person"),
                        )
                        ModeToggleButton(
                            label = "عبر الإنترنت",
                            icon = Icons.Filled.Videocam,
                            selected = mode == SessionMode.ONLINE,
                            onClick = { onSelectMode(SessionMode.ONLINE) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("special_mode_online"),
                        )
                    }
                }

                // Specialty Filter Chips
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "اختر مجال الدعم",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            SpecialNeedsSpecialty.entries.forEach { specialty ->
                                val selected = selectedSpecialty == specialty
                                Surface(
                                    modifier = Modifier
                                        .heightIn(min = 40.dp)
                                        .clip(CircleShape)
                                        .clickable { onSelectSpecialty(specialty) }
                                        .testTag("special_chip_${specialty.name.lowercase()}"),
                                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLowest,
                                    contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    shape = CircleShape,
                                    border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                    ) {
                                        Text(
                                            text = specialty.label,
                                            style = MaterialTheme.typography.labelMedium,
                                            maxLines = 1,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Count header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "متاح ${tutors.size} مدرسين متخصصين (نموذج)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = "صنعاء",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                if (tutors.isEmpty()) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AccessibilityNew,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(32.dp),
                                )
                                Text(
                                    text = "لا يوجد متخصصون في هذا التصنيف حاليًا",
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.Center,
                                )
                                Text(
                                    text = "اختر «الكل» لعرض جميع المدرسين المؤهلين للاحتياجات الخاصة.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                }

                items(tutors, key = { it.id }) { tutor ->
                    TutorSearchCard(
                        tutor = tutor,
                        onViewProfile = { onOpenTutorProfile(tutor.id) },
                        onBookNow = { onBookTutor(tutor.id) },
                        primaryButtonLabel = "احجز جلسة",
                        isSpecialNeedsView = true,
                    )
                }

                item { Spacer(modifier = Modifier.height(8.dp)) }
            }
        }
    }
}

@Composable
private fun ModeToggleButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLowest,
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
        shape = RoundedCornerShape(12.dp),
        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        ) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(text = label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}
