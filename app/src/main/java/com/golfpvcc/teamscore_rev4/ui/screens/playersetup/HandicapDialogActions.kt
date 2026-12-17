package com.golfpvcc.teamscore_rev4.ui.screens.playersetup

sealed class HandicapDialogAction {
    data class Digit(val digit: Int) : HandicapDialogAction()
    data object ToggleSign : HandicapDialogAction()
    data object Clear : HandicapDialogAction()
    data object Done : HandicapDialogAction()
    data object Cancel : HandicapDialogAction()
}
