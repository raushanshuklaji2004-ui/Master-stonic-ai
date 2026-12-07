
package com.stonic.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.stonic.ai.core.preferences.StonicAppState
import com.stonic.ai.core.theme.MasterStonicTheme
import com.stonic.ai.ui.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val appState = remember { StonicAppState() }
            MasterStonicTheme(darkTheme = appState.isDarkTheme) {
                AppNavigation(appState = appState)
            }
        }
    }
}
