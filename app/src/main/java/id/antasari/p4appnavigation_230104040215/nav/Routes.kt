package id.antasari.p4appnavigation_230104040215.nav

sealed class Route(val path: String) {
    data object Home : Route("home")

    // Activity A/B
    data object ActivityA : Route("activity_a")
    data object ActivityB : Route("activity_b")

    // Activity C/D
    data object ActivityC : Route("activity_c")
    data object ActivityD : Route("activity_d/{name}/{nim}") {
        fun createRoute(name: String, nim: String) = "activity_d/$name/$nim"
    }

    // Back Stack
    data object BackStackStep1 : Route("back_stack_step1")
    data object BackStackStep2 : Route("back_stack_step2")
    data object BackStackStep3 : Route("back_stack_step3")

    // Hub (Activity + Fragment)
    data object Hub : Route("hub")
    data object HubDashboard : Route("hub/dashboard")
    data object HubMessages : Route("hub/messages")
    data object HubMessageDetail : Route("hub/messages/detail")
    data object HubProfile : Route("hub/profile")
}