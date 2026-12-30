package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.EnjazRoute
import com.example.model.Tutor
import com.example.model.UserRole
import com.example.ui.components.EnjazAppShellHeader
import com.example.ui.components.EnjazBottomNav
import com.example.ui.components.EnjazBottomTab

@Composable
fun FavoritesScreen(
    role: UserRole,
    favoriteTutors: List<Tutor>,
    onOpenTutorProfile: (String) -> Unit,
    onBookTutor: (String) -> Unit,
    onExploreTutors: () -> Unit,
    onBottomTabSelected: (EnjazRoute) -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            EnjazAppShellHeader(
                title = "المدرسون المفضّلون",
                subtitle = "وصول سريع للمدرسين الذين حفظتهم",
                roleBadgeText = role.badgeLabel,
            )
        },
        bottomBar = {
            EnjazBottomNav(
                activeTab = EnjazBottomTab.FAVORITES,
                onTabSelected = onBottomTabSelected,
                favoritesCount = favoriteTutors.size,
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
                if (favoriteTutors.isEmpty()) {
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
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.FavoriteBorder,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(36.dp),
                                )
                                Text(
                                    text = "قائمة المفضلة فارغة",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "اضغط على أيقونة القلب في ملف المدرس لحفظه هنا للعودة إليه بسهولة.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Button(
                                    onClick = onExploreTutors,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.height(48.dp),
                                ) {
                                    Text("تصفح المدرسين")
                                }
                            }
                        }
                    }
                } else {
                    items(favoriteTutors, key = { it.id }) { tutor ->
                        TutorSearchCard(
                            tutor = tutor,
                            onViewProfile = { onOpenTutorProfile(tutor.id) },
                            onBookNow = { onBookTutor(tutor.id) },
                        )
                    }
                }
            }
        }
    }
}
