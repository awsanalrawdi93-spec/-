package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.BookingItem
import com.example.model.BookingStatus
import com.example.model.BookingTab
import com.example.model.EnjazRoute
import com.example.model.UserRole
import com.example.model.formatYer
import com.example.ui.components.EnjazAppShellHeader
import com.example.ui.components.EnjazAvatar
import com.example.ui.components.EnjazBottomNav
import com.example.ui.components.EnjazBottomTab
import com.example.ui.components.StatusBadge
import com.example.ui.theme.EnjazThemeDefaults

@Composable
fun MyBookingsScreen(
    role: UserRole,
    activeTab: BookingTab,
    upcomingBookings: List<BookingItem>,
    completedBookings: List<BookingItem>,
    disputedBookings: List<BookingItem>,
    favoritesCount: Int,
    onSelectTab: (BookingTab) -> Unit,
    onConfirmCompletion: (String) -> Unit,
    onRaiseDispute: (String, String) -> Unit,
    onOpenTutorProfile: (String) -> Unit,
    onReschedule: (String) -> Unit,
    onRateSession: (String) -> Unit,
    onBottomTabSelected: (EnjazRoute) -> Unit,
) {
    val semantic = EnjazThemeDefaults.semanticColors
    var disputeTargetId by remember { mutableStateOf<String?>(null) }
    var disputeReason by remember { mutableStateOf("") }

    val displayedBookings = when (activeTab) {
        BookingTab.UPCOMING -> upcomingBookings
        BookingTab.COMPLETED -> completedBookings
        BookingTab.DISPUTED -> disputedBookings
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            EnjazAppShellHeader(
                title = "حجوزاتي والحصص",
                subtitle = "متابعة الحصص وحالة الاحتجاز المالي",
                roleBadgeText = role.badgeLabel,
            )
        },
        bottomBar = {
            EnjazBottomNav(
                activeTab = EnjazBottomTab.BOOKINGS,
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
                // Status Tabs
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf(
                            Triple(BookingTab.UPCOMING, "القادمة (${upcomingBookings.size})", "tab_upcoming"),
                            Triple(BookingTab.COMPLETED, "المكتملة (${completedBookings.size})", "tab_completed"),
                            Triple(BookingTab.DISPUTED, "ملغاة / مراجعة", "tab_disputed"),
                        ).forEach { (tab, label, tag) ->
                            val selected = activeTab == tab
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onSelectTab(tab) }
                                    .testTag(tag),
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLowest,
                                contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                shape = RoundedCornerShape(12.dp),
                                border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 6.dp),
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                    }
                }

                // Escrow Policy Reminder
                item {
                    Surface(
                        color = semantic.successContainer,
                        contentColor = semantic.onSuccessContainer,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VerifiedUser,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "بعد انتهاء الحصة، اضغط «تأكيد إتمام الحصة». تُحوَّل 90% من القيمة لمحفظة المدرس تلقائيًا بعد مرور فترة الاعتراض والشكاوى.",
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }

                if (displayedBookings.isEmpty()) {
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
                                    imageVector = Icons.Filled.VerifiedUser,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(32.dp),
                                )
                                Text(
                                    text = if (activeTab == BookingTab.DISPUTED) {
                                        "لا توجد اعتراضات أو حجوزات ملغاة"
                                    } else {
                                        "لا توجد حجوزات في هذا القسم"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                )
                                Text(
                                    text = "في حال وجود أي ملاحظة على حصة، يمكنك رفع اعتراض خلال فترة المراجعة لحماية المبلغ المدفوع.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                }

                items(displayedBookings, key = { it.id }) { booking ->
                    BookingCard(
                        booking = booking,
                        onConfirmCompletion = { onConfirmCompletion(booking.id) },
                        onRaiseDispute = {
                            disputeReason = ""
                            disputeTargetId = booking.id
                        },
                        onOpenTutorProfile = { onOpenTutorProfile(booking.tutorId) },
                        onReschedule = { onReschedule(booking.tutorId) },
                        onRateSession = { onRateSession(booking.id) },
                    )
                }

                item { Spacer(modifier = Modifier.height(8.dp)) }
            }
        }
    }

    if (disputeTargetId != null) {
        AlertDialog(
            onDismissRequest = { disputeTargetId = null },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Report,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                )
            },
            title = {
                Text(text = "رفع اعتراض على الحصة", style = MaterialTheme.typography.titleLarge)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "سيتم تجميد تحويل المبلغ إلى المدرس ومراجعة الاعتراض من قِبل فريق إنجاز لحماية حقوقك.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    OutlinedTextField(
                        value = disputeReason,
                        onValueChange = { disputeReason = it },
                        placeholder = { Text("اذكر سبب الاعتراض بإيجاز...") },
                        minLines = 3,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        disputeTargetId?.let { onRaiseDispute(it, disputeReason) }
                        disputeTargetId = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                    shape = RoundedCornerShape(10.dp),
                ) {
                    Text("إرسال الاعتراض")
                }
            },
            dismissButton = {
                TextButton(onClick = { disputeTargetId = null }) {
                    Text("إلغاء")
                }
            },
        )
    }
}

