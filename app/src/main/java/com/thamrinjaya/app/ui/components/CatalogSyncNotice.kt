package com.thamrinjaya.app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.sp
import com.thamrinjaya.app.data.CatalogSync
import com.thamrinjaya.app.data.CatalogSyncStatus
import com.thamrinjaya.app.theme.Slate600

@Composable
fun CatalogSyncNotice(modifier: Modifier = Modifier) {
    val message = when (CatalogSync.status) {
        CatalogSyncStatus.Loading ->
            "Memuat pembaruan katalog; data lokal tetap tersedia."
        CatalogSyncStatus.Current ->
            "Katalog tersinkron dengan Admin."
        CatalogSyncStatus.BundledFallback ->
            "Pembaruan belum tersedia; katalog bawaan digunakan."
        CatalogSyncStatus.Stale ->
            "Pembaruan gagal; data katalog terakhir tetap digunakan."
    }

    Text(
        text = message,
        modifier = modifier.semantics {
            liveRegion = LiveRegionMode.Polite
        },
        color = Slate600,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
}
