package com.golfpvcc.teamscore_rev4.ui.screens.playersetup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.golfpvcc.teamscore_rev4.ui.screens.formatHandicapForDisplay
import com.golfpvcc.teamscore_rev4.ui.screens.scorecard.dialogenterscore.DialogButton
import com.golfpvcc.teamscore_rev4.ui.screens.scorecard.dialogenterscore.DialogCard

const val HANDICAP_KEY_FONT = 32
const val HANDICAP_ACTION_FONT = 20
const val HANDICAP_DISPLAY_FONT = 36
const val HANDICAP_KEY_ROW_WIDTH = 220
const val HANDICAP_KEY_ROW_PAD = 6

@Composable
fun HandicapKeypadDialog(
    viewModel: PlayerSetupViewModel,
) {
    if (viewModel.state.mDisplayHandicapDialog) {
        Dialog(
            properties = DialogProperties(usePlatformDefaultWidth = false),
            onDismissRequest = { viewModel.onHandicapDialogAction(HandicapDialogAction.Cancel) }
        ) {
            Card(
                modifier = Modifier
                    .wrapContentSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(
                        text = "Enter Handicap",
                        fontSize = HANDICAP_ACTION_FONT.sp,
                    )
                    Text(
                        text = formatHandicapForDisplay(viewModel.state.mHandicapDialogValue),
                        fontSize = HANDICAP_DISPLAY_FONT.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                    )
                    HandicapKeyPad(viewModel)
                    HandicapActionButtons(viewModel)
                }
            }
        }
    }
}

@Composable
fun HandicapKeyPad(
    viewModel: PlayerSetupViewModel,
) {
    val keyModifier = Modifier
        .width(60.dp)
        .background(Color.LightGray)
        .padding(12.dp)

    for (rowStart in intArrayOf(1, 4, 7)) {
        Row(
            modifier = Modifier
                .padding(bottom = HANDICAP_KEY_ROW_PAD.dp)
                .width(HANDICAP_KEY_ROW_WIDTH.dp),
            horizontalArrangement = Arrangement.spacedBy(HANDICAP_KEY_ROW_PAD.dp),
        ) {
            for (digit in rowStart..rowStart + 2) {
                DialogButton(
                    symbol = digit.toString(),
                    modifier = keyModifier,
                    myFontSize = HANDICAP_KEY_FONT,
                    onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.Digit(digit)) })
            }
        }
    }
    Row(
        modifier = Modifier
            .padding(bottom = HANDICAP_KEY_ROW_PAD.dp)
            .width(HANDICAP_KEY_ROW_WIDTH.dp),
        horizontalArrangement = Arrangement.spacedBy(HANDICAP_KEY_ROW_PAD.dp),
    ) {
        DialogButton(
            symbol = "0",
            modifier = keyModifier,
            myFontSize = HANDICAP_KEY_FONT,
            onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.Digit(0)) })
        DialogButton(
            symbol = "+/-",
            modifier = keyModifier,
            myFontSize = HANDICAP_KEY_FONT,
            onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.ToggleSign) })
        DialogButton(
            symbol = "C",
            modifier = keyModifier,
            myFontSize = HANDICAP_KEY_FONT,
            onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.Clear) })
    }
}

@Composable
fun HandicapActionButtons(
    viewModel: PlayerSetupViewModel,
) {
    Row(
        modifier = Modifier
            .padding(top = HANDICAP_KEY_ROW_PAD.dp)
            .width(HANDICAP_KEY_ROW_WIDTH.dp),
        horizontalArrangement = Arrangement.End,
    ) {
        DialogCard(symbol = "Cancel",
            myFontSize = HANDICAP_ACTION_FONT,
            backGround = Color.DarkGray,
            textColor = Color.White,
            onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.Cancel) },
            onLongClick = {})
        DialogCard(symbol = "Done",
            myFontSize = HANDICAP_ACTION_FONT,
            backGround = Color.DarkGray,
            textColor = Color.White,
            onClick = { viewModel.onHandicapDialogAction(HandicapDialogAction.Done) },
            onLongClick = {})
    }
}
