package com.example.model

import androidx.annotation.DrawableRes
import java.text.NumberFormat
import java.util.Locale

enum class UserRole(val label: String, val badgeLabel: String) {
    PARENT("ولي أمر", "ولي أمر / طالب"),
    STUDENT("طالب", "ولي أمر / طالب"),
    TUTOR("مدرس خصوصي", "مدرس معتمد"),
}

enum class SessionMode(val label: String) {
    IN_PERSON("حصة حضورية"),
    ONLINE("حصة إلكترونية"),
}

enum class TutorFilter(val label: String) {
    ALL("الكل"),
    MATH("الرياضيات"),
    ENGLISH("اللغة الإنجليزية"),
    SCIENCE("العلوم"),
    SPECIAL("احتياجات خاصة"),
    ONLINE("عبر الإنترنت"),
}

enum class SpecialNeedsSpecialty(val label: String) {
    ALL("الكل"),
    LEARNING("صعوبات التعلم"),
    AUTISM("دعم طيف التوحد"),
    ADHD("نقص الانتباه"),
    SPEECH("النطق والقراءة والكتابة"),
    DEVELOPMENTAL("التأخر النمائي والحساب"),
    SENSORY("الإعاقات الحسية والحركية"),
}

enum class BookingStatus {
    AWAITING_CONFIRMATION,
    CONFIRMED,
    COMPLETED,
    DISPUTED,
}

enum class BookingTab(val label: String) {
    UPCOMING("القادمة"),
    COMPLETED("المكتملة"),
    DISPUTED("ملغاة / مراجعة"),
}

enum class PaymentMethod {
    E_WALLET,
    ENJAZ_WALLET,
}

sealed interface EnjazRoute {
    data object Welcome : EnjazRoute
    data object Register : EnjazRoute
    data object TutorSearch : EnjazRoute
    data object SpecialNeeds : EnjazRoute
    data class TutorProfile(val tutorId: String) : EnjazRoute
    data class SessionBooking(val tutorId: String) : EnjazRoute
    data class PaymentWallet(val isCheckoutFlow: Boolean) : EnjazRoute
    data object MyBookings : EnjazRoute
    data object Favorites : EnjazRoute
    data class SessionRating(val bookingId: String) : EnjazRoute
}

data class ScheduleSlot(
    val id: String,
    val dayLabel: String,
    val timeLabel: String,
)

data class TutorReview(
    val id: String,
    val reviewerLabel: String,
    val rating: Double,
    val comment: String,
    val tags: List<String> = emptyList(),
)

data class Tutor(
    val id: String,
    val name: String,
    val subjectHeadline: String,
    val specialNeedsHeadline: String? = null,
    val locationSummary: String,
    val areasSummary: String,
    val modeLabel: String,
    val isOnlineAvailable: Boolean,
    val isInPersonAvailable: Boolean,
    val rating: Double,
    val reviewCount: Int,
    val completedSessions: Int,
    val experienceYears: Int,
    val languages: String,
    val pricePerSessionYer: Int,
    val stageTags: List<String>,
    val filterTags: Set<TutorFilter>,
    val specialNeedsTags: Set<SpecialNeedsSpecialty> = emptySet(),
    val isSpecialNeedsCertified: Boolean = false,
    val qualificationBadge: String,
    val verificationBadge: String,
    val degree: String,
    val bio: String,
    @DrawableRes val avatarRes: Int,
    val availableSlots: List<ScheduleSlot>,
    val reviews: List<TutorReview>,
)

data class BookingItem(
    val id: String,
    val tutorId: String,
    val tutorName: String,
    @DrawableRes val tutorAvatarRes: Int,
    val subjectAndMode: String,
    val scheduleLabel: String,
    val durationMinutes: Int,
    val sessionCount: Int,
    val amountYer: Int,
    val status: BookingStatus,
    val learningGoal: String = "",
    val disputeReason: String? = null,
    val isRated: Boolean = false,
    val userRating: Int? = null,
) {
    val platformFeeYer: Int get() = (amountYer * 0.10).toInt()
    val tutorShareYer: Int get() = amountYer - platformFeeYer
}

data class WalletTransaction(
    val id: String,
    val title: String,
    val subtitle: String,
    val amountYer: Int,
    val isEscrowHold: Boolean,
    val isCredit: Boolean,
)

data class BookingDraft(
    val tutorId: String = "ahmed",
    val mode: SessionMode = SessionMode.IN_PERSON,
    val selectedDay: String = "الخميس 2 يناير",
    val selectedTime: String = "4:00 مساءً",
    val sessionCount: Int = 1,
    val durationMinutes: Int = 60,
    val learningGoal: String = "",
)

data class UserProfile(
    val role: UserRole = UserRole.PARENT,
    val fullName: String = "عبدالله محمد الحداد",
    val phoneNumber: String = "770 123 456",
    val area: String = "حدة — صنعاء",
    val isRegistered: Boolean = false,
)

fun formatYer(amount: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    return "${formatter.format(amount)} ريال"
}

fun formatNumber(value: Int): String {
    return NumberFormat.getNumberInstance(Locale.US).format(value)
}
