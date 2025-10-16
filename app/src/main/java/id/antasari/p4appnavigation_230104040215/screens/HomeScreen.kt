package id.antasari.p4appnavigation_230104040215.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import id.antasari.p4appnavigation_230104040215.R
import id.antasari.p4appnavigation_230104040215.nav.Route

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = stringResource(R.string.home_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Menu Cards
        MenuCard(
            icon = Icons.Default.PlayArrow,
            title = stringResource(R.string.menu_start_activity),
            description = stringResource(R.string.menu_start_activity_desc),
            onClick = { navController.navigate(Route.ActivityA.path) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuCard(
            icon = Icons.Default.Send,
            title = stringResource(R.string.menu_send_data),
            description = stringResource(R.string.menu_send_data_desc),
            onClick = { navController.navigate(Route.ActivityC.path) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuCard(
            icon = Icons.Default.Layers,
            title = stringResource(R.string.menu_back_stack),
            description = stringResource(R.string.menu_back_stack_desc),
            onClick = { navController.navigate(Route.BackStackStep1.path) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuCard(
            icon = Icons.Default.Dashboard,
            title = stringResource(R.string.menu_activity_fragment),
            description = stringResource(R.string.menu_activity_fragment_desc),
            onClick = { navController.navigate(Route.Hub.path) }
        )
    }
}

@Composable
fun MenuCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Go",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}