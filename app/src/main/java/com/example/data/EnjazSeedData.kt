package com.example.data

import com.example.R
import com.example.model.BookingItem
import com.example.model.BookingStatus
import com.example.model.ScheduleSlot
import com.example.model.SpecialNeedsSpecialty
import com.example.model.Tutor
import com.example.model.TutorFilter
import com.example.model.TutorReview
import com.example.model.WalletTransaction

object EnjazSeedData {

    val sanaaAreas = listOf(
        "حدة — صنعاء",
        "السبعين — صنعاء",
        "التحرير — صنعاء",
        "شملان — صنعاء",
        "بيت بوس — صنعاء",
    )

    val bookingDays = listOf(
        "الخميس 2 يناير",
        "السبت 4 يناير",
        "الإثنين 6 يناير",
        "الأربعاء 8 يناير",
    )

    val bookingTimes = listOf(
        "4:00 مساءً",
        "5:30 مساءً",
        "6:30 مساءً",
        "8:00 مساءً",
    )

    val studyStages = listOf(
        "جميع المراحل",
        "الابتدائية",
        "الإعدادية",
        "الثانوية",
    )

    val priceRanges = listOf(
        "كل الأسعار (نموذج)",
        "أقل من 5,000 ريال",
        "5,000 ريال فأكثر",
    )

    val feedbackTags = listOf(
        "شرح واضح ومبسط",
        "التزام تام بالوقت",
        "أسلوب مشجع للطالب",
        "متابعة الواجبات",
    )

