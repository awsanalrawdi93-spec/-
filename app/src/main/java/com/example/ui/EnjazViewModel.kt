package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.EnjazSeedData
import com.example.model.BookingDraft
import com.example.model.BookingItem
import com.example.model.BookingStatus
import com.example.model.BookingTab
import com.example.model.EnjazRoute
import com.example.model.PaymentMethod
import com.example.model.SessionMode
import com.example.model.SpecialNeedsSpecialty
import com.example.model.Tutor
import com.example.model.TutorFilter
import com.example.model.TutorReview
import com.example.model.UserProfile
import com.example.model.UserRole
import com.example.model.WalletTransaction
import com.example.model.formatYer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class EnjazUiState(
    val backStack: List<EnjazRoute> = listOf(EnjazRoute.Welcome),
    val userProfile: UserProfile = UserProfile(),
    val tutors: List<Tutor> = EnjazSeedData.initialTutors,
    val favoriteTutorIds: Set<String> = setOf("ahmed"),
    val bookings: List<BookingItem> = EnjazSeedData.initialBookings,
    val transactions: List<WalletTransaction> = EnjazSeedData.initialTransactions,
    val walletBalanceYer: Int = 0,

    // Search screen filters
    val searchQuery: String = "",
    val activeFilter: TutorFilter = TutorFilter.ALL,
    val advancedFiltersExpanded: Boolean = false,
    val selectedStage: String = EnjazSeedData.studyStages.first(),
    val selectedPriceRange: String = EnjazSeedData.priceRanges.first(),

    // Special needs filters
    val specialNeedsMode: SessionMode = SessionMode.IN_PERSON,
    val specialNeedsSpecialty: SpecialNeedsSpecialty = SpecialNeedsSpecialty.ALL,

    // Profile selected slot map tutorId -> slotId
    val selectedSlotByTutor: Map<String, String> = mapOf("ahmed" to "thu-4"),

    // Booking draft
    val bookingDraft: BookingDraft = BookingDraft(),

    // Payment
    val selectedPaymentMethod: PaymentMethod = PaymentMethod.E_WALLET,
    val showPaymentSuccessDialog: Boolean = false,
    val lastPaidAmountYer: Int = 0,

    // My bookings
    val activeBookingTab: BookingTab = BookingTab.UPCOMING,

    // Rating draft
    val ratingStars: Int = 5,
    val ratingSelectedTags: Set<String> = setOf("شرح واضح ومبسط", "التزام تام بالوقت"),
    val ratingNotes: String = "شرح ممتاز ومنظم في مادة الرياضيات، ساعد الطالب على فهم المعادلات بوضوح.",

    // UI transient dialogs/messages
    val showNotificationsSheet: Boolean = false,
    val hasUnreadNotifications: Boolean = true,
    val snackbarMessage: String? = null,
) {
    val currentRoute: EnjazRoute
        get() = backStack.lastOrNull() ?: EnjazRoute.Welcome

    val escrowHeldTotalYer: Int
        get() = bookings
            .filter { it.status == BookingStatus.AWAITING_CONFIRMATION || it.status == BookingStatus.CONFIRMED }
            .sumOf { it.amountYer }

    val filteredTutors: List<Tutor>
        get() {
            val q = searchQuery.trim().lowercase()
            return tutors.filter { tutor ->
                val matchesFilter = activeFilter == TutorFilter.ALL || tutor.filterTags.contains(activeFilter)
                val matchesQuery = q.isEmpty() ||
                    tutor.name.lowercase().contains(q) ||
                    tutor.subjectHeadline.lowercase().contains(q) ||
                    tutor.locationSummary.lowercase().contains(q) ||
                    tutor.areasSummary.lowercase().contains(q) ||
                    (tutor.specialNeedsHeadline?.lowercase()?.contains(q) == true)
                val matchesStage = selectedStage == "جميع المراحل" || tutor.stageTags.contains(selectedStage)
                val matchesPrice = when (selectedPriceRange) {
                    "أقل من 5,000 ريال" -> tutor.pricePerSessionYer < 5000
                    "5,000 ريال فأكثر" -> tutor.pricePerSessionYer >= 5000
                    else -> true
                }
                matchesFilter && matchesQuery && matchesStage && matchesPrice
            }
        }

    val specialNeedsTutors: List<Tutor>
        get() = tutors.filter { tutor ->
            tutor.isSpecialNeedsCertified &&
                (specialNeedsSpecialty == SpecialNeedsSpecialty.ALL ||
                    tutor.specialNeedsTags.contains(specialNeedsSpecialty)) &&
                (specialNeedsMode == SessionMode.IN_PERSON && tutor.isInPersonAvailable ||
                    specialNeedsMode == SessionMode.ONLINE && tutor.isOnlineAvailable)
        }

    val favoriteTutors: List<Tutor>
        get() = tutors.filter { favoriteTutorIds.contains(it.id) }

    val upcomingBookings: List<BookingItem>
        get() = bookings.filter {
            it.status == BookingStatus.AWAITING_CONFIRMATION || it.status == BookingStatus.CONFIRMED
        }

    val completedBookings: List<BookingItem>
        get() = bookings.filter { it.status == BookingStatus.COMPLETED }

    val disputedBookings: List<BookingItem>
        get() = bookings.filter { it.status == BookingStatus.DISPUTED }

    fun tutorById(id: String): Tutor =
        tutors.firstOrNull { it.id == id } ?: tutors.first()

    fun bookingById(id: String): BookingItem =
        bookings.firstOrNull { it.id == id } ?: bookings.first()

    val draftTotalPriceYer: Int
        get() {
            val base = tutorById(bookingDraft.tutorId).pricePerSessionYer
            val durationMultiplier = if (bookingDraft.durationMinutes == 90) 1.5 else 1.0
            return (base * bookingDraft.sessionCount * durationMultiplier).toInt()
        }

    val draftPlatformFeeYer: Int
        get() = (draftTotalPriceYer * 0.10).toInt()

    val draftTutorShareYer: Int
        get() = draftTotalPriceYer - draftPlatformFeeYer
}

class EnjazViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(EnjazUiState())
    val uiState: StateFlow<EnjazUiState> = _uiState.asStateFlow()

    // Navigation
    fun navigateTo(route: EnjazRoute) {
        _uiState.update { state ->
            if (state.currentRoute == route) state
            else state.copy(backStack = state.backStack + route)
        }
    }

    fun navigateRootTab(route: EnjazRoute) {
        _uiState.update { state ->
            state.copy(backStack = listOf(route))
        }
    }

    fun navigateBack(): Boolean {
        var popped = false
        _uiState.update { state ->
            if (state.backStack.size > 1) {
                popped = true
                state.copy(backStack = state.backStack.dropLast(1))
            } else {
                state
            }
        }
        return popped
    }

    // Welcome & Register
    fun selectRole(role: UserRole) {
        _uiState.update { state ->
            state.copy(userProfile = state.userProfile.copy(role = role))
        }
    }

    fun completeRegistration(
        role: UserRole,
        fullName: String,
        phoneNumber: String,
        area: String,
    ) {
        _uiState.update { state ->
            state.copy(
                userProfile = UserProfile(
                    role = role,
                    fullName = fullName.ifBlank { state.userProfile.fullName },
                    phoneNumber = phoneNumber.ifBlank { state.userProfile.phoneNumber },
                    area = area,
                    isRegistered = true,
                ),
                backStack = listOf(EnjazRoute.TutorSearch),
                snackbarMessage = "أهلاً بك في إنجاز! تم تفعيل حسابك بنجاح.",
            )
        }
    }

    // Search & Filters
    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectFilter(filter: TutorFilter) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun toggleAdvancedFilters() {
        _uiState.update { it.copy(advancedFiltersExpanded = !it.advancedFiltersExpanded) }
    }

    fun selectStage(stage: String) {
        _uiState.update { it.copy(selectedStage = stage) }
    }

    fun selectPriceRange(range: String) {
        _uiState.update { it.copy(selectedPriceRange = range) }
    }

    // Special Needs
    fun selectSpecialNeedsMode(mode: SessionMode) {
        _uiState.update { it.copy(specialNeedsMode = mode) }
    }

    fun selectSpecialNeedsSpecialty(specialty: SpecialNeedsSpecialty) {
        _uiState.update { it.copy(specialNeedsSpecialty = specialty) }
    }

    // Favorites
    fun toggleFavorite(tutorId: String) {
        _uiState.update { state ->
            val updated = if (state.favoriteTutorIds.contains(tutorId)) {
                state.favoriteTutorIds - tutorId
            } else {
                state.favoriteTutorIds + tutorId
            }
            val msg = if (updated.contains(tutorId)) {
                "تمت إضافة المدرس إلى المفضلة"
            } else {
                "تمت إزالة المدرس من المفضلة"
            }
            state.copy(favoriteTutorIds = updated, snackbarMessage = msg)
        }
    }

    // Profile slot picker
    fun selectSlot(tutorId: String, slotId: String) {
        _uiState.update { state ->
            state.copy(
                selectedSlotByTutor = state.selectedSlotByTutor + (tutorId to slotId),
            )
        }
    }

    // Open Booking initialized with tutor defaults
    fun startBookingForTutor(tutorId: String) {
        _uiState.update { state ->
            val tutor = state.tutorById(tutorId)
            val chosenSlotId = state.selectedSlotByTutor[tutorId]
            val slot = tutor.availableSlots.firstOrNull { it.id == chosenSlotId }
            val defaultMode = if (tutor.isInPersonAvailable) SessionMode.IN_PERSON else SessionMode.ONLINE
            val draft = BookingDraft(
                tutorId = tutorId,
                mode = defaultMode,
                selectedDay = slot?.let { "${it.dayLabel} القادم" } ?: EnjazSeedData.bookingDays.first(),
                selectedTime = slot?.timeLabel?.replace("م", "مساءً") ?: EnjazSeedData.bookingTimes.first(),
                sessionCount = 1,
                durationMinutes = 60,
                learningGoal = "",
            )
            state.copy(
                bookingDraft = draft,
                backStack = state.backStack + EnjazRoute.SessionBooking(tutorId),
            )
        }
    }

    fun updateBookingMode(mode: SessionMode) {
        _uiState.update { it.copy(bookingDraft = it.bookingDraft.copy(mode = mode)) }
    }

    fun updateBookingDay(day: String) {
        _uiState.update { it.copy(bookingDraft = it.bookingDraft.copy(selectedDay = day)) }
    }

    fun updateBookingTime(time: String) {
        _uiState.update { it.copy(bookingDraft = it.bookingDraft.copy(selectedTime = time)) }
    }

    fun incrementSessionCount() {
        _uiState.update { state ->
            val next = (state.bookingDraft.sessionCount + 1).coerceAtMost(12)
            state.copy(bookingDraft = state.bookingDraft.copy(sessionCount = next))
        }
    }

    fun decrementSessionCount() {
        _uiState.update { state ->
            val next = (state.bookingDraft.sessionCount - 1).coerceAtLeast(1)
            state.copy(bookingDraft = state.bookingDraft.copy(sessionCount = next))
        }
    }

    fun updateBookingDuration(minutes: Int) {
        _uiState.update { it.copy(bookingDraft = it.bookingDraft.copy(durationMinutes = minutes)) }
    }

    fun updateLearningGoal(goal: String) {
        _uiState.update { it.copy(bookingDraft = it.bookingDraft.copy(learningGoal = goal)) }
    }

    // Payment & Escrow Confirmation
    fun selectPaymentMethod(method: PaymentMethod) {
        _uiState.update { it.copy(selectedPaymentMethod = method) }
    }

    fun confirmSecurePayment() {
        _uiState.update { state ->
            val tutor = state.tutorById(state.bookingDraft.tutorId)
            val total = state.draftTotalPriceYer
            val modeSummary = if (state.bookingDraft.mode == SessionMode.IN_PERSON) {
                "حضورية (${tutor.locationSummary.substringBefore(" ")})"
            } else {
                "عبر الإنترنت"
            }
            val subjectPart = tutor.subjectHeadline.substringBefore("•").trim()
            val newBooking = BookingItem(
                id = "bk-${UUID.randomUUID().toString().take(6)}",
                tutorId = tutor.id,
                tutorName = tutor.name,
                tutorAvatarRes = tutor.avatarRes,
                subjectAndMode = "$subjectPart • $modeSummary",
                scheduleLabel = "${state.bookingDraft.selectedDay.substringBefore(" ")} ${state.bookingDraft.selectedTime.replace("مساءً", "م")}",
                durationMinutes = state.bookingDraft.durationMinutes,
                sessionCount = state.bookingDraft.sessionCount,
                amountYer = total,
                status = BookingStatus.CONFIRMED,
                learningGoal = state.bookingDraft.learningGoal,
            )
            val newTx = WalletTransaction(
                id = "tx-${UUID.randomUUID().toString().take(6)}",
                title = "احتجاز مالي — ${tutor.name}",
                subtitle = "$subjectPart • ${state.bookingDraft.sessionCount} حصة مؤكدة",
                amountYer = total,
                isEscrowHold = true,
                isCredit = false,
            )
            state.copy(
                bookings = listOf(newBooking) + state.bookings,
                transactions = listOf(newTx) + state.transactions,
                lastPaidAmountYer = total,
                showPaymentSuccessDialog = true,
            )
        }
    }

    fun dismissPaymentSuccessAndGoHome() {
        _uiState.update { state ->
            state.copy(
                showPaymentSuccessDialog = false,
                backStack = listOf(EnjazRoute.TutorSearch),
            )
        }
    }

    fun dismissPaymentSuccessAndGoBookings() {
        _uiState.update { state ->
            state.copy(
                showPaymentSuccessDialog = false,
                activeBookingTab = BookingTab.UPCOMING,
                backStack = listOf(EnjazRoute.MyBookings),
            )
        }
    }

    // My Bookings
    fun selectBookingTab(tab: BookingTab) {
        _uiState.update { it.copy(activeBookingTab = tab) }
    }

    fun confirmSessionCompleted(bookingId: String) {
        _uiState.update { state ->
            val booking = state.bookingById(bookingId)
            val updatedBookings = state.bookings.map { item ->
                if (item.id == bookingId) item.copy(status = BookingStatus.COMPLETED) else item
            }
            val releaseTx = WalletTransaction(
                id = "tx-${UUID.randomUUID().toString().take(6)}",
                title = "تحويل مكتمل — ${booking.tutorName}",
                subtitle = "90% للمدرس (${formatYer(booking.tutorShareYer)}) • عمولة 10% (${formatYer(booking.platformFeeYer)})",
                amountYer = booking.amountYer,
                isEscrowHold = false,
                isCredit = false,
            )
            state.copy(
                bookings = updatedBookings,
                transactions = listOf(releaseTx) + state.transactions,
                ratingStars = 5,
                ratingSelectedTags = setOf("شرح واضح ومبسط", "التزام تام بالوقت"),
                ratingNotes = "شرح ممتاز ومنظم في مادة الرياضيات، ساعد الطالب على فهم المعادلات بوضوح.",
                backStack = state.backStack + EnjazRoute.SessionRating(bookingId),
            )
        }
    }

    fun raiseBookingDispute(bookingId: String, reason: String) {
        _uiState.update { state ->
            val updatedBookings = state.bookings.map { item ->
                if (item.id == bookingId) {
                    item.copy(
                        status = BookingStatus.DISPUTED,
                        disputeReason = reason.ifBlank { "طلب مراجعة جودة الحصة وحماية المبلغ المحتجز." },
                    )
                } else item
            }
            state.copy(
                bookings = updatedBookings,
                activeBookingTab = BookingTab.DISPUTED,
                snackbarMessage = "تم رفع الاعتراض بنجاح — المبلغ محمي قيد المراجعة.",
            )
        }
    }

    // Session Rating
    fun openRatingForBooking(bookingId: String) {
        _uiState.update { state ->
            state.copy(
                ratingStars = 5,
                ratingSelectedTags = setOf("شرح واضح ومبسط", "التزام تام بالوقت"),
                ratingNotes = "شرح ممتاز ومنظم في مادة الرياضيات، ساعد الطالب على فهم المعادلات بوضوح.",
                backStack = state.backStack + EnjazRoute.SessionRating(bookingId),
            )
        }
    }

    fun setRatingStars(stars: Int) {
        _uiState.update { it.copy(ratingStars = stars.coerceIn(1, 5)) }
    }

    fun toggleRatingTag(tag: String) {
        _uiState.update { state ->
            val next = if (state.ratingSelectedTags.contains(tag)) {
                state.ratingSelectedTags - tag
            } else {
                state.ratingSelectedTags + tag
            }
            state.copy(ratingSelectedTags = next)
        }
    }

    fun updateRatingNotes(notes: String) {
        _uiState.update { it.copy(ratingNotes = notes) }
    }

    fun submitRating(bookingId: String) {
        _uiState.update { state ->
            val booking = state.bookingById(bookingId)
            val updatedBookings = state.bookings.map { item ->
                if (item.id == bookingId) {
                    item.copy(isRated = true, userRating = state.ratingStars)
                } else item
            }
            val newReview = TutorReview(
                id = "rev-${UUID.randomUUID().toString().take(6)}",
                reviewerLabel = "ولي أمر في صنعاء (حساب موثّق)",
                rating = state.ratingStars.toDouble(),
                comment = state.ratingNotes.ifBlank { "حصة ممتازة ومنظمة." },
                tags = state.ratingSelectedTags.toList(),
            )
            val updatedTutors = state.tutors.map { tutor ->
                if (tutor.id == booking.tutorId) {
                    val totalCount = tutor.reviewCount + 1
                    val avg = ((tutor.rating * tutor.reviewCount) + state.ratingStars) / totalCount
                    val roundedAvg = kotlin.math.round(avg * 10.0) / 10.0
                    tutor.copy(
                        rating = roundedAvg,
                        reviewCount = totalCount,
                        reviews = listOf(newReview) + tutor.reviews,
                    )
                } else tutor
            }
            state.copy(
                bookings = updatedBookings,
                tutors = updatedTutors,
                activeBookingTab = BookingTab.COMPLETED,
                backStack = listOf(EnjazRoute.MyBookings),
                snackbarMessage = "شكرًا لك! تم حفظ تقييمك بنجاح وحماية خصوصيتك.",
            )
        }
    }

    // Notifications & Snackbar
    fun openNotifications() {
        _uiState.update { it.copy(showNotificationsSheet = true, hasUnreadNotifications = false) }
    }

    fun dismissNotifications() {
        _uiState.update { it.copy(showNotificationsSheet = false) }
    }

    fun showMessage(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }

    fun clearMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
