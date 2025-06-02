package dev.gonz.ipachart

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.gonz.ipachart.composable.ipachart.IPAChartScreen
import dev.gonz.ipachart.composable.phonemefiltering.PhonemeFilteringScreen
import dev.gonz.ipachart.domain.IPAChart
import dev.gonz.ipachart.domain.IPAChartImpl
import dev.gonz.ipachart.routing.IPAChartRoute
import dev.gonz.ipachart.routing.PhonemeFilteringRoute
import dev.gonz.ipachart.routing.Route
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val navController = rememberNavController()
    val ipaChart: IPAChart = remember { IPAChartImpl() }
    var currentRoute by remember { mutableStateOf<Route>(PhonemeFilteringRoute) }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar(modifier = Modifier.fillMaxWidth()) {
                    NavigationBarItem(
                        selected = currentRoute == PhonemeFilteringRoute,
                        onClick = {
                            if (currentRoute != PhonemeFilteringRoute) {
                                currentRoute = PhonemeFilteringRoute
                                navController.navigate(PhonemeFilteringRoute)
                            }
                        },
                        label = { Text("Fonemas") },
                        icon = { },
                    )
                    NavigationBarItem(
                        selected = currentRoute == IPAChartRoute,
                        onClick = {
                            if (currentRoute != IPAChartRoute) {
                                currentRoute = IPAChartRoute
                                navController.navigate(IPAChartRoute)
                            }
                        },
                        label = { Text("Carta AFI") },
                        icon = { },
                    )
                }
            }
        ) {
            NavHost(navController = navController, startDestination = PhonemeFilteringRoute) {
                composable<IPAChartRoute> {
                    IPAChartScreen(ipaChart = ipaChart)
                }
                composable<PhonemeFilteringRoute> {
                    PhonemeFilteringScreen(ipaChart = ipaChart)
                }
            }
        }
    }
}