    val initialTutors = listOf(
        Tutor(
            id = "ahmed",
            name = "أ. أحمد المنصور",
            subjectHeadline = "الرياضيات • المرحلة الثانوية",
            locationSummary = "صنعاء • حدة",
            areasSummary = "مناطق نموذجية في صنعاء: حدة، السبعين، التحرير، أو عبر الإنترنت",
            modeLabel = "صنعاء (حدة) • حضوري وعبر الإنترنت",
            isOnlineAvailable = true,
            isInPersonAvailable = true,
            rating = 4.9,
            reviewCount = 46,
            completedSessions = 142,
            experienceYears = 8,
            languages = "العربية، الإنجليزية",
            pricePerSessionYer = 5000,
            stageTags = listOf("جميع المراحل", "الثانوية", "الإعدادية"),
            filterTags = setOf(TutorFilter.ALL, TutorFilter.MATH, TutorFilter.ONLINE),
            isSpecialNeedsCertified = false,
            qualificationBadge = "خبرة 8 سنوات",
            verificationBadge = "هوية موثّقة",
            degree = "ماجستير مناهج وطرق تدريس الرياضيات — جامعة صنعاء",
            bio = "متخصص في تبسيط مفاهيم الجبر والتفاضل لطلاب المرحلة الثانوية، مع خطط متابعة أسبوعية واضحة وتقارير دورية لأولياء الأمور دون مشاركة أي بيانات خاصة خارج المنصة.",
            avatarRes = R.drawable.img_tutor_ahmed,
            availableSlots = listOf(
                ScheduleSlot("thu-4", "الخميس", "4:00 م"),
                ScheduleSlot("sat-630", "السبت", "6:30 م"),
                ScheduleSlot("mon-5", "الإثنين", "5:00 م"),
            ),
            reviews = listOf(
                TutorReview(
                    id = "rev-1",
                    reviewerLabel = "ولي أمر (حساب موثّق • ي. م.)",
                    rating = 5.0,
                    comment = "شرح هادئ ومنظم جدًا، والالتزام بالموعد ممتاز مع متابعة واضحة بعد كل حصة.",
                    tags = listOf("شرح واضح ومبسط", "التزام تام بالوقت"),
                ),
                TutorReview(
                    id = "rev-2",
                    reviewerLabel = "طالب في صنعاء (حساب موثّق)",
                    rating = 4.9,
                    comment = "ساعدني كثيرًا في فهم التفاضل والتكامل قبل اختبارات الشهر بطريقة عملية.",
                    tags = listOf("أسلوب مشجع للطالب"),
                ),
            ),
        ),
        Tutor(
            id = "sara",
            name = "أ. سارة القحطاني",
            subjectHeadline = "اللغة الإنجليزية • دعم صعوبات التعلم",
            specialNeedsHeadline = "صعوبات التعلم، النطق والقراءة، ودعم طيف التوحد",
            locationSummary = "التحرير / أونلاين",
            areasSummary = "مناطق نموذجية في صنعاء: التحرير، حدة، أو عبر الإنترنت",
            modeLabel = "صنعاء (التحرير) • حضوري وعبر الإنترنت",
            isOnlineAvailable = true,
            isInPersonAvailable = true,
            rating = 4.8,
            reviewCount = 38,
            completedSessions = 98,
            experienceYears = 7,
            languages = "العربية، الإنجليزية",
            pricePerSessionYer = 4500,
            stageTags = listOf("جميع المراحل", "الابتدائية", "الإعدادية"),
            filterTags = setOf(TutorFilter.ALL, TutorFilter.ENGLISH, TutorFilter.SPECIAL, TutorFilter.ONLINE),
            specialNeedsTags = setOf(
                SpecialNeedsSpecialty.ALL,
                SpecialNeedsSpecialty.LEARNING,
                SpecialNeedsSpecialty.SPEECH,
                SpecialNeedsSpecialty.AUTISM,
            ),
            isSpecialNeedsCertified = true,
            qualificationBadge = "معتمدة للاحتياجات الخاصة",
            verificationBadge = "تأهيل معتمد",
            degree = "بكالوريوس اللغة الإنجليزية + دبلوم التربية الخاصة وصعوبات التعلم",
            bio = "متخصصة في تعليم اللغة الإنجليزية بأساليب تفاعلية، ودعم الطلاب ذوي صعوبات التعلم والنطق وطيف التوحد بخطط فردية هادئة تحافظ على خصوصية الطالب.",
            avatarRes = R.drawable.img_tutor_sara,
            availableSlots = listOf(
                ScheduleSlot("fri-5", "الجمعة", "5:00 م"),
                ScheduleSlot("sun-530", "الأحد", "5:30 م"),
                ScheduleSlot("tue-4", "الثلاثاء", "4:00 م"),
            ),
            reviews = listOf(
                TutorReview(
                    id = "rev-3",
                    reviewerLabel = "ولي أمر (حساب موثّق • أ. س.)",
                    rating = 5.0,
                    comment = "تعامل رائع وصبور جدًا مع الأطفال، ولاحظنا تحسنًا واضحًا في القراءة والنطق خلال أسابيع.",
                    tags = listOf("أسلوب مشجع للطالب", "متابعة الواجبات"),
                ),
            ),
        ),
        Tutor(
            id = "khaled",
            name = "أ. خالد العتيبي",
            subjectHeadline = "العلوم والكيمياء • الإعدادية والثانوية",
            specialNeedsHeadline = "دعم نقص الانتباه، الحساب، والإعاقات الحسية",
            locationSummary = "السبعين / أونلاين",
            areasSummary = "مناطق نموذجية في صنعاء: السبعين، حدة، أو عبر الإنترنت",
            modeLabel = "صنعاء (السبعين) • حضوري وعبر الإنترنت",
            isOnlineAvailable = true,
            isInPersonAvailable = true,
            rating = 4.9,
            reviewCount = 54,
            completedSessions = 215,
            experienceYears = 11,
            languages = "العربية",
            pricePerSessionYer = 5500,
            stageTags = listOf("جميع المراحل", "الإعدادية", "الثانوية"),
            filterTags = setOf(TutorFilter.ALL, TutorFilter.SCIENCE, TutorFilter.ONLINE, TutorFilter.SPECIAL),
            specialNeedsTags = setOf(
                SpecialNeedsSpecialty.ALL,
                SpecialNeedsSpecialty.ADHD,
                SpecialNeedsSpecialty.DEVELOPMENTAL,
                SpecialNeedsSpecialty.SENSORY,
            ),
            isSpecialNeedsCertified = true,
            qualificationBadge = "خبرة 11 سنة",
            verificationBadge = "هوية موثّقة",
            degree = "بكالوريوس كيمياء وتربية علمية — مع شهادة تأهيل لدعم نقص الانتباه",
            bio = "خبرة 11 سنة في تبسيط الكيمياء والعلوم التطبيقية لطلاب الإعدادية والثانوية، بالإضافة إلى برامج دعم مهارات التركيز والحساب للطلاب ذوي نقص الانتباه.",
            avatarRes = R.drawable.img_tutor_khaled,
            availableSlots = listOf(
                ScheduleSlot("sat-4", "السبت", "4:00 م"),
                ScheduleSlot("mon-7", "الإثنين", "7:00 م"),
                ScheduleSlot("wed-6", "الأربعاء", "6:00 م"),
            ),
            reviews = listOf(
                TutorReview(
                    id = "rev-4",
                    reviewerLabel = "ولي أمر في صنعاء (حساب موثّق)",
                    rating = 4.9,
                    comment = "أستاذ متمكن جدًا، يشرح التجارب والمعادلات بطريقة تجعل الطالب يحب المادة.",
                    tags = listOf("شرح واضح ومبسط", "التزام تام بالوقت"),
                ),
            ),
        ),
    )

