package ir.arminniromandi.mybuilding.presentation.customUi

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun DialogText(
    text: String,
    size: Int = 14,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium.copy(fontSize = size.sp),
        color = color,
        modifier = Modifier.fillMaxWidth()
    )
}