@Composable
private fun BookingCard(
    booking: BookingItem,
    onConfirmCompletion: () -> Unit,
    onRaiseDispute: () -> Unit,
    onOpenTutorProfile: () -> Unit,
    onReschedule: () -> Unit,
    onRateSession: () -> Unit,
) {
    val semantic = EnjazThemeDefaults.semanticColors

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("booking_card_${booking.id}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    EnjazAvatar(
                        imageRes = booking.tutorAvatarRes,
                        contentDescription = "صورة ${booking.tutorName}",
                        size = 48.dp,
                        cornerRadius = 10.dp,
                    )
                    Column {
                        Text(
                            text = booking.tutorName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = booking.subjectAndMode,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                when (booking.status) {
                    BookingStatus.AWAITING_CONFIRMATION -> StatusBadge(
                        text = "بانتظار التأكيد",
                        containerColor = semantic.goldContainer,
                        contentColor = semantic.onGoldContainer,
                    )
                    BookingStatus.CONFIRMED -> StatusBadge(
                        text = "مؤكدة",
                        containerColor = semantic.successContainer,
                        contentColor = semantic.onSuccessContainer,
                    )
                    BookingStatus.COMPLETED -> StatusBadge(
                        text = "مكتملة",
                        containerColor = semantic.successContainer,
                        contentColor = semantic.onSuccessContainer,
                    )
                    BookingStatus.DISPUTED -> StatusBadge(
                        text = "قيد المراجعة",
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }

            when (booking.status) {
                BookingStatus.AWAITING_CONFIRMATION, BookingStatus.CONFIRMED -> {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                    ) {
                        MetricCell(
                            label = "الموعد",
                            value = booking.scheduleLabel,
                            modifier = Modifier.weight(1f),
                        )
                        MetricCell(
                            label = "المدة",
                            value = "${booking.durationMinutes} دقيقة",
                            modifier = Modifier.weight(1f),
                        )
                        MetricCell(
                            label = "قيد الاحتجاز",
                            value = formatYer(booking.amountYer),
                            valueColor = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    if (booking.status == BookingStatus.AWAITING_CONFIRMATION) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Button(
                                onClick = onConfirmCompletion,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("confirm_completion_${booking.id}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary,
                                ),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = "تأكيد الإتمام",
                                        style = MaterialTheme.typography.labelLarge,
                                        maxLines = 1,
                                    )
                                }
                            }
                            Button(
                                onClick = onRaiseDispute,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("raise_dispute_${booking.id}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                                ),
                                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Report,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = "رفع اعتراض",
                                        style = MaterialTheme.typography.labelLarge,
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Button(
                                onClick = onOpenTutorProfile,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                ),
                                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                            ) {
                                Text("تفاصيل المدرس", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onReschedule,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            ) {
                                Text("تعديل الموعد", maxLines = 1)
                            }
                        }
                    }
                }

                BookingStatus.COMPLETED -> {
                    Text(
                        text = "تم تحويل ${formatYer(booking.tutorShareYer)} (90%) لمحفظة المدرس بعد انتهاء فترة الاعتراض.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(
                        onClick = onRateSession,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("rate_session_${booking.id}"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = if (booking.isRated) semantic.brandGold else MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = if (booking.isRated) "تم التقييم (${booking.userRating ?: 5} / 5)" else "تقييم الحصة",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }
                }

                BookingStatus.DISPUTED -> {
                    Text(
                        text = booking.disputeReason ?: "تم تجميد المبلغ لحين انتهاء مراجعة فريق الدعم.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
        }
    }
}
