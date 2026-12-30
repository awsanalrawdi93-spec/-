package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.model.EnjazRoute
import com.example.model.PaymentMethod
import com.example.model.Tutor
import com.example.model.UserRole
import com.example.model.WalletTransaction
import com.example.model.formatYer
import com.example.ui.components.EnjazAppShellHeader
import com.example.ui.components.EnjazBottomNav
import com.example.ui.components.EnjazBottomTab
import com.example.ui.components.EnjazContextualHeader
import com.example.ui.components.EnjazStickyBottomBar
import com.example.ui.components.StatusBadge
import com.example.ui.theme.EnjazThemeDefaults

@Composable
fun PaymentWalletScreen(
    isCheckoutFlow: Boolean,
    role: UserRole,
    tutor: Tutor,
    sessionCount: Int,
    totalAmountYer: Int,
    platformFeeYer: Int,
    tutorShareYer: Int,
    walletBalanceYer: Int,
    escrowHeldTotalYer: Int,
    selectedMethod: PaymentMethod,
    transactions: List<WalletTransaction>,
    favoritesCount: Int,
    showSuccessDialog: Boolean,
    lastPaidAmountYer: Int,
    onBack: () -> Unit,
    onSelectMethod: (PaymentMethod) -> Unit,
    onConfirmPayment: () -> Unit,
    onDismissSuccessGoHome: () -> Unit,
    onDismissSuccessGoBookings: () -> Unit,
    onBottomTabSelected: (EnjazRoute) -> Unit,
) {
    if (isCheckoutFlow) {
        BackHandler(onBack = onBack)
    }

    val semantic = EnjazThemeDefaults.semanticColors

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            if (isCheckoutFlow) {
                EnjazContextualHeader(
                    title = "الدفع والمحفظة",
                    subtitle = "الخطوة 2 من 2 • الدفع الآمن",
                    onBack = onBack,
                    trailing = {
                        StatusBadge(
                            text = "دفع آمن",
                            containerColor = semantic.successContainer,
                            contentColor = semantic.onSuccessContainer,
                            icon = Icons.Filled.VerifiedUser,
                        )
                    },
                )
            } else {
                EnjazAppShellHeader(
                    title = "المحفظة والاحتجاز المالي",
                    subtitle = "متابعة المبالغ المحتجزة والتحويلات",
                    roleBadgeText = role.badgeLabel,
                )
            }
        },
        bottomBar = {
            if (isCheckoutFlow) {
                EnjazStickyBottomBar {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Button(
                            onClick = onConfirmPayment,
                            modifier = Modifier
                                .widthIn(max = 600.dp)
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("confirm_pay_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = semantic.success,
                                contentColor = semantic.onSuccess,
                            ),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.VerifiedUser,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = "تأكيد الدفع الآمن (${formatYer(totalAmountYer)})",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                )
                            }
                        }
                    }
                }
            } else {
                EnjazBottomNav(
                    activeTab = EnjazBottomTab.WALLET,
                    onTabSelected = onBottomTabSelected,
                    favoritesCount = favoritesCount,
                )
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Escrow Protection Banner
                Surface(
                    color = semantic.successContainer,
                    contentColor = semantic.onSuccessContainer,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Shield,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(24.dp),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "ضمان الاحتجاز الآمن للمبلغ",
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                text = "يتم تحويل المبلغ كاملًا إلى المنصة عند الدفع المبدئي، ويُحتفظ به حتى تأكيد إتمام الحصة ومرور فترة الاعتراض، ثم يُحوّل 90% إلى محفظة المدرس.",
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }

                if (isCheckoutFlow) {
                    // Payment Breakdown Card
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "تفاصيل المبلغ (بالريال اليمني)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = if (sessionCount == 1) "حصة واحدة" else "$sessionCount حصص",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Text(
                                text = tutor.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "المبلغ المدفوع للمنصة",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    text = formatYer(totalAmountYer),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = "عمولة المنصة (10%)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    text = formatYer(platformFeeYer),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = "مستحق المدرس بعد التأكيد (90%)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = semantic.success,
                                )
                                Text(
                                    text = formatYer(tutorShareYer),
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = semantic.success,
                                )
                            }
                        }
                    }
                } else {
                    // Wallet Summary Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = "الرصيد المتاح",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                                )
                                Text(
                                    text = formatYer(walletBalanceYer),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                )
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.weight(1f),
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = "مبالغ قيد الاحتجاز",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    text = formatYer(escrowHeldTotalYer),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                }

                // Payment Methods
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (isCheckoutFlow) "اختر محفظتك (نموذج قابل للتطوير)" else "طرق الدفع المرتبطة",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    PaymentMethodOptionCard(
                        title = "محفظة إلكترونية",
                        subtitle = "الدفع الآمن عبر المحافظ المعتمدة",
                        icon = Icons.Filled.Smartphone,
                        iconContainer = semantic.skyContainer,
                        iconTint = semantic.onSkyContainer,
                        selected = selectedMethod == PaymentMethod.E_WALLET,
                        onClick = { onSelectMethod(PaymentMethod.E_WALLET) },
                        testTag = "payment_method_ewallet",
                    )
                    PaymentMethodOptionCard(
                        title = "محفظة إنجاز",
                        subtitle = "الرصيد المتاح: ${formatYer(walletBalanceYer)}",
                        icon = Icons.Filled.AccountBalanceWallet,
                        iconContainer = MaterialTheme.colorScheme.surfaceContainer,
                        iconTint = MaterialTheme.colorScheme.onSurface,
                        selected = selectedMethod == PaymentMethod.ENJAZ_WALLET,
                        onClick = { onSelectMethod(PaymentMethod.ENJAZ_WALLET) },
                        testTag = "payment_method_enjaz_wallet",
                    )
                }

                // Escrow Timeline
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "مراحل تحويل المبلغ",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        EscrowStepRow(
                            step = "1",
                            text = "دفع كامل المبلغ (${formatYer(if (isCheckoutFlow) totalAmountYer else 5000)}) للمنصة عند الحجز.",
                            badgeColor = semantic.skyContainer,
                            badgeTextColor = semantic.onSkyContainer,
                        )
                        EscrowStepRow(
                            step = "2",
                            text = "الاحتفاظ بالمبلغ (قيد الاحتجاز) حتى تأكيد اكتمال الحصة.",
                            badgeColor = MaterialTheme.colorScheme.secondaryContainer,
                            badgeTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                        EscrowStepRow(
                            step = "3",
                            text = "تحويل 90% (${formatYer(if (isCheckoutFlow) tutorShareYer else 4500)}) إلى محفظة المدرس تلقائيًا.",
                            badgeColor = semantic.successContainer,
                            badgeTextColor = semantic.onSuccessContainer,
                        )
                    }
                }

                // Transactions ledger (shown in Wallet tab)
                if (!isCheckoutFlow) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "سجل العمليات المالية",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            transactions.forEachIndexed { index, tx ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(
                                                if (tx.isEscrowHold) semantic.goldContainer
                                                else semantic.successContainer,
                                            ),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = if (tx.isEscrowHold) Icons.Filled.Lock else Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            tint = if (tx.isEscrowHold) semantic.onGoldContainer else semantic.onSuccessContainer,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = tx.title,
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                        Text(
                                            text = tx.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    Text(
                                        text = formatYer(tx.amountYer),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = if (tx.isEscrowHold) semantic.gold else semantic.success,
                                    )
                                }
                                if (index != transactions.lastIndex) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    if (showSuccessDialog) {
        val share = lastPaidAmountYer - (lastPaidAmountYer * 0.10).toInt()
        Dialog(onDismissRequest = onDismissSuccessGoBookings) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(semantic.successContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = semantic.onSuccessContainer,
                            modifier = Modifier.size(32.dp),
                        )
                    }
                    Text(
                        text = "تم الدفع بنجاح — قيد الاحتجاز",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = "المبلغ (${formatYer(lastPaidAmountYer)}) محفوظ الآن لدى المنصة، وسيُحوّل مستحق المدرس (${formatYer(share)}) بعد تأكيد اكتمال الحصة.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    Button(
                        onClick = onDismissSuccessGoBookings,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("payment_success_go_bookings"),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Text("عرض حجوزاتي")
                    }
                    OutlinedButton(
                        onClick = onDismissSuccessGoHome,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Text("العودة للرئيسية")
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentMethodOptionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconContainer: Color,
    iconTint: Color,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            RadioButton(
                selected = selected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary),
            )
        }
    }
}

@Composable
private fun EscrowStepRow(
    step: String,
    text: String,
    badgeColor: Color,
    badgeTextColor: Color,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(badgeColor),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = step,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = badgeTextColor,
            )
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
    }
}
