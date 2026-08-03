// Navigation Routes Mapping
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Login : Screen("login")
    object Register : Screen("register_wizard")
    object Fellowships : Screen("fellowships")
    object BibleStudy : Screen("bible_study")
    object Reports : Screen("reports")
    object Handbook : Screen("handbook")
    object Enterprise : Screen("enterprise_welfare")
}

// User Profile Domain Concept
data class MemberProfile(
    val memberId: String,
    val fullName: String,
    val isSdaMember: Boolean,
    val churchName: String?,
    val isChurchEndorsed: Boolean,
    val churchBoardMinuteNo: String?,
    val subscribedToWelfare: Boolean,
    val unexcusedAbsencesCount: Int
)