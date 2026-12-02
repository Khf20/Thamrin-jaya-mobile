package com.thamrinjaya.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.thamrinjaya.app.R
import com.thamrinjaya.app.data.ThamrinJayaData
import com.thamrinjaya.app.model.Company
import com.thamrinjaya.app.theme.*
import com.thamrinjaya.app.ui.components.CatalogSyncNotice
import com.thamrinjaya.app.ui.components.MainTopBar
import com.thamrinjaya.app.util.IntentUtils
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onNavigateToCompany: (Company, tab: Int) -> Unit,
    onOpenMenu: () -> Unit
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val darkTheme = isSystemInDarkTheme()
    val heroBackgroundColor = if (darkTheme) Color(0xFF18181B) else Slate900
    val heroForegroundColor = if (darkTheme) Color(0xFFF4F4F5) else Color.White
    val heroSupportingTextColor =
        if (darkTheme) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFD4D4D8)
    val heroActionBackgroundColor = Color.White
    val heroActionForegroundColor = Color(0xFF18181B)

    Scaffold(
        topBar = {
            MainTopBar(
                title = ThamrinJayaData.HOLDING_NAME,
                subtitle = "Enam unit bisnis",
                logoResId = R.drawable.logo_thamrin_jaya,
                subtitleColor = GroupAccent,
                onMenuClick = onOpenMenu
            )
        },
        containerColor = PageBackground
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                CatalogSyncNotice()
            }

            // Hero v2 — kartu hitam
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(heroBackgroundColor)
                        .padding(20.dp)
                ) {
                    Column {
                        Text(
                            text = "Satu grup. Banyak kemungkinan.",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = heroForegroundColor,
                            letterSpacing = 0.2.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = ThamrinJayaData.HOLDING_SLOGAN,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = heroForegroundColor,
                            lineHeight = 34.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = ThamrinJayaData.HOLDING_OVERVIEW,
                            fontSize = 14.sp,
                            color = heroSupportingTextColor,
                            lineHeight = 20.sp
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(heroActionBackgroundColor)
                                .clickable {
                                    coroutineScope.launch {
                                        listState.animateScrollToItem(1)
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Lihat unit bisnis",
                                    color = heroActionForegroundColor,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = heroActionForegroundColor,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                    }
                }
            }

            // Section: Direktori 6 Unit Bisnis
            item {
                SectionHeader(
                    overline = "Direktori",
                    overlineColor = GroupAccent,
                    title = "Pilih unit bisnis"
                )
            }

            item {
                Column {
                    ThamrinJayaData.companies.forEachIndexed { index, company ->
                        CompanyDirectoryRow(
                            company = company,
                            onOpenProfile = { onNavigateToCompany(company, 0) }
                        )
                        if (index < ThamrinJayaData.companies.lastIndex) {
                            HorizontalDivider(color = Slate200)
                        }
                    }
                }
            }

            // Section: Kantor Pusat
            item {
                Column {
                    SectionHeader(
                        overline = "Informasi grup",
                        overlineColor = GroupAccent,
                        title = "Thamrin Jaya Group"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column {
                        HoldingInfoRow(
                            icon = Icons.Default.LocationOn,
                            label = "Lokasi kantor pusat",
                            value = "Belum dikonfirmasi",
                            showChevron = false,
                            onClick = null
                        )
                        if (ThamrinJayaData.HOLDING_PHONE.isNotBlank()) {
                            HorizontalDivider(color = Slate200)
                            HoldingInfoRow(
                                icon = Icons.Default.Phone,
                                label = "Telepon",
                                value = ThamrinJayaData.HOLDING_PHONE,
                                showChevron = true,
                                onClick = {
                                    IntentUtils.openDialer(context, ThamrinJayaData.HOLDING_PHONE)
                                }
                            )
                        }
                        if (ThamrinJayaData.HOLDING_EMAIL.isNotBlank()) {
                            HorizontalDivider(color = Slate200)
                            HoldingInfoRow(
                                icon = Icons.Default.Email,
                                label = "Email",
                                value = ThamrinJayaData.HOLDING_EMAIL,
                                showChevron = true,
                                onClick = {
                                    IntentUtils.openEmail(
                                        context,
                                        ThamrinJayaData.HOLDING_EMAIL,
                                        "Inquiry Thamrin Jaya Group"
                                    )
                                }
                            )
                        }
                        if (
                            ThamrinJayaData.HOLDING_PHONE.isBlank() &&
                            ThamrinJayaData.HOLDING_EMAIL.isBlank()
                        ) {
                            HorizontalDivider(color = Slate200)
                            HoldingInfoRow(
                                icon = Icons.Default.Phone,
                                label = "Kontak kantor pusat",
                                value = "Belum dikonfirmasi",
                                showChevron = false,
                                onClick = null
                            )
                        }
                        if (ThamrinJayaData.HOLDING_HOURS.isNotBlank()) {
                            HorizontalDivider(color = Slate200)
                            HoldingInfoRow(
                                icon = Icons.Default.Schedule,
                                label = "Jam operasional",
                                value = ThamrinJayaData.HOLDING_HOURS,
                                showChevron = false,
                                onClick = null
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    overline: String,
    overlineColor: Color,
    title: String,
    subtitle: String? = null
) {
    Column {
        Text(
            text = overline.lowercase().replaceFirstChar { it.titlecase() },
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = overlineColor,
            letterSpacing = 0.2.sp
        )
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Slate900,
            modifier = Modifier.padding(top = 2.dp)
        )
        if (subtitle != null) {
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = Slate600,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
private fun CompanyDirectoryRow(
    company: Company,
    onOpenProfile: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClickLabel = "Buka profil ${company.name}",
                role = Role.Button,
                onClick = onOpenProfile
            )
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = company.logoResId),
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = company.name,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate900
            )
            Text(
                text = company.category,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = brandAccentForeground(company.accentColor)
            )
            Text(
                text = company.description,
                fontSize = 13.sp,
                color = Slate600,
                lineHeight = 18.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Slate500,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = company.area,
                    fontSize = 12.sp,
                    color = Slate500
                )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = Slate500
        )
    }
}

@Composable
private fun HoldingInfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    showChevron: Boolean,
    onClick: (() -> Unit)?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (onClick != null) GroupAccent else Slate500,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Slate900
            )
            Text(
                text = value,
                fontSize = 13.sp,
                color = Slate600
            )
        }
        if (showChevron) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = Slate400,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
