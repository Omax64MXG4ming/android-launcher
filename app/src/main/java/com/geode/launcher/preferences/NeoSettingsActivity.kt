package com.geode.launcher.preferences

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedDispatcher
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import com.geode.launcher.R
import com.geode.launcher.preferences.components.OptionsButton
import com.geode.launcher.preferences.components.OptionsGroup
import com.geode.launcher.preferences.components.SettingsCard
import com.geode.launcher.ui.theme.GeodeLauncherTheme
import com.geode.launcher.ui.theme.LocalTheme
import com.geode.launcher.ui.theme.Theme
import com.geode.launcher.utils.PreferenceUtils

class NeoSettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val themeOption by PreferenceUtils.useIntPreference(
                PreferenceUtils.Key.THEME
            )

            val theme = Theme.fromInt(themeOption)

            val backgroundOption by PreferenceUtils.useBooleanPreference(
                PreferenceUtils.Key.BLACK_BACKGROUND
            )

            val dynamicColorOption by PreferenceUtils.useBooleanPreference(
                PreferenceUtils.Key.DISABLE_USER_THEME
            )

            CompositionLocalProvider(LocalTheme provides theme) {
                GeodeLauncherTheme(
                    theme = theme,
                    blackBackground = backgroundOption,
                    dynamicColor = !dynamicColorOption
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        NeoSettingsScreen(onBackPressedDispatcher)
                    }
                }
            }
        }
    }
}

@Composable
fun NeoSettingsScreen(
    onBackPressedDispatcher: OnBackPressedDispatcher?
) {
    val context = androidx.compose.ui.platform.LocalContext.current()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
  
    Scaffold(
        modifier = Modifier.nestedScroll(
            scrollBehavior.nestedScrollConnection
        ),
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onBackPressedDispatcher?.onBackPressed()
                        }
                    ) {
                        Icon(
                            painterResource(R.drawable.icon_arrow_back),
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text("Neo PS Settings")
                },
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.topAppBarColors(
                    MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OptionsGroup("Neo PS") {

                OptionsButton(
                    title = "Neo PS Website",
                    description = "Visit the Neo PS website"
                ) {
                    val context = androidx.compose.ui.platform.LocalContext.current
                    openExternalLink(
                        context,
                        "https://neops.x10.mx/"
                    )
                }

                OptionsButton(
                    title = "Neo PS Dashboard",
                    description = "Open your Neo PS dashboard"
                ) {
                    val context = androidx.compose.ui.platform.LocalContext.current
                    openExternalLink(
                        context,
                        "https://neops.x10.mx/dashboard"
    
                    )
                }
            }

            OptionsGroup("Launcher") {

                SettingsCard(
                    title = "Example setting",
                    preferenceKey = PreferenceUtils.Key.DEVELOPER_MODE
                )
            }
        }
    }
}
