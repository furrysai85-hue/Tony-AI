package com.tony.assistant

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tony.assistant.ui.theme.TonyBlack
import com.tony.assistant.ui.theme.TonyBorder
import com.tony.assistant.ui.theme.TonyCyan
import com.tony.assistant.ui.theme.TonyDeepBlue
import com.tony.assistant.ui.theme.TonyElectricBlue
import com.tony.assistant.ui.theme.TonySuccess
import com.tony.assistant.ui.theme.TonySurface
import com.tony.assistant.ui.theme.TonyTextPrimary
import com.tony.assistant.ui.theme.TonyTextSecondary
import com.tony.assistant.ui.theme.TonyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            TonyTheme {
                TonyFoundationScreen()
            }
        }
    }
}

@Composable
private fun TonyFoundationScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = TonyBlack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = stringResource(id = R.string.m0_milestone_label),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(id = R.string.app_name),
                    style = MaterialTheme.typography.displaySmall
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(id = R.string.m0_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }

            // Signature TONY Orb Preview (Canvas Animation)
            Box(
                modifier = Modifier.size(210.dp),
                contentAlignment = Alignment.Center
            ) {
                TonyOrbVisual()
            }

            // Real Device & Build Diagnostics Card (Zero Fake Data)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = TonySurface,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, TonyBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(TonySuccess)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(id = R.string.m0_status_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = TonyBorder)
                    Spacer(modifier = Modifier.height(12.dp))

                    InfoRow(label = "Package", value = BuildConfig.APPLICATION_ID)
                    InfoRow(label = "Version", value = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                    InfoRow(label = "Build Type", value = BuildConfig.BUILD_TYPE)
                    InfoRow(label = "Device", value = "${Build.MANUFACTURER} ${Build.MODEL}")
                    InfoRow(label = "Android OS", value = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(id = R.string.m0_next_step_note),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TonyTextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun TonyOrbVisual() {
    val infiniteTransition = rememberInfiniteTransition(label = "tony_orb_pulse")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val baseRadius = size.minDimension * 0.28f

        // Outer ambient halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    TonyCyan.copy(alpha = 0.28f),
                    TonyElectricBlue.copy(alpha = 0.14f),
                    TonyBlack.copy(alpha = 0f)
                ),
                center = center,
                radius = baseRadius * 2.1f * pulse
            ),
            radius = baseRadius * 2.1f * pulse,
            center = center
        )

        // Concentric thin energy ring
        drawCircle(
            color = TonyCyan.copy(alpha = 0.45f),
            radius = baseRadius * 1.38f * pulse,
            center = center,
            style = Stroke(width = 2.dp.toPx())
        )

        // Inner glowing orb core
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    TonyTextPrimary,
                    TonyCyan,
                    TonyElectricBlue,
                    TonyDeepBlue
                ),
                center = Offset(center.x - baseRadius * 0.2f, center.y - baseRadius * 0.25f),
                radius = baseRadius * 1.25f
            ),
            radius = baseRadius * (0.94f + (pulse - 0.88f) * 0.35f),
            center = center
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TonyTextSecondary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = TonyTextPrimary,
            textAlign = TextAlign.End
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF05070B)
@Composable
private fun TonyFoundationPreview() {
    TonyTheme {
        TonyFoundationScreen()
    }
}
