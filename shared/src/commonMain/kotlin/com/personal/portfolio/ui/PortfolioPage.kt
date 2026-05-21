package com.personal.portfolio.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.personal.portfolio.designsystem.ArchitecturalSpacing
import com.personal.portfolio.designsystem.ArchitecturalTheme
import org.jetbrains.compose.resources.painterResource
import portfolio.shared.generated.resources.Res
import portfolio.shared.generated.resources.cat

@Composable
fun PortfolioPage() {
    ArchitecturalTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
        ) {
            TopNavigation()
            HeroSection()
            StatsSection()
            ArchitectureSection()
            CtaSection()
            FooterSection()
        }
    }
}

@Composable
private fun TopNavigation() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.92f))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            )
            .padding(horizontal = ArchitecturalSpacing.desktopMargin),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            DsCircleImage(
                painter = painterResource(Res.drawable.cat),
                contentDescription = "avatar",
                size = 48
            )
            Spacer(Modifier.width(ArchitecturalSpacing.md))
            Column {
                Text(
                    text = "Shcherbakov Anton",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(ArchitecturalSpacing.xs))
                Text(
                    text = "Kotlin Multiplatform Expert",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Normal
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(28.dp)) {
            NavItem("Home", selected = true)
            NavItem("Projects")
            NavItem("Articles")
            NavItem("Contact")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.sm)) {
            OutlinedButton(
                onClick = {},
                shape = CircleShape,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.secondary
                )
            ) {
                Text(
                    text = "Download Resume",
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Button(
                onClick = {},
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text(
                    text = "Get in Touch",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun NavItem(
    text: String,
    selected: Boolean = false
) {
    Text(
        text = text,
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
    )
}

@Composable
private fun HeroSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = ArchitecturalSpacing.desktopMargin,
                vertical = 96.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(64.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.lg)
        ) {
            StatusBadge("AVAILABLE FOR KMP PROJECTS")

            Text(
                text = "Building the Future of Mobile with Kotlin Multiplatform.",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Android Developer specializing in high-performance, cross-platform applications. I craft architectural excellence using Jetpack Compose and KMP technologies.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.md)) {
                Button(
                    onClick = {},
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.height(56.dp)
                ) {
                    Text(
                        text = "View My Work",
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = {},
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    ),
                    modifier = Modifier.height(56.dp)
                ) {
                    Text(
                        text = "Download Resume",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        KmpVisualizer(
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun KmpVisualizer(
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.widthIn(max = 480.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Shared Logic (KMP)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "100% SHARED",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        shape = CircleShape
                    )
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                        shape = CircleShape
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        Spacer(Modifier.height(ArchitecturalSpacing.lg))

        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))

        Spacer(Modifier.height(ArchitecturalSpacing.lg))

        ProgressBar(
            brush = Brush.horizontalGradient(
                listOf(
                    MaterialTheme.colorScheme.primary,
                    MaterialTheme.colorScheme.tertiary
                )
            )
        )

        Spacer(Modifier.height(ArchitecturalSpacing.lg))

        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.md)) {
            ModuleCard(
                title = "Domain",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            ModuleCard(
                title = "Data",
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(ArchitecturalSpacing.md))

        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.md)) {
            ModuleCard(
                title = "Network",
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f)
            )
            ModuleCard(
                title = "Storage",
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(ArchitecturalSpacing.xl))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            PlatformCircle("iOS")
            PlatformCircle("Android")
            PlatformCircle("Desktop")
        }
    }
}

@Composable
private fun ModuleCard(
    title: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = MaterialTheme.shapes.small
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.1f),
                shape = MaterialTheme.shapes.small
            )
            .padding(ArchitecturalSpacing.md)
    ) {
        Text(
            text = title,
            color = color,
            style = MaterialTheme.typography.labelSmall
        )

        Spacer(Modifier.height(ArchitecturalSpacing.xs))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(color.copy(alpha = 0.2f), CircleShape)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(color, CircleShape)
            )
        }
    }
}

@Composable
private fun PlatformCircle(text: String) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = CircleShape
            )
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.background,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun StatsSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5f))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
            )
            .padding(
                horizontal = ArchitecturalSpacing.desktopMargin,
                vertical = ArchitecturalSpacing.xxl
            ),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem("5+", "Years Experience")
        StatItem("12", "Apps Launched")
        StatItem("30k+", "GitHub Stars")
        StatItem("4", "KMP Modules")
    }
}

