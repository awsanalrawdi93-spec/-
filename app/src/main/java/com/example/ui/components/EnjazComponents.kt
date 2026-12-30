package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.model.EnjazRoute
import com.example.ui.theme.EnjazThemeDefaults

/**
 * Custom vector logo mark faithfully reproducing the Enjaz open book + emerald arrow + gold star SVG.
 */
@Composable
fun EnjazLogoMark(
    modifier: Modifier = Modifier,
    containerSize: Dp = 40.dp,
    iconSize: Dp = 32.dp,
    cornerRadius: Dp = 12.dp,
) {
    val bookColor = MaterialTheme.colorScheme.primary
    val emerald = EnjazThemeDefaults.semanticColors.brandEmerald
    val gold = EnjazThemeDefaults.semanticColors.brandGold

    Box(
        modifier = modifier
            .size(containerSize)
            .clip(RoundedCornerShape(cornerRadius))
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(cornerRadius)),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(iconSize)) {
            val sx = size.width / 40f
            val sy = size.height / 40f
            val strokeScale = minOf(sx, sy)

            // Open book outline
            val bookPath = Path().apply {
                moveTo(6f * sx, 12.5f * sy)
                cubicTo(6f * sx, 11.4f * sy, 6.9f * sx, 10.5f * sy, 8f * sx, 10.5f * sy)
                cubicTo(12.2f * sx, 10.5f * sy, 16.5f * sx, 12.2f * sy, 20f * sx, 15.2f * sy)
                cubicTo(23.5f * sx, 12.2f * sy, 27.8f * sx, 10.5f * sy, 32f * sx, 10.5f * sy)
                cubicTo(33.1f * sx, 10.5f * sy, 34f * sx, 11.4f * sy, 34f * sx, 12.5f * sy)
                lineTo(34f * sx, 28.5f * sy)
                cubicTo(34f * sx, 29.6f * sy, 33.1f * sx, 30.5f * sy, 32f * sx, 30.5f * sy)
                cubicTo(27.5f * sx, 30.5f * sy, 23.2f * sx, 31.8f * sy, 20f * sx, 34f * sy)
                cubicTo(16.8f * sx, 31.8f * sy, 12.5f * sx, 30.5f * sy, 8f * sx, 30.5f * sy)
                cubicTo(6.9f * sx, 30.5f * sy, 6f * sx, 29.6f * sy, 6f * sx, 28.5f * sy)
                close()
            }
            drawPath(
                path = bookPath,
                color = bookColor,
                style = Stroke(width = 2.4f * strokeScale, join = StrokeJoin.Round),
            )

            // Ascending growth arrow
            val arrowPath = Path().apply {
                moveTo(10.5f * sx, 24.5f * sy)
                lineTo(16.5f * sx, 18.5f * sy)
                lineTo(21f * sx, 22f * sy)
                lineTo(29.5f * sx, 12.5f * sy)
            }
            drawPath(
                path = arrowPath,
                color = emerald,
                style = Stroke(
                    width = 2.6f * strokeScale,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )

            val arrowHead = Path().apply {
                moveTo(25.5f * sx, 12.5f * sy)
                lineTo(29.5f * sx, 12.5f * sy)
                lineTo(29.5f * sx, 16.5f * sy)
            }
            drawPath(
                path = arrowHead,
                color = emerald,
                style = Stroke(
                    width = 2.6f * strokeScale,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )

            // Golden 4-point star
            val starPath = Path().apply {
                moveTo(20f * sx, 5f * sy)
                lineTo(21.3f * sx, 8.2f * sy)
                lineTo(24.5f * sx, 9.5f * sy)
                lineTo(21.3f * sx, 10.8f * sy)
                lineTo(20f * sx, 14f * sy)
                lineTo(18.7f * sx, 10.8f * sy)
                lineTo(15.5f * sx, 9.5f * sy)
                lineTo(18.7f * sx, 8.2f * sy)
                close()
            }
            drawPath(path = starPath, color = gold)
        }
    }
}

@Composable
fun EnjazAvatar(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    size: Dp,
    cornerRadius: Dp = 12.dp,
    modifier: Modifier = Modifier,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(imageRes)
    } else {
        null
    }

    AsyncImage(
        model = imageRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(MaterialTheme.colorScheme.surfaceContainer),
    )
}

