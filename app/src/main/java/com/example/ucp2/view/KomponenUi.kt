package com.example.ucp2.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ucp2.ui.theme.*
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs

/* Header atas: logo/judul di kiri, aksi di kanan */
@Composable
fun HeaderApp(
    judul: String,
    onKembali: (() -> Unit)? = null,
    aksi: @Composable (() -> Unit)? = null
) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(HeaderBg)
            .statusBarsPadding()
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onKembali != null) {
                TombolOutline("Kembali", onKembali, kecil = true)
                Spacer(Modifier.width(12.dp))
            }
            Text(
                judul,
                color = TeksUtama,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                letterSpacing = 0.5.sp,
                maxLines = 1,
                modifier = Modifier.weight(1f)
            )
            aksi?.invoke()
        }
        HorizontalDivider(color = BorderColor)
    }
}

@Composable
fun TombolUtama(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Oranye,
            contentColor = Color.White,
            disabledContainerColor = Oranye.copy(alpha = 0.35f),
            disabledContentColor = Color.White.copy(alpha = 0.6f)
        ),
        modifier = modifier.height(48.dp)
    ) {
        if (loading) {
            CircularProgressIndicator(Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
        } else {
            Text(teks, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TombolOutline(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    kecil: Boolean = false,
    warna: Color = TeksUtama,
    warnaBorder: Color = BorderColor
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, warnaBorder),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = warna),
        contentPadding = if (kecil) PaddingValues(horizontal = 14.dp, vertical = 0.dp)
        else ButtonDefaults.ContentPadding,
        modifier = modifier.height(if (kecil) 36.dp else 48.dp)
    ) {
        Text(teks, fontSize = if (kecil) 13.sp else 14.sp)
    }
}

@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = InputBg,
    unfocusedContainerColor = InputBg,
    focusedBorderColor = Oranye,
    unfocusedBorderColor = BorderColor,
    focusedTextColor = TeksUtama,
    unfocusedTextColor = TeksUtama,
    cursorColor = Oranye,
    focusedLabelColor = Oranye,
    unfocusedLabelColor = TeksRedup,
    focusedPlaceholderColor = TeksRedup,
    unfocusedPlaceholderColor = TeksRedup
)

/* Latar kartu: gradasi navy + garis tepi tipis */
fun Modifier.latarKartu(bentuk: Shape): Modifier = this
    .background(Brush.linearGradient(listOf(CardStart, CardEnd)), bentuk)
    .border(1.dp, BorderColor, bentuk)

/* Lencana kecil (HOT / POPULER / RISING) berdasarkan jenis hewan */
@Composable
fun LencanaJenis(jenis: String, modifier: Modifier = Modifier) {
    if (jenis.isBlank()) return
    val warna = listOf(Oranye, HijauBadge, BiruBadge)[abs(jenis.lowercase().hashCode()) % 3]
    Text(
        jenis.uppercase(),
        color = Color.White,
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraBold,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
            .widthIn(max = 120.dp)
            .background(warna, RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

fun inisial(teks: String): String = teks.trim().firstOrNull()?.uppercase() ?: "?"

fun formatRupiah(harga: Int?): String =
    "Rp " + NumberFormat.getInstance(Locale("id", "ID")).format(harga ?: 0)
