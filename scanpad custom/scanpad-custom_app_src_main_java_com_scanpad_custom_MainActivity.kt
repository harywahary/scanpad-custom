package com.scanpad.custom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.FlashOff
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF0C1211)
private val Panel = Color(0xFF151E1C)
private val Muted = Color(0xFF8F9D98)
private val Mint = Color(0xFF9DF2C5)
private val White = Color(0xFFF4F7F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Mint,
                    background = Ink,
                    surface = Panel,
                    onPrimary = Ink,
                    onBackground = White,
                    onSurface = White
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Ink
                ) {
                    ScanPadHome()
                }
            }
        }
    }
}

@Composable
private fun ScanPadHome() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Ink)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp)
    ) {
        Spacer(Modifier.height(18.dp))
        TopBar()
        Spacer(Modifier.height(30.dp))

        Text(
            text = stringResource(R.string.home_title),
            color = White,
            fontSize = 31.sp,
            lineHeight = 37.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.home_subtitle),
            color = Muted,
            fontSize = 14.sp
        )
        Spacer(Modifier.height(23.dp))

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(Panel)
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ModeChip(stringResource(R.string.mode_document), selected = true, modifier = Modifier.weight(1f))
            ModeChip(stringResource(R.string.mode_id_card), selected = false, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(16.dp))

        CameraPreviewCard()
        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SecondaryAction(
                title = stringResource(R.string.import_photo),
                icon = Icons.Rounded.Image,
                modifier = Modifier.weight(1f)
            )
            SecondaryAction(
                title = stringResource(R.string.multi_page),
                icon = Icons.Rounded.Add,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.History, contentDescription = null, tint = Mint, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.recent_scans),
                color = White,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.weight(1f))
            Icon(Icons.Rounded.ArrowForward, contentDescription = stringResource(R.string.see_all), tint = Muted, modifier = Modifier.size(19.dp))
        }
        Spacer(Modifier.height(14.dp))
        RecentScanRow(
            title = stringResource(R.string.meeting_notes),
            detail = stringResource(R.string.meeting_notes_details),
            tint = Color(0xFFB8A7FF)
        )
        Spacer(Modifier.height(10.dp))
        RecentScanRow(
            title = stringResource(R.string.shopping_receipt),
            detail = stringResource(R.string.shopping_receipt_details),
            tint = Mint
        )
        Spacer(Modifier.height(22.dp))
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Mint),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Rounded.Description, contentDescription = null, tint = Ink, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(10.dp))
        Text("ScanPad", color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Panel),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Rounded.Settings, contentDescription = stringResource(R.string.settings), tint = Muted, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
private fun ModeChip(title: String, selected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(11.dp))
            .background(if (selected) Mint else Color.Transparent)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = if (selected) Ink else Muted,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun CameraPreviewCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(290.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF202C29))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 28.dp.toPx()
            val grid = Color(0xFF2A3935)
            var x = 0f
            while (x < size.width) {
                drawLine(grid, androidx.compose.ui.geometry.Offset(x, 0f), androidx.compose.ui.geometry.Offset(x, size.height), 1f)
                x += step
            }
            var y = 0f
            while (y < size.height) {
                drawLine(grid, androidx.compose.ui.geometry.Offset(0f, y), androidx.compose.ui.geometry.Offset(size.width, y), 1f)
                y += step
            }
        }

        DocumentOutline(
            modifier = Modifier
                .align(Alignment.Center)
                .size(width = 196.dp, height = 152.dp)
        )

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 19.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(stringResource(R.string.camera_preview_label), color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(5.dp))
            Text(stringResource(R.string.camera_preview_hint), color = White, fontSize = 12.sp)
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(38.dp).clip(CircleShape).background(Color(0x663B4A45)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.FlashOff, contentDescription = stringResource(R.string.flash_off), tint = White, modifier = Modifier.size(19.dp))
            }
            Spacer(Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .border(3.dp, Color.White, CircleShape)
                    .padding(5.dp)
                    .clip(CircleShape)
                    .background(Mint)
            )
            Spacer(Modifier.weight(1f))
            Box(
                modifier = Modifier.size(38.dp).clip(CircleShape).background(Color(0x663B4A45)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.MoreHoriz, contentDescription = stringResource(R.string.more_options), tint = White, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun DocumentOutline(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val stroke = 3.dp.toPx()
        val arm = 24.dp.toPx()
        val cornerColor = Mint
        val left = 2f
        val top = 2f
        val right = size.width - 2f
        val bottom = size.height - 2f

        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(left, top + arm), androidx.compose.ui.geometry.Offset(left, top), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(left, top), androidx.compose.ui.geometry.Offset(left + arm, top), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(right - arm, top), androidx.compose.ui.geometry.Offset(right, top), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(right, top), androidx.compose.ui.geometry.Offset(right, top + arm), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(left, bottom - arm), androidx.compose.ui.geometry.Offset(left, bottom), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(left, bottom), androidx.compose.ui.geometry.Offset(left + arm, bottom), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(right - arm, bottom), androidx.compose.ui.geometry.Offset(right, bottom), stroke)
        drawLine(cornerColor, androidx.compose.ui.geometry.Offset(right, bottom - arm), androidx.compose.ui.geometry.Offset(right, bottom), stroke)

        val paper = Path().apply {
            moveTo(size.width * 0.28f, size.height * 0.19f)
            lineTo(size.width * 0.7f, size.height * 0.23f)
            lineTo(size.width * 0.66f, size.height * 0.79f)
            lineTo(size.width * 0.31f, size.height * 0.75f)
            close()
        }
        drawPath(paper, color = Color(0x2248A779))
        drawLine(Color(0x668AD5AC), androidx.compose.ui.geometry.Offset(size.width * 0.38f, size.height * 0.39f), androidx.compose.ui.geometry.Offset(size.width * 0.60f, size.height * 0.41f), 1.5.dp.toPx())
        drawLine(Color(0x668AD5AC), androidx.compose.ui.geometry.Offset(size.width * 0.37f, size.height * 0.49f), androidx.compose.ui.geometry.Offset(size.width * 0.58f, size.height * 0.51f), 1.5.dp.toPx())
        drawLine(Color(0x668AD5AC), androidx.compose.ui.geometry.Offset(size.width * 0.36f, size.height * 0.59f), androidx.compose.ui.geometry.Offset(size.width * 0.53f, size.height * 0.61f), 1.5.dp.toPx())
    }
}

@Composable
private fun SecondaryAction(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .background(Panel)
            .padding(horizontal = 13.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = Mint, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(title, color = White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun RecentScanRow(title: String, detail: String, tint: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(17.dp))
            .background(Panel)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(tint.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Rounded.Description, contentDescription = null, tint = tint, modifier = Modifier.size(21.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, color = White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(3.dp))
            Text(detail, color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.Rounded.MoreHoriz, contentDescription = stringResource(R.string.recent_document_options), tint = Muted, modifier = Modifier.size(21.dp))
    }
}
