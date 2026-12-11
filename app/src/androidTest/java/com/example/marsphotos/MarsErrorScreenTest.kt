package com.example.marsphotos
import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.marsphotos.ui.screens.*
import org.junit.Rule
import org.junit.Test
class MarsErrorScreenTest {
    @get:Rule val rule=createAndroidComposeRule<ComponentActivity>()
    @Test fun retryInvokesCallbackAndUpdatesScreen() {
        rule.setContent {
            var state: MarsUiState by remember { mutableStateOf(MarsUiState.Error) }
            MaterialTheme { HomeScreen(state, retryAction={state=MarsUiState.Success(emptyList())}) }
        }
        rule.onNodeWithText("Повторить").performClick()
        rule.onNodeWithText("Нет фотографий").assertIsDisplayed()
    }
}
