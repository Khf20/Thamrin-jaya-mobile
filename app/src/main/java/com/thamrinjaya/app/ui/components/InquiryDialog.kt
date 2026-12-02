package com.thamrinjaya.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.thamrinjaya.app.theme.*
import com.thamrinjaya.app.util.IntentUtils

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun InquirySheet(
    companyName: String,
    whatsappNumber: String,
    initialProduct: String = "",
    onDismissRequest: () -> Unit
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var companyOrBrand by remember { mutableStateOf("") }
    var productAndQty by remember(initialProduct) { mutableStateOf(initialProduct) }
    var notes by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Hubungi sales",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate900
            )
            Text(
                text = companyName,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Slate600,
                modifier = Modifier.padding(top = 2.dp)
            )
            Text(
                text = "Pesan akan disiapkan untuk dikirim melalui WhatsApp tim sales.",
                fontSize = 14.sp,
                color = Slate600,
                lineHeight = 20.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
            )

            InquiryTextField(
                label = "Nama lengkap *",
                placeholder = "Contoh: Budi Santoso",
                value = fullName,
                isError = showError && fullName.isBlank(),
                onValueChange = { fullName = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            InquiryTextField(
                label = "Nomor WhatsApp / HP *",
                placeholder = "0812-XXXX-XXXX",
                value = phone,
                keyboardType = KeyboardType.Phone,
                isError = showError && phone.isBlank(),
                onValueChange = { phone = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            InquiryTextField(
                label = "Nama perusahaan / merek",
                placeholder = "PT / CV / Brand Anda",
                value = companyOrBrand,
                onValueChange = { companyOrBrand = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            InquiryTextField(
                label = "Produk & perkiraan jumlah",
                placeholder = "Contoh: Folding Carton 5.000 pcs",
                value = productAndQty,
                onValueChange = { productAndQty = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            InquiryTextField(
                label = "Pertanyaan atau catatan spesifikasi",
                placeholder = "Dimensi, bahan, atau waktu pengiriman yang diinginkan",
                value = notes,
                singleLine = false,
                minLines = 3,
                onValueChange = { notes = it }
            )

            if (showError) {
                Text(
                    text = "Mohon lengkapi nama dan nomor WhatsApp.",
                    color = ErrorColor,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onDismissRequest,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = "Batal", color = Slate700)
                }

                Button(
                    onClick = {
                        if (fullName.isBlank() || phone.isBlank()) {
                            showError = true
                        } else {
                            keyboardController?.hide()
                            val message = buildString {
                                appendLine("Halo $companyName, saya ingin meminta informasi dan penawaran:")
                                appendLine("• Nama: $fullName")
                                appendLine("• Kontak/WA: $phone")
                                if (companyOrBrand.isNotBlank()) appendLine("• Perusahaan/Brand: $companyOrBrand")
                                if (productAndQty.isNotBlank()) appendLine("• Produk & Jumlah: $productAndQty")
                                if (notes.isNotBlank()) appendLine("• Catatan: $notes")
                                appendLine("\nMohon informasi produk dan penawaran. Terima kasih.")
                            }
                            IntentUtils.openWhatsApp(context, whatsappNumber, message)
                            onDismissRequest()
                        }
                    },
                    modifier = Modifier
                        .weight(1.5f)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Slate900)
                ) {
                    Text(
                        text = "Kirim via WhatsApp",
                        color = White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun InquiryTextField(
    label: String,
    placeholder: String,
    value: String,
    singleLine: Boolean = true,
    minLines: Int = 1,
    keyboardType: KeyboardType = KeyboardType.Text,
    isError: Boolean = false,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        placeholder = { Text(text = placeholder, fontSize = 14.sp, color = Slate400) },
        singleLine = singleLine,
        minLines = minLines,
        isError = isError,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Slate900,
            unfocusedBorderColor = Slate200,
            errorBorderColor = ErrorColor,
            focusedContainerColor = White,
            unfocusedContainerColor = White,
            errorContainerColor = ErrorBg
        )
    )
}
