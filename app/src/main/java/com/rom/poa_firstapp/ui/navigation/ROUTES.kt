package com.rom.poa_firstapp.ui.navigation

enum class ROUTES {
    Login,
    Signup,
    ForgotPassword,
    Onboarding,
    RoleSelection,      // New: Driver vs Passenger
    PassengerHome,      // New: Search for rides
    DriverHome,         // New: Post/Manage rides
    PostRide,           // New: Driver's form
    Chat,               // New: Negotiation hub
    TripActive,         // New: During the ride (Paid)
    TripActiveFree,     // New: During the ride (Free)
    TripSummary,        // New: Rating & Receipt (Paid)
    TripSummaryFree,    // New: Rating & Celebration (Free)
    DriverProfile,
    PassengerProfile
}