package com.personal.portfolio.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.personal.portfolio.designsystem.ArchitecturalTheme

@Composable
fun DsPrimaryButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.small
    ) {
        Text(text)
    }
}

@Composable
fun DsSecondaryButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.small,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
    ) {
        Text(text)
    }
}

@Composable
fun DsGhostButton(
    text: String,
    onClick: () -> Unit
) {
    TextButton(onClick = onClick) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}

@Preview
@Composable
fun DsButtonsPreview() {
    ArchitecturalTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DsPrimaryButton(text = "Primary Button", onClick = {})
                DsPrimaryButton(text = "Primary Disabled", onClick = {}, enabled = false)
                DsSecondaryButton(text = "Secondary Button", onClick = {})
                DsSecondaryButton(text = "Secondary Disabled", onClick = {}, enabled = false)
                DsGhostButton(text = "Ghost Button", onClick = {})
            }
        }
    }
}
