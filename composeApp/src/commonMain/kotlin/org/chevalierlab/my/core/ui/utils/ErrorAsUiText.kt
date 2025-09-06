package org.chevalierlab.my.core.ui.utils

import mychevamobile.composeapp.generated.resources.*
import org.chevalierlab.my.core.network.utils.DataError

fun DataError.asUiText(): UiText {
    return when (this) {
        DataError.Remote.REQUEST_TIMEOUT -> UiText.CmpStringResource(
            Res.string.the_request_timed_out
        )

        DataError.Remote.TOO_MANY_REQUESTS -> UiText.CmpStringResource(
            Res.string.youve_hit_your_rate_limit
        )

        DataError.Remote.NO_INTERNET -> UiText.CmpStringResource(
            Res.string.no_internet
        )

        DataError.Remote.SERIALIZATION -> UiText.CmpStringResource(
            Res.string.error_serialization
        )

        DataError.Remote.UNKNOWN -> UiText.CmpStringResource(
            Res.string.unknown_error
        )

        DataError.Local.UNKNOWN -> UiText.CmpStringResource(
            Res.string.unknown_error
        )

        DataError.Remote.SERVER -> UiText.CmpStringResource(
            Res.string.server_error
        )

        DataError.Remote.NOT_FOUND -> UiText.CmpStringResource(
            Res.string.not_found
        )

        DataError.Remote.BAD_REQUEST -> UiText.CmpStringResource(
            Res.string.bad_request
        )

        DataError.Remote.UNAUTHORIZED -> UiText.CmpStringResource(
            Res.string.unauthorized
        )

        DataError.Local.DISK_FULL -> UiText.CmpStringResource(
            Res.string.error_disk_full
        )
    }
}