@Composable
private fun StatItem(
    value: String,
    label: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ArchitectureSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = ArchitecturalSpacing.desktopMargin,
                vertical = 120.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Architecture Focus",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(Modifier.height(ArchitecturalSpacing.md))

        Box(
            modifier = Modifier
                .width(96.dp)
                .height(4.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
        )

        Spacer(Modifier.height(80.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.lg)) {
            ArchitectureCard(
                title = "Multi-Module",
                description = "Scale-ready architecture utilizing Clean Architecture principles and shared domain logic for enterprise applications.",
                color = MaterialTheme.colorScheme.primary,
                chips = listOf("Gradle", "Hilt"),
                modifier = Modifier.weight(1f)
            )

            ArchitectureCard(
                title = "Modern UI",
                description = "Crafting fluid, declarative UIs with Jetpack Compose and Compose Multiplatform for seamless cross-platform experiences.",
                color = MaterialTheme.colorScheme.tertiary,
                chips = listOf("Compose", "Skia"),
                modifier = Modifier.weight(1f).padding(top = 48.dp)
            )

            ArchitectureCard(
                title = "High Perf",
                description = "Optimizing runtime efficiency using Coroutines for asynchronous flows and Kotlin Serialization for data processing.",
                color = MaterialTheme.colorScheme.primaryContainer,
                chips = listOf("Coroutines", "Ktor"),
                modifier = Modifier.weight(1f).padding(top = 96.dp)
            )
        }
    }
}

@Composable
private fun ArchitectureCard(
    title: String,
    description: String,
    color: Color,
    chips: List<String>,
    modifier: Modifier = Modifier
) {
    GlassCard(modifier = modifier) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(
                    color = color.copy(alpha = 0.1f),
                    shape = MaterialTheme.shapes.medium
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = color,
                        shape = MaterialTheme.shapes.small
                    )
            )
        }

        Spacer(Modifier.height(ArchitecturalSpacing.xl))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(Modifier.height(ArchitecturalSpacing.md))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(ArchitecturalSpacing.lg))

        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.xs)) {
            chips.forEach { chip ->
                Chip(text = chip)
            }
        }
    }
}

@Composable
private fun CtaSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(
                horizontal = ArchitecturalSpacing.desktopMargin,
                vertical = 120.dp
            ),
        contentAlignment = Alignment.Center
    ) {
        GlassCard(
            modifier = Modifier.widthIn(max = 800.dp)
        ) {
            Column(
                modifier = Modifier.padding(ArchitecturalSpacing.xl),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Let's build something remarkable.",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(ArchitecturalSpacing.lg))

                Text(
                    text = "Ready to take your mobile product to the next level with Kotlin Multiplatform? I'm currently open for consulting and lead engineering roles.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(ArchitecturalSpacing.xl))

                Button(
                    onClick = {},
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.height(64.dp)
                ) {
                    Text(
                        text = "Start a Conversation",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(
                horizontal = ArchitecturalSpacing.desktopMargin,
                vertical = ArchitecturalSpacing.xxl
            )
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.xxl)) {
            FooterColumn(
                title = "KMP Expert",
                items = listOf(
                    "Architecting the future of mobile development with Kotlin Multiplatform."
                )
            )

            FooterColumn("Connect", listOf("Github", "LinkedIn", "Twitter"))
            FooterColumn("Legal", listOf("Privacy Policy", "Terms of Service"))
            FooterColumn("Newsletter", listOf("email@address.com", "Subscribe"))
        }

        Spacer(Modifier.height(ArchitecturalSpacing.xl))

        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.1f))

        Spacer(Modifier.height(ArchitecturalSpacing.lg))

        Text(
            text = "© 2024 Kotlin Multiplatform Architect. Built with Compose & KMP.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun FooterColumn(
    title: String,
    items: List<String>
) {
    Column(
        modifier = Modifier.width(220.dp),
        verticalArrangement = Arrangement.spacedBy(ArchitecturalSpacing.sm)
    ) {
        Text(
            text = title,
            color = if (title == "KMP Expert") {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            style = if (title == "KMP Expert") {
                MaterialTheme.typography.headlineSmall
            } else {
                MaterialTheme.typography.labelSmall
            },
            fontWeight = FontWeight.Bold
        )

        items.forEach { item ->
            Text(
                text = item,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatusBadge(text: String) {
    Row(
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = CircleShape
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = CircleShape
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
        )

        Spacer(Modifier.width(ArchitecturalSpacing.xs))

        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun Chip(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.small
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

@Composable
private fun ProgressBar(
    brush: Brush
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(12.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = CircleShape
            )
            .clip(CircleShape)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .background(brush)
        )
    }
}

@Composable
private fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .background(
                color = Color.White.copy(alpha = 0.03f),
                shape = MaterialTheme.shapes.large
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.10f),
                shape = MaterialTheme.shapes.large
            )
            .padding(ArchitecturalSpacing.xl),
        content = content
    )
}

@Preview(
    showBackground = true,
)
@Composable
fun TopNavigationPreview() {
    ArchitecturalTheme {
        Surface {
            TopNavigation()
        }
    }
}