@Composable
fun StatusBadge(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconTint: Color = contentColor,
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        contentColor = contentColor,
        shape = CircleShape,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(14.dp),
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun EnjazAppShellHeader(
    title: String,
    subtitle: String,
    roleBadgeText: String? = null,
    showNotifications: Boolean = false,
    hasUnreadNotifications: Boolean = false,
    onNotificationClick: () -> Unit = {},
    trailingContent: (@Composable () -> Unit)? = null,
) {
    val semantic = EnjazThemeDefaults.semanticColors
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    EnjazLogoMark()
                    Column {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                if (trailingContent != null) {
                    trailingContent()
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        if (roleBadgeText != null) {
                            StatusBadge(
                                text = roleBadgeText,
                                containerColor = semantic.skyContainer,
                                contentColor = semantic.onSkyContainer,
                            )
                        }
                        if (showNotifications) {
                            Box {
                                IconButton(
                                    onClick = onNotificationClick,
                                    modifier = Modifier
                                        .testTag("notifications_button")
                                        .background(
                                            MaterialTheme.colorScheme.surfaceContainerLow,
                                            CircleShape,
                                        ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Notifications,
                                        contentDescription = "الإشعارات",
                                        tint = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                                if (hasUnreadNotifications) {
                                    Box(
                                        modifier = Modifier
                                            .size(9.dp)
                                            .align(Alignment.TopEnd)
                                            .offset(x = (-9).dp, y = 9.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.error)
                                            .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
                                    )
                                }
                            }
                        }
                    }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}

@Composable
fun EnjazContextualHeader(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    trailing: (@Composable () -> Unit)? = null,
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .testTag("header_back_button")
                        .background(MaterialTheme.colorScheme.surfaceContainerLow, CircleShape),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "العودة",
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(20.dp),
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                if (trailing != null) {
                    trailing()
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}

@Composable
fun EnjazStickyBottomBar(
    content: @Composable () -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(0.dp, Color.Transparent),
        tonalElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding(),
        ) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
            ) {
                content()
            }
        }
    }
}

enum class EnjazBottomTab(
    val label: String,
    val route: EnjazRoute,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
) {
    SEARCH(
        label = "البحث",
        route = EnjazRoute.TutorSearch,
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_search_tab",
    ),
    BOOKINGS(
        label = "حجزي",
        route = EnjazRoute.MyBookings,
        selectedIcon = Icons.Filled.CalendarMonth,
        unselectedIcon = Icons.Outlined.CalendarMonth,
        testTag = "nav_bookings_tab",
    ),
    FAVORITES(
        label = "المفضلة",
        route = EnjazRoute.Favorites,
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_favorites_tab",
    ),
    WALLET(
        label = "المحفظة",
        route = EnjazRoute.PaymentWallet(isCheckoutFlow = false),
        selectedIcon = Icons.Filled.AccountBalanceWallet,
        unselectedIcon = Icons.Outlined.AccountBalanceWallet,
        testTag = "nav_wallet_tab",
    ),
}

@Composable
fun EnjazBottomNav(
    activeTab: EnjazBottomTab,
    onTabSelected: (EnjazRoute) -> Unit,
    favoritesCount: Int = 0,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        tonalElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.navigationBars),
        ) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                EnjazBottomTab.entries.forEach { tab ->
                    val selected = tab == activeTab
                    val tint = if (selected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    val pillColor = if (selected) {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                    } else {
                        Color.Transparent
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onTabSelected(tab.route) }
                            .padding(vertical = 6.dp)
                            .testTag(tab.testTag),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(pillColor)
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.label,
                                tint = tint,
                                modifier = Modifier.size(22.dp),
                            )
                            if (tab == EnjazBottomTab.FAVORITES && favoritesCount > 0 && !selected) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .align(Alignment.TopEnd)
                                        .offset(x = 3.dp, y = (-2).dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.error),
                                )
                            }
                        }
                        Text(
                            text = tab.label,
                            style = if (selected) {
                                MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                            } else {
                                MaterialTheme.typography.labelSmall
                            },
                            color = tint,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}