    val initialBookings = listOf(
        BookingItem(
            id = "bk-1",
            tutorId = "ahmed",
            tutorName = "أ. أحمد المنصور",
            tutorAvatarRes = R.drawable.img_tutor_ahmed,
            subjectAndMode = "الرياضيات • حصة حضورية (حدة)",
            scheduleLabel = "اليوم 4:00 م",
            durationMinutes = 60,
            sessionCount = 1,
            amountYer = 5000,
            status = BookingStatus.AWAITING_CONFIRMATION,
            learningGoal = "مراجعة المعادلات والتفاضل قبل اختبار الشهر.",
        ),
        BookingItem(
            id = "bk-2",
            tutorId = "sara",
            tutorName = "أ. سارة القحطاني",
            tutorAvatarRes = R.drawable.img_tutor_sara,
            subjectAndMode = "اللغة الإنجليزية • عبر الإنترنت",
            scheduleLabel = "غدًا 5:30 م",
            durationMinutes = 60,
            sessionCount = 1,
            amountYer = 4500,
            status = BookingStatus.CONFIRMED,
            learningGoal = "تحسين مهارات القراءة والمحادثة الأساسية.",
        ),
        BookingItem(
            id = "bk-3",
            tutorId = "khaled",
            tutorName = "أ. خالد العتيبي",
            tutorAvatarRes = R.drawable.img_tutor_khaled,
            subjectAndMode = "العلوم والكيمياء • السبعين",
            scheduleLabel = "الأسبوع الماضي",
            durationMinutes = 60,
            sessionCount = 1,
            amountYer = 5500,
            status = BookingStatus.COMPLETED,
            isRated = false,
        ),
    )

    val initialTransactions = listOf(
        WalletTransaction(
            id = "tx-1",
            title = "احتجاز مالي — أ. أحمد المنصور",
            subtitle = "الرياضيات • بانتظار تأكيد الإتمام",
            amountYer = 5000,
            isEscrowHold = true,
            isCredit = false,
        ),
        WalletTransaction(
            id = "tx-2",
            title = "احتجاز مالي — أ. سارة القحطاني",
            subtitle = "اللغة الإنجليزية • حصة مؤكدة",
            amountYer = 4500,
            isEscrowHold = true,
            isCredit = false,
        ),
        WalletTransaction(
            id = "tx-3",
            title = "تحويل مكتمل — أ. خالد العتيبي",
            subtitle = "90% للمدرس (4,950 ريال) • عمولة 10% (550 ريال)",
            amountYer = 5500,
            isEscrowHold = false,
            isCredit = false,
        ),
    )

    val sampleNotifications = listOf(
        "تم توثيق حصة أ. أحمد المنصور — بانتظار تأكيد الإتمام بعد انتهاء الدرس.",
        "حجزك القادم مع أ. سارة القحطاني غدًا الساعة 5:30 مساءً عبر الإنترنت.",
        "تم تحويل 4,950 ريال (90%) تلقائيًا إلى محفظة أ. خالد العتيبي.",
    )
}
