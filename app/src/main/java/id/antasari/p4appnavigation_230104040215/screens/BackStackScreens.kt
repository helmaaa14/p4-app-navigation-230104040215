package id.antasari.p4appnavigation_230104040215.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import id.antasari.p4appnavigation_230104040215.R
import id.antasari.p4appnavigation_230104040215.nav.Route

@Composable
fun StepScreen(
    navController: NavHostController,
    currentStep: Int,
    stackDepth: Int,
    onContinue: (() -> Unit)? = null,
    onClearToHome: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Icon(
            imageVector = Icons.Default.Layers,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.step_title, currentStep),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Progress Indicator
        LinearProgressIndicator(
            progress = { currentStep / 3f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "$currentStep / 3",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Description
        Text(
            text = if (currentStep < 3) {
                stringResource(R.string.step_desc, currentStep, stackDepth)
            } else {
                stringResource(R.string.step_final_desc)
            },
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Back Stack State Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.back_stack_state),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.stack_info, currentStep, stackDepth),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Action Button
        if (onContinue != null) {
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = stringResource(R.string.continue_step, currentStep + 1),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        } else if (onClearToHome != null) {
            Button(
                onClick = onClearToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text(
                    text = stringResource(R.string.clear_to_home),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun BackStackStep1Screen(navController: NavHostController) {
    StepScreen(
        navController = navController,
        currentStep = 1,
        stackDepth = 2, // Home + Step1
        onContinue = {
            navController.navigate(Route.BackStackStep2.path)
        }
    )
}

@Composable
fun BackStackStep2Screen(navController: NavHostController) {
    StepScreen(
        navController = navController,
        currentStep = 2,
        stackDepth = 3, // Home + Step1 + Step2
        onContinue = {
            navController.navigate(Route.BackStackStep3.path)
        }
    )
}

@Composable
fun BackStackStep3Screen(navController: NavHostController) {
    StepScreen(
        navController = navController,
        currentStep = 3,
        stackDepth = 4, // Home + Step1 + Step2 + Step3
        onClearToHome = {
            navController.navigate(Route.Home.path) {
                popUpTo(Route.Home.path) {
                    inclusive = false
                }
            }
        }
    )
}