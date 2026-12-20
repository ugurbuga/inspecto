package com.ugurbuga.inspecto.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ugurbuga.inspecto.InspectoListDarkPreview
import com.ugurbuga.inspecto.InspectoListLightPreview
import com.ugurbuga.inspecto.ui.bottomsheets.FilterBottomSheetPreview
import com.ugurbuga.inspecto.ui.bottomsheets.SortBottomSheetPreview
import com.ugurbuga.inspecto.ui.components.HeaderStatsTablePreview
import com.ugurbuga.inspecto.ui.components.TransactionCardGet200Preview
import com.ugurbuga.inspecto.ui.detail.DetailRowPreview
import com.ugurbuga.inspecto.ui.detail.HeadersAndBodyShortDarkPreview
import com.ugurbuga.inspecto.ui.detail.HeadersAndBodyShortLightPreview
import com.ugurbuga.inspecto.ui.detail.HeadersAndBodyLongDarkPreview
import com.ugurbuga.inspecto.ui.detail.HeadersAndBodyLongLightPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailOverviewDarkPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailOverviewLightPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailRequestDarkPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailRequestLightPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailResponseDarkPreview
import com.ugurbuga.inspecto.ui.detail.InspectoDetailResponseLightPreview
import com.ugurbuga.inspecto.ui.detail.OverviewTabContentPreview

@Preview(name = "Inspecto List - Light")
@Composable
internal fun InspectoPreviews_InspectoListLightPreview() {
    InspectoListLightPreview()
}

@Preview(name = "Inspecto List - Dark")
@Composable
internal fun InspectoPreviews_InspectoListDarkPreview() {
    InspectoListDarkPreview()
}

@Preview(name = "Overview Tab - Light")
@Composable
internal fun InspectoPreviews_InspectoDetailOverviewLightPreview() {
    InspectoDetailOverviewLightPreview()
}

@Preview(name = "Overview Tab - Dark")
@Composable
internal fun InspectoPreviews_InspectoDetailOverviewDarkPreview() {
    InspectoDetailOverviewDarkPreview()
}

@Preview(name = "Request Tab - Light")
@Composable
internal fun InspectoPreviews_InspectoDetailRequestLightPreview() {
    InspectoDetailRequestLightPreview()
}

@Preview(name = "Request Tab - Dark")
@Composable
internal fun InspectoPreviews_InspectoDetailRequestDarkPreview() {
    InspectoDetailRequestDarkPreview()
}

@Preview(name = "Response Tab - Light")
@Composable
internal fun InspectoPreviews_InspectoDetailResponseLightPreview() {
    InspectoDetailResponseLightPreview()
}

@Preview(name = "Response Tab - Dark")
@Composable
internal fun InspectoPreviews_InspectoDetailResponseDarkPreview() {
    InspectoDetailResponseDarkPreview()
}

@Preview(name = "Headers And Body - Short JSON (Light)")
@Composable
internal fun InspectoPreviews_HeadersAndBodyShortLightPreview() {
    HeadersAndBodyShortLightPreview()
}

@Preview(name = "Headers And Body - Short JSON (Dark)")
@Composable
internal fun InspectoPreviews_HeadersAndBodyShortDarkPreview() {
    HeadersAndBodyShortDarkPreview()
}

@Preview(name = "Headers And Body - Long JSON (Light)")
@Composable
internal fun InspectoPreviews_HeadersAndBodyLongLightPreview() {
    HeadersAndBodyLongLightPreview()
}

@Preview(name = "Headers And Body - Long JSON (Dark)")
@Composable
internal fun InspectoPreviews_HeadersAndBodyLongDarkPreview() {
    HeadersAndBodyLongDarkPreview()
}

@Preview(name = "Transaction Card - Light")
@Composable
internal fun InspectoPreviews_TransactionCardPreview() {
    TransactionCardGet200Preview()
}

@Preview(name = "Header Stats Table - Light")
@Composable
internal fun InspectoPreviews_HeaderStatsTablePreview() {
    HeaderStatsTablePreview()
}

@Preview(name = "Filter Bottom Sheet - Light")
@Composable
internal fun InspectoPreviews_FilterBottomSheetPreview() {
    FilterBottomSheetPreview()
}

@Preview(name = "Sort Bottom Sheet - Light")
@Composable
internal fun InspectoPreviews_SortBottomSheetPreview() {
    SortBottomSheetPreview()
}

@Preview(name = "Detail Row - Light")
@Composable
internal fun InspectoPreviews_DetailRowPreview() {
    DetailRowPreview()
}

@Preview(name = "Overview Tab Content - Light")
@Composable
internal fun InspectoPreviews_OverviewTabContentPreview() {
    OverviewTabContentPreview()
}
