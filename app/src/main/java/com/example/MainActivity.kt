package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.EnjazSeedData
import com.example.model.EnjazRoute
import com.example.ui.EnjazViewModel
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.MyBookingsScreen
import com.example.ui.screens.PaymentWalletScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.SessionBookingScreen
import com.example.ui.screens.SessionRatingScreen
import com.example.ui.screens.SpecialNeedsScreen
import com.example.ui.screens.TutorProfileScreen
import com.example.ui.screens.TutorSearchScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.EnjazTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnjazTheme {
                EnjazApp()
            }
        }
    }
}

@Composable
fun EnjazApp(
    viewModel: EnjazViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.snackbarMessage) {
        val message = state.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearMessage()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = state.currentRoute,
            transitionSpec = {
                fadeIn(animationSpec = tween(200)) togetherWith fadeOut(animationSpec = tween(150))
            },
            label = "enjaz_route_transition",
        ) { route ->
            when (route) {
                is EnjazRoute.Welcome -> WelcomeScreen(
                    selectedRole = state.userProfile.role,
                    onSelectRole = viewModel::selectRole,
                    onCreateAccount = { viewModel.navigateTo(EnjazRoute.Register) },
                    onSignIn = { viewModel.navigateTo(EnjazRoute.Register) },
                    onBrowseTutors = { viewModel.navigateRootTab(EnjazRoute.TutorSearch) },
                )

                is EnjazRoute.Register -> RegisterScreen(
                    initialProfile = state.userProfile,
                    onBack = { viewModel.navigateBack() },
                    onSubmit = viewModel::completeRegistration,
                    onResendOtp = { viewModel.showMessage("تم إعادة إرسال رمز التحقق التجريبي (4829).") },
                )

                is EnjazRoute.TutorSearch -> TutorSearchScreen(
                    role = state.userProfile.role,
                    tutors = state.filteredTutors,
                    searchQuery = state.searchQuery,
                    activeFilter = state.activeFilter,
                    advancedFiltersExpanded = state.advancedFiltersExpanded,
                    selectedStage = state.selectedStage,
                    selectedPriceRange = state.selectedPriceRange,
                    favoritesCount = state.favoriteTutorIds.size,
                    hasUnreadNotifications = state.hasUnreadNotifications,
                    onSearchQueryChange = viewModel::updateSearchQuery,
                    onFilterSelected = viewModel::selectFilter,
                    onToggleAdvancedFilters = viewModel::toggleAdvancedFilters,
                    onStageSelected = viewModel::selectStage,
                    onPriceRangeSelected = viewModel::selectPriceRange,
                    onOpenSpecialNeeds = { viewModel.navigateTo(EnjazRoute.SpecialNeeds) },
                    onOpenTutorProfile = { tutorId -> viewModel.navigateTo(EnjazRoute.TutorProfile(tutorId)) },
                    onBookTutor = viewModel::startBookingForTutor,
                    onNotificationClick = viewModel::openNotifications,
                    onBottomTabSelected = viewModel::navigateRootTab,
                )

                is EnjazRoute.SpecialNeeds -> SpecialNeedsScreen(
                    mode = state.specialNeedsMode,
                    selectedSpecialty = state.specialNeedsSpecialty,
                    tutors = state.specialNeedsTutors,
                    favoritesCount = state.favoriteTutorIds.size,
                    onBack = { viewModel.navigateBack() },
                    onSelectMode = viewModel::selectSpecialNeedsMode,
                    onSelectSpecialty = viewModel::selectSpecialNeedsSpecialty,
                    onOpenTutorProfile = { tutorId -> viewModel.navigateTo(EnjazRoute.TutorProfile(tutorId)) },
                    onBookTutor = viewModel::startBookingForTutor,
                    onBottomTabSelected = viewModel::navigateRootTab,
                )

                is EnjazRoute.TutorProfile -> {
                    val tutor = state.tutorById(route.tutorId)
                    TutorProfileScreen(
                        tutor = tutor,
                        isFavorite = state.favoriteTutorIds.contains(tutor.id),
                        selectedSlotId = state.selectedSlotByTutor[tutor.id],
                        onBack = { viewModel.navigateBack() },
                        onToggleFavorite = { viewModel.toggleFavorite(tutor.id) },
                        onSelectSlot = { slotId -> viewModel.selectSlot(tutor.id, slotId) },
                        onSendSafeMessage = { msg ->
                            if (msg.isNotBlank()) {
                                viewModel.showMessage("تم إرسال رسالتك بأمان داخل المنصة إلى ${tutor.name}.")
                            }
                        },
                        onBookSession = { viewModel.startBookingForTutor(tutor.id) },
                    )
                }

                is EnjazRoute.SessionBooking -> {
                    val tutor = state.tutorById(route.tutorId)
                    SessionBookingScreen(
                        tutor = tutor,
                        draft = state.bookingDraft,
                        totalPriceYer = state.draftTotalPriceYer,
                        platformFeeYer = state.draftPlatformFeeYer,
                        tutorShareYer = state.draftTutorShareYer,
                        onBack = { viewModel.navigateBack() },
                        onModeChange = viewModel::updateBookingMode,
                        onDayChange = viewModel::updateBookingDay,
                        onTimeChange = viewModel::updateBookingTime,
                        onIncrementCount = viewModel::incrementSessionCount,
                        onDecrementCount = viewModel::decrementSessionCount,
                        onDurationChange = viewModel::updateBookingDuration,
                        onLearningGoalChange = viewModel::updateLearningGoal,
                        onProceedToPayment = { viewModel.navigateTo(EnjazRoute.PaymentWallet(isCheckoutFlow = true)) },
                    )
                }

                is EnjazRoute.PaymentWallet -> {
                    val tutor = state.tutorById(state.bookingDraft.tutorId)
                    PaymentWalletScreen(
                        isCheckoutFlow = route.isCheckoutFlow,
                        role = state.userProfile.role,
                        tutor = tutor,
                        sessionCount = state.bookingDraft.sessionCount,
                        totalAmountYer = state.draftTotalPriceYer,
                        platformFeeYer = state.draftPlatformFeeYer,
                        tutorShareYer = state.draftTutorShareYer,
                        walletBalanceYer = state.walletBalanceYer,
                        escrowHeldTotalYer = state.escrowHeldTotalYer,
                        selectedMethod = state.selectedPaymentMethod,
                        transactions = state.transactions,
                        favoritesCount = state.favoriteTutorIds.size,
                        showSuccessDialog = state.showPaymentSuccessDialog,
                        lastPaidAmountYer = state.lastPaidAmountYer,
                        onBack = { viewModel.navigateBack() },
                        onSelectMethod = viewModel::selectPaymentMethod,
                        onConfirmPayment = viewModel::confirmSecurePayment,
                        onDismissSuccessGoHome = viewModel::dismissPaymentSuccessAndGoHome,
                        onDismissSuccessGoBookings = viewModel::dismissPaymentSuccessAndGoBookings,
                        onBottomTabSelected = viewModel::navigateRootTab,
                    )
                }

                is EnjazRoute.MyBookings -> MyBookingsScreen(
                    role = state.userProfile.role,
                    activeTab = state.activeBookingTab,
                    upcomingBookings = state.upcomingBookings,
                    completedBookings = state.completedBookings,
                    disputedBookings = state.disputedBookings,
                    favoritesCount = state.favoriteTutorIds.size,
                    onSelectTab = viewModel::selectBookingTab,
                    onConfirmCompletion = viewModel::confirmSessionCompleted,
                    onRaiseDispute = viewModel::raiseBookingDispute,
                    onOpenTutorProfile = { tutorId -> viewModel.navigateTo(EnjazRoute.TutorProfile(tutorId)) },
                    onReschedule = viewModel::startBookingForTutor,
                    onRateSession = viewModel::openRatingForBooking,
                    onBottomTabSelected = viewModel::navigateRootTab,
                )

                is EnjazRoute.Favorites -> FavoritesScreen(
                    role = state.userProfile.role,
                    favoriteTutors = state.favoriteTutors,
                    onOpenTutorProfile = { tutorId -> viewModel.navigateTo(EnjazRoute.TutorProfile(tutorId)) },
                    onBookTutor = viewModel::startBookingForTutor,
                    onExploreTutors = { viewModel.navigateRootTab(EnjazRoute.TutorSearch) },
                    onBottomTabSelected = viewModel::navigateRootTab,
                )

                is EnjazRoute.SessionRating -> {
                    val booking = state.bookingById(route.bookingId)
                    SessionRatingScreen(
                        booking = booking,
                        stars = state.ratingStars,
                        selectedTags = state.ratingSelectedTags,
                        notes = state.ratingNotes,
                        onBack = { viewModel.navigateBack() },
                        onSetStars = viewModel::setRatingStars,
                        onToggleTag = viewModel::toggleRatingTag,
                        onNotesChange = viewModel::updateRatingNotes,
                        onSubmitRating = { viewModel.submitRating(booking.id) },
                    )
                }
            }
        }

        // Floating Snackbar positioned above bottom navigation / sticky bar
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 84.dp),
        ) { data ->
            Snackbar(
                snackbarData = data,
                shape = RoundedCornerShape(12.dp),
                containerColor = MaterialTheme.colorScheme.inverseSurface,
                contentColor = MaterialTheme.colorScheme.inverseOnSurface,
            )
        }
    }

    if (state.showNotificationsSheet) {
        AlertDialog(
            onDismissRequest = viewModel::dismissNotifications,
            icon = {
                Icon(
                    imageVector = Icons.Filled.Notifications,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            },
            title = {
                Text(text = "الإشعارات", style = MaterialTheme.typography.titleLarge)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EnjazSeedData.sampleNotifications.forEachIndexed { index, note ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier
                                    .padding(top = 5.dp)
                                    .size(8.dp),
                            ) {}
                            Text(
                                text = note,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (index != EnjazSeedData.sampleNotifications.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = viewModel::dismissNotifications) {
                    Text("إغلاق")
                }
            },
        )
    }
}
