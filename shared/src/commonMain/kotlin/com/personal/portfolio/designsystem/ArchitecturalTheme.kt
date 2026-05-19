package com.personal.portfolio.designsystem

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = ArchitecturalColors.Primary,
    onPrimary = ArchitecturalColors.OnPrimary,
    primaryContainer = ArchitecturalColors.PrimaryContainer,

    secondary = ArchitecturalColors.Secondary,
    onSecondary = ArchitecturalColors.OnSecondary,
    secondaryContainer = ArchitecturalColors.SecondaryContainer,

    tertiary = ArchitecturalColors.Tertiary,
    background = ArchitecturalColors.Surface,
    onBackground = ArchitecturalColors.OnSurface,
    surface = ArchitecturalColors.Surface,
    surfaceContainer = ArchitecturalColors.SurfaceContainer,
    surfaceContainerHigh = ArchitecturalColors.SurfaceContainerHigh,
    onSurface = ArchitecturalColors.OnSurface,
    onSurfaceVariant = ArchitecturalColors.OnSurfaceVariant,
    outline = ArchitecturalColors.Outline,
    error = ArchitecturalColors.Error
)

@Composable
fun ArchitecturalTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = ArchitecturalTypography,
        shapes = ArchitecturalShapes,
        content = content
    )
}