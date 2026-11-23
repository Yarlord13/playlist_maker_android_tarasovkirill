package com.tacomo.playlist_maker_android_tarasovkirill.ui.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.tacomo.playlist_maker_android_tarasovkirill.R
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.PlaylistTopBar
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.ScreenScaffold

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val shareMessage = stringResource(R.string.share_app_message)
    val shareTitle = stringResource(R.string.share_chooser_title)
    val supportEmail = stringResource(R.string.support_email)
    val supportSubject = stringResource(R.string.support_subject)
    val supportBody = stringResource(R.string.support_body)
    val agreementUrl = stringResource(R.string.user_agreement_url)
    val noAppMessage = stringResource(R.string.no_app_for_action)

    ScreenScaffold(modifier = modifier) {
        PlaylistTopBar(title = stringResource(R.string.settings), onBackClick = onBackClick)
        SettingsActionItem(
            title = stringResource(R.string.share_app),
            iconRes = R.drawable.ic_share,
            onClick = { context.shareApp(shareMessage, shareTitle, noAppMessage) },
        )
        SettingsActionItem(
            title = stringResource(R.string.write_to_developers),
            iconRes = R.drawable.ic_support,
            onClick = { context.writeToDevelopers(supportEmail, supportSubject, supportBody, noAppMessage) },
        )
        SettingsActionItem(
            title = stringResource(R.string.user_agreement),
            iconRes = R.drawable.ic_chevron_right,
            onClick = { context.openAgreement(agreementUrl, noAppMessage) },
        )
    }
}

private fun Context.shareApp(message: String, chooserTitle: String, errorMessage: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    runCatching { startActivity(Intent.createChooser(sendIntent, chooserTitle)) }
        .onFailure { Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show() }
}

private fun Context.writeToDevelopers(
    email: String,
    subject: String,
    body: String,
    errorMessage: String,
) {
    val mailIntent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
    }
    runCatching { startActivity(mailIntent) }
        .onFailure { Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show() }
}

private fun Context.openAgreement(url: String, errorMessage: String) {
    runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
        .onFailure { Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show() }
}
