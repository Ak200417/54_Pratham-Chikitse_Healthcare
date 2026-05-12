package com.example.project54

import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FlashOn
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.project54.ui.theme.Project54Theme
import kotlin.math.absoluteValue

class MainActivity : ComponentActivity() {
    private lateinit var ttsManager: TtsManager
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setOnExitAnimationListener { splashScreenView ->
            splashScreenView.view.animate()
                .alpha(0f)
                .scaleX(1.04f)
                .scaleY(1.04f)
                .setDuration(280L)
                .setInterpolator(DecelerateInterpolator(1.6f))
                .withEndAction { splashScreenView.remove() }
                .start()
        }
        super.onCreate(savedInstanceState)
        ttsManager = TtsManager(this)
        enableEdgeToEdge()

        setContent {
            Project54Theme {
                PrathamChikitseApp(
                    navController = rememberNavController(),
                    ttsManager = ttsManager,
                    viewModel = viewModel
                )
            }
        }
    }

    override fun onDestroy() {
        ttsManager.shutdown()
        super.onDestroy()
    }
}

private fun openDialer(context: android.content.Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL, "tel:$phoneNumber".toUri())
    runCatching {
        context.startActivity(intent)
    }.onFailure {
        Toast.makeText(context, "No phone app found on this device.", Toast.LENGTH_SHORT).show()
    }
}

private fun openMapSearch(context: android.content.Context, query: String) {
    val encodedQuery = android.net.Uri.encode(query)
    val intent = Intent(Intent.ACTION_VIEW, "geo:0,0?q=$encodedQuery".toUri())
    runCatching {
        context.startActivity(intent)
    }.onFailure {
        Toast.makeText(context, "No maps app found. Search: $query", Toast.LENGTH_LONG).show()
    }
}

private fun shareEmergencyStatus(context: android.content.Context) {
    val message = "Emergency help may be needed. I am using Pratham Chikitse for first-aid steps. Please call me, call 108 if urgent, and ask me to share my live location."
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, "Share emergency status"))
    }.onFailure {
        Toast.makeText(context, "No sharing app found on this device.", Toast.LENGTH_SHORT).show()
    }
}

private fun navRouteRank(route: String?): Int {
    return when (route?.substringBefore("/")) {
        "home" -> 0
        "hospitals" -> 1
        "plan" -> 2
        "kit" -> 3
        "detail" -> 4
        else -> 0
    }
}

private fun isTopLevelRoute(route: String?): Boolean {
    return route?.substringBefore("/") in setOf("home", "hospitals", "plan", "kit")
}

private fun isForwardNavigation(fromRoute: String?, toRoute: String?): Boolean {
    return navRouteRank(toRoute) >= navRouteRank(fromRoute)
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
private fun PrathamChikitseApp(
    navController: NavHostController,
    ttsManager: TtsManager,
    viewModel: MainViewModel
) {
    var appVisible by remember { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route?.substringBefore("/") ?: "home"
    val showBottomNav = isTopLevelRoute(currentRoute)
    val isEnglish by viewModel.isEnglishSelected.collectAsState()

    LaunchedEffect(Unit) {
        appVisible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AnimatedVisibility(
            visible = appVisible,
            enter = fadeIn(tween(520, easing = FastOutSlowInEasing)) +
                slideInVertically(tween(640, easing = FastOutSlowInEasing)) { it / 14 } +
                scaleIn(tween(640, easing = FastOutSlowInEasing), initialScale = 0.975f)
        ) {
            Scaffold(
                contentWindowInsets = WindowInsets(0.dp),
                containerColor = Color.Transparent,
                bottomBar = {
                    AnimatedVisibility(
                        visible = showBottomNav,
                        enter = fadeIn(tween(180, easing = FastOutSlowInEasing)) +
                            slideInVertically(tween(260, easing = FastOutSlowInEasing)) { it / 2 },
                        exit = fadeOut(tween(120, easing = FastOutSlowInEasing)) +
                            slideOutVertically(tween(180, easing = FastOutSlowInEasing)) { it / 2 }
                    ) {
                        BottomNav(navController, currentRoute, isEnglish)
                    }
                }
            ) { shellPadding ->
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(shellPadding),
                    enterTransition = {
                        val forward = isForwardNavigation(
                            initialState.destination.route,
                            targetState.destination.route
                        )
                        fadeIn(tween(220, delayMillis = 30, easing = FastOutSlowInEasing)) +
                            slideInHorizontally(tween(320, easing = FastOutSlowInEasing)) {
                                if (forward) it / 12 else -it / 12
                            }
                    },
                    exitTransition = {
                        val forward = isForwardNavigation(
                            initialState.destination.route,
                            targetState.destination.route
                        )
                        fadeOut(tween(180, easing = FastOutSlowInEasing)) +
                            slideOutHorizontally(tween(260, easing = FastOutSlowInEasing)) {
                                if (forward) -it / 18 else it / 18
                            }
                    },
                    popEnterTransition = {
                        val forward = isForwardNavigation(
                            initialState.destination.route,
                            targetState.destination.route
                        )
                        fadeIn(tween(220, delayMillis = 30, easing = FastOutSlowInEasing)) +
                            slideInHorizontally(tween(320, easing = FastOutSlowInEasing)) {
                                if (forward) it / 12 else -it / 12
                            }
                    },
                    popExitTransition = {
                        val forward = isForwardNavigation(
                            initialState.destination.route,
                            targetState.destination.route
                        )
                        fadeOut(tween(180, easing = FastOutSlowInEasing)) +
                            slideOutHorizontally(tween(260, easing = FastOutSlowInEasing)) {
                                if (forward) -it / 18 else it / 18
                            }
                    }
                ) {
                    composable("home") { HomeScreen(navController, viewModel) }
                    composable("detail/{emergencyId}") { entry ->
                        val id = entry.arguments?.getString("emergencyId")?.toIntOrNull()
                        val detailIsEnglish by viewModel.isEnglishSelected.collectAsState()
                        EmergencyData.emergencies.firstOrNull { it.id == id }?.let {
                            DetailScreen(it, ttsManager, navController, detailIsEnglish)
                        }
                    }
                    composable("hospitals") { HospitalFinderScreen(navController, viewModel) }
                    composable("plan") { RescuePlanScreen(navController, viewModel) }
                    composable("kit") { FirstAidKitScreen(navController, viewModel) }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController, viewModel: MainViewModel) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isEnglish by viewModel.isEnglishSelected.collectAsState()
    val emergencies by viewModel.filteredEmergencies.collectAsState(initial = EmergencyData.emergencies)
    val context = LocalContext.current
    val gridState = rememberLazyGridState()
    val isHeroCollapsed by remember {
        derivedStateOf {
            gridState.firstVisibleItemIndex > 0 || gridState.firstVisibleItemScrollOffset > 36
        }
    }
    val backgroundHeight by animateDpAsState(
        targetValue = if (isHeroCollapsed) 150.dp else 280.dp,
        animationSpec = tween(340, easing = FastOutSlowInEasing),
        label = "homeBackgroundHeight"
    )

    AppBackground(topBandHeight = backgroundHeight) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            val horizontalPadding = if (maxWidth > 720.dp) 36.dp else 18.dp
            val gridMin = if (maxWidth > 720.dp) 210.dp else 158.dp

            Column(modifier = Modifier.fillMaxSize()) {
                EmergencyHero(
                    isEnglish = isEnglish,
                    horizontalPadding = horizontalPadding,
                    collapsed = isHeroCollapsed,
                    onLanguageClick = viewModel::toggleLanguage,
                    onCall = {
                        openDialer(context, Constants.EMERGENCY_NUMBER)
                    }
                )

                SearchPanel(
                    searchQuery = searchQuery,
                    isEnglish = isEnglish,
                    horizontalPadding = horizontalPadding,
                    onSearchQueryChange = viewModel::onSearchQueryChange
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = horizontalPadding, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEnglish) "First-aid playbook" else "ತುರ್ತು ಮಾರ್ಗಸೂಚಿಗಳು",
                            fontWeight = FontWeight.Black,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = if (isEnglish) "${emergencies.size} offline protocols ready" else "${emergencies.size} ಆಫ್‌ಲೈನ್ ಸಿದ್ಧ",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    LiveStatusPill(isEnglish)
                }

                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = gridMin),
                    state = gridState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(
                        start = horizontalPadding,
                        end = horizontalPadding,
                        top = 8.dp,
                        bottom = 18.dp
                    ),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(emergencies, key = { it.id }) { emergency ->
                        EmergencyCard(emergency, isEnglish) {
                            navController.navigate("detail/${emergency.id}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AppBackground(
    topBandHeight: Dp = 220.dp,
    content: @Composable () -> Unit
) {
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.35f || isSystemInDarkTheme()
    val pageColors = if (dark) {
        listOf(Color(0xFF0F1713), Color(0xFF151915), Color(0xFF101411))
    } else {
        listOf(Color(0xFFF6FBF7), Color(0xFFFFFBF1), Color(0xFFF8FAF7))
    }
    val heroColors = if (dark) {
        listOf(Color(0xFF061B17), Color(0xFF00564A), Color(0xFF835600))
    } else {
        listOf(Color(0xFF073B35), Color(0xFF006C5B), Color(0xFFFFB23F))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(pageColors)
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(topBandHeight)
                .background(
                    Brush.horizontalGradient(heroColors)
                )
        )
        content()
    }
}

@Composable
private fun EmergencyHero(
    isEnglish: Boolean,
    horizontalPadding: Dp,
    collapsed: Boolean,
    onLanguageClick: () -> Unit,
    onCall: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "heroPulse")
    val callScale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(tween(1180, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "callScale"
    )
    val logoSize by animateDpAsState(
        targetValue = if (collapsed) 38.dp else 46.dp,
        animationSpec = tween(320, easing = FastOutSlowInEasing),
        label = "heroLogoSize"
    )
    val verticalPadding by animateDpAsState(
        targetValue = if (collapsed) 8.dp else 14.dp,
        animationSpec = tween(320, easing = FastOutSlowInEasing),
        label = "heroVerticalPadding"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding)
            .padding(top = 10.dp, bottom = verticalPadding)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(logoSize)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.20f))
                    .border(1.dp, Color.White.copy(alpha = 0.32f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Rounded.HealthAndSafety,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(if (collapsed) 22.dp else 27.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isEnglish) "Pratham Chikitse" else "ಪ್ರಥಮ ಚಿಕಿತ್ಸೆ",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = if (isEnglish) "Fast first aid while help is on the way" else "ಆಂಬ್ಯುಲೆನ್ಸ್ ಬರುವ ಮೊದಲು ಪ್ರಥಮ ಚಿಕಿತ್ಸೆ",
                    color = Color.White.copy(alpha = 0.90f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            AnimatedVisibility(
                visible = collapsed,
                enter = fadeIn(tween(180, easing = FastOutSlowInEasing)) + scaleIn(tween(240, easing = FastOutSlowInEasing)),
                exit = fadeOut(tween(150, easing = FastOutSlowInEasing)) + scaleOut(tween(190, easing = FastOutSlowInEasing))
            ) {
                IconButton(
                    onClick = onCall,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(42.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFE5323C))
                ) {
                    Icon(Icons.Rounded.Call, contentDescription = "Call 108", tint = Color.White)
                }
            }
            Surface(
                onClick = onLanguageClick,
                shape = RoundedCornerShape(8.dp),
                color = Color.White.copy(alpha = 0.22f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.36f))
            ) {
                Text(
                    text = if (isEnglish) "ಕನ್ನಡ" else "EN",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Black
                )
            }
        }

        AnimatedVisibility(
            visible = !collapsed,
            enter = fadeIn(tween(260, easing = FastOutSlowInEasing)) + scaleIn(tween(360, easing = FastOutSlowInEasing), initialScale = 0.96f),
            exit = fadeOut(tween(190, easing = FastOutSlowInEasing)) + scaleOut(tween(250, easing = FastOutSlowInEasing), targetScale = 0.96f)
        ) {
            Column {
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = if (isEnglish) "Act fast. Stay calm." else "ಮೊದಲ 5 ನಿಮಿಷಗಳು ಮುಖ್ಯ.",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 30.sp,
                    lineHeight = 34.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HeroMetric("20", if (isEnglish) "guides" else "ಮಾರ್ಗ", Modifier.weight(1f))
                    HeroMetric("100%", if (isEnglish) "offline" else "ಆಫ್‌ಲೈನ್", Modifier.weight(1f))
                    HeroMetric("108", if (isEnglish) "call" else "ಕರೆ", Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onCall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .graphicsLayer(scaleX = callScale, scaleY = callScale),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE5323C),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 15.dp)
                ) {
                    Icon(Icons.Rounded.Call, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isEnglish) "Call ${Constants.EMERGENCY_NUMBER}" else Constants.EMERGENCY_NUMBER,
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroMetric(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color.White.copy(alpha = 0.20f),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.34f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = Color.White, fontWeight = FontWeight.Black)
            Text(
                label,
                color = Color.White.copy(alpha = 0.92f),
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SearchPanel(
    searchQuery: String,
    isEnglish: Boolean,
    horizontalPadding: Dp,
    onSearchQueryChange: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding)
            .shadow(14.dp, RoundedCornerShape(8.dp), clip = false),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(if (isEnglish) "Search choking, burns, snake bite..." else "ಉಸಿರುಗಟ್ಟಿಕೆ, ಸುಟ್ಟ ಗಾಯ, ಹಾವು ಕಡಿತ ಹುಡುಕಿ...")
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun LiveStatusPill(isEnglish: Boolean) {
    val infiniteTransition = rememberInfiniteTransition(label = "status")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(850), RepeatMode.Reverse),
        label = "statusAlpha"
    )

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.14f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = alpha))
            )
            Spacer(modifier = Modifier.width(7.dp))
            Text(
                text = if (isEnglish) "Ready" else "ಸಿದ್ಧ",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Black,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun EmergencyCard(emergency: Emergency, isEnglish: Boolean, onClick: () -> Unit) {
    val accent = Color(emergency.accent)
    val severityColor = severitySignalColor(emergency.severity)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.975f else 1f,
        animationSpec = tween(160, easing = FastOutSlowInEasing),
        label = "emergencyCardScale"
    )
    val elevation by animateDpAsState(
        targetValue = if (pressed) 3.dp else 8.dp,
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "emergencyCardElevation"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (isEnglish) 206.dp else 224.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .shadow(elevation, RoundedCornerShape(8.dp), clip = false)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            ),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, severityColor.copy(alpha = if (pressed) 0.34f else 0.18f))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .background(Brush.horizontalGradient(listOf(severityColor, accent)))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(accent.copy(alpha = 0.22f), accent.copy(alpha = 0.08f))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        EmergencySymbol(
                            title = emergency.titleEn,
                            accent = accent,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(9.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        SeverityPill(emergency.severity, isEnglish)
                        Text(
                            text = if (isEnglish) emergency.categoryEn else emergency.categoryKn,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Column {
                    Text(
                        text = if (isEnglish) emergency.titleEn else emergency.titleKn,
                        fontWeight = FontWeight.Black,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isEnglish) emergency.descriptionEn else emergency.descriptionKn,
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 17.sp,
                        maxLines = if (isEnglish) 2 else 3,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isEnglish) "Step-by-step care" else "4 ಸ್ಪಷ್ಟ ಹಂತಗಳು",
                        modifier = Modifier.weight(1f),
                        color = accent,
                        fontWeight = FontWeight.Black,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun severitySignalColor(severity: Severity): Color {
    return when (severity) {
        Severity.Critical -> MaterialTheme.colorScheme.error
        Severity.Urgent -> Color(0xFFE67817)
        Severity.Monitor -> Color(0xFF2E7D32)
    }
}

@Composable
private fun SeverityPill(severity: Severity, isEnglish: Boolean) {
    val color = severitySignalColor(severity)
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.35f || isSystemInDarkTheme()
    val label = when (severity) {
        Severity.Critical -> if (isEnglish) "Critical" else "ತುರ್ತು"
        Severity.Urgent -> if (isEnglish) "Urgent" else "ಶೀಘ್ರ"
        Severity.Monitor -> if (isEnglish) "Monitor" else "ಗಮನಿಸಿ"
    }
    Surface(
        color = color.copy(alpha = if (dark) 0.24f else 0.12f),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, color.copy(alpha = if (dark) 0.36f else 0.18f))
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            color = if (dark) Color.White else color,
            fontWeight = FontWeight.Black,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DetailScreen(
    emergency: Emergency,
    ttsManager: TtsManager,
    navController: NavHostController,
    isEnglish: Boolean
) {
    val pagerState = rememberPagerState(pageCount = { emergency.steps.size })
    var audioOn by remember { mutableStateOf(false) }
    val accent = Color(emergency.accent)

    DisposableEffect(emergency.id) {
        onDispose {
            ttsManager.stop()
        }
    }

    LaunchedEffect(pagerState.currentPage, audioOn, isEnglish) {
        if (audioOn) {
            val step = emergency.steps[pagerState.currentPage]
            val started = ttsManager.speak(
                text = if (isEnglish) step.instructionEn else step.instructionKn,
                isEnglish = isEnglish,
                onComplete = { audioOn = false }
            )
            if (!started) audioOn = false
        }
    }

    AppBackground {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val compactHeight = maxHeight < 720.dp
            val horizontalPadding = if (maxWidth > 720.dp) 40.dp else 18.dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                DetailHeader(
                    emergency = emergency,
                    isEnglish = isEnglish,
                    accent = accent,
                    currentStep = pagerState.currentPage + 1,
                    onBack = {
                        ttsManager.stop()
                        navController.popBackStack()
                    },
                    horizontalPadding = horizontalPadding
                )

                AnimatedVisibility(visible = !compactHeight) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = horizontalPadding, vertical = 10.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.18f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, tint = accent)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (isEnglish) emergency.descriptionEn else emergency.descriptionKn,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 21.sp
                            )
                        }
                    }
                }

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(horizontal = horizontalPadding),
                    pageSpacing = 14.dp
                ) { page ->
                    val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue
                    StepCard(
                        step = emergency.steps[page],
                        isEnglish = isEnglish,
                        accent = accent,
                        emergencyTitle = emergency.titleEn,
                        totalSteps = emergency.steps.size,
                        compact = compactHeight,
                        modifier = Modifier.graphicsLayer {
                            scaleX = 1f - (pageOffset * 0.045f)
                            scaleY = 1f - (pageOffset * 0.045f)
                            alpha = 1f - (pageOffset * 0.28f)
                        }
                    )
                }

                PagerDots(total = emergency.steps.size, current = pagerState.currentPage, accent = accent)

                AudioButton(audioOn = audioOn, isEnglish = isEnglish, accent = accent) {
                    audioOn = !audioOn
                    if (!audioOn) ttsManager.stop()
                }

                DosDontsPanel(emergency, isEnglish, compactHeight, horizontalPadding)
            }
        }
    }
}

@Composable
private fun DetailHeader(
    emergency: Emergency,
    isEnglish: Boolean,
    accent: Color,
    currentStep: Int,
    onBack: () -> Unit,
    horizontalPadding: Dp
) {
    val headerEnd = if (accent.luminance() > 0.45f) Color(0xFF4A3208) else accent
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.horizontalGradient(listOf(Color(0xFF09201B), headerEnd)))
            .padding(horizontal = horizontalPadding, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.12f))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isEnglish) emergency.titleEn else emergency.titleKn,
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (isEnglish) "Step $currentStep of ${emergency.steps.size}" else "ಹಂತ $currentStep / ${emergency.steps.size}",
                    color = Color.White.copy(alpha = 0.72f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            SeverityPill(emergency.severity, isEnglish)
        }
        Spacer(modifier = Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { currentStep / emergency.steps.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(8.dp)),
            color = accent,
            trackColor = Color.White.copy(alpha = 0.18f)
        )
    }
}

@Composable
private fun StepCard(
    step: EmergencyStep,
    isEnglish: Boolean,
    accent: Color,
    emergencyTitle: String,
    totalSteps: Int,
    compact: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(vertical = 8.dp)
            .shadow(12.dp, RoundedCornerShape(8.dp), clip = false),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.18f))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(accent, MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.error)
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(if (compact) 18.dp else 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(if (compact) 74.dp else 94.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(accent),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = step.stepNumber.toString(),
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = if (compact) 32.sp else 42.sp
                    )
                }
                Spacer(modifier = Modifier.height(if (compact) 10.dp else 18.dp))
                Text(
                    text = if (isEnglish) "Step ${step.stepNumber} of $totalSteps" else "ಹಂತ ${step.stepNumber} / $totalSteps",
                    color = accent,
                    fontWeight = FontWeight.Black,
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.height(if (compact) 12.dp else 24.dp))
                Text(
                    text = if (isEnglish) step.instructionEn else step.instructionKn,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Black,
                    fontSize = if (compact) 22.sp else 27.sp,
                    lineHeight = if (compact) 29.sp else 36.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                AnimatedVisibility(visible = step.tipEn.isNotBlank()) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = if (compact) 16.dp else 24.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.Info, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (isEnglish) step.tipEn else step.tipKn,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(if (compact) 18.dp else 26.dp))
                EmergencySymbol(
                    title = emergencyTitle,
                    accent = accent.copy(alpha = if (compact) 0.12f else 0.16f),
                    modifier = Modifier.size(if (compact) 82.dp else 118.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun PagerDots(total: Int, current: Int, accent: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(32.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(total) { index ->
            val width by animateDpAsState(if (index == current) 26.dp else 8.dp, label = "dotWidth")
            val color by androidx.compose.animation.animateColorAsState(
                if (index == current) accent else MaterialTheme.colorScheme.outlineVariant,
                label = "dotColor"
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .size(width = width, height = 8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color)
            )
        }
    }
}

@Composable
private fun AudioButton(audioOn: Boolean, isEnglish: Boolean, accent: Color, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "audio")
    val activeScale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label = "audioScale"
    )
    val scale by animateFloatAsState(if (audioOn) activeScale else 1f, label = "audioButtonScale")
    val container by androidx.compose.animation.animateColorAsState(
        targetValue = if (audioOn) MaterialTheme.colorScheme.error else accent,
        label = "audioColor"
    )

    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 6.dp)
            .height(62.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = container, contentColor = Color.White),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
    ) {
        Icon(if (audioOn) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        AnimatedContent(
            targetState = audioOn,
            transitionSpec = { fadeIn(tween(120)) togetherWith fadeOut(tween(120)) },
            label = "audioText"
        ) { active ->
            Text(
                text = if (active) {
                    if (isEnglish) "Stop voice guide" else "ಆಡಿಯೋ ನಿಲ್ಲಿಸಿ"
                } else {
                    if (isEnglish) "Start voice guide" else "ಆಡಿಯೋ ಮಾರ್ಗದರ್ಶನ"
                },
                fontWeight = FontWeight.Black,
                fontSize = 17.sp
            )
        }
    }
}

@Composable
private fun DosDontsPanel(
    emergency: Emergency,
    isEnglish: Boolean,
    compact: Boolean,
    horizontalPadding: Dp
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding, vertical = 10.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(if (compact) 12.dp else 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionList(
                title = if (isEnglish) "Do" else "ಮಾಡಿ",
                icon = Icons.Rounded.CheckCircle,
                color = Color(0xFF2E7D32),
                items = if (isEnglish) emergency.dosEn else emergency.dosKn,
                maxItems = if (compact) 2 else 3,
                modifier = Modifier.weight(1f)
            )
            ActionList(
                title = if (isEnglish) "Don't" else "ಮಾಡಬೇಡಿ",
                icon = Icons.Rounded.Close,
                color = MaterialTheme.colorScheme.error,
                items = if (isEnglish) emergency.dontsEn else emergency.dontsKn,
                maxItems = if (compact) 2 else 3,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ActionList(
    title: String,
    icon: ImageVector,
    color: Color,
    items: List<String>,
    maxItems: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(title, color = color, fontWeight = FontWeight.Black)
        }
        Spacer(modifier = Modifier.height(7.dp))
        items.take(maxItems).forEach {
            Text(
                text = "- $it",
                style = MaterialTheme.typography.bodySmall,
                lineHeight = 17.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private data class RescueStepUi(
    val number: Int,
    val titleEn: String,
    val titleKn: String,
    val bodyEn: String,
    val bodyKn: String
)

@Composable
private fun RescuePlanScreen(navController: NavHostController, viewModel: MainViewModel) {
    val isEnglish by viewModel.isEnglishSelected.collectAsState()
    val context = LocalContext.current
    val checkedItems = remember { mutableStateMapOf<Int, Boolean>() }
    val planSteps = remember {
        listOf(
            RescueStepUi(
                1,
                "Make the scene safe",
                "ಸ್ಥಳ ಸುರಕ್ಷಿತಗೊಳಿಸಿ",
                "Stop traffic, fire, electricity, or crowding before touching the patient.",
                "ರೋಗಿಯನ್ನು ಮುಟ್ಟುವ ಮೊದಲು ವಾಹನ, ಬೆಂಕಿ, ವಿದ್ಯುತ್ ಅಥವಾ ಗುಂಪಿನ ಅಪಾಯ ತಡೆಗಟ್ಟಿ."
            ),
            RescueStepUi(
                2,
                "Call 108 early",
                "108 ಗೆ ಬೇಗ ಕರೆ ಮಾಡಿ",
                "Say the emergency, patient age, exact location, and what first aid is being done.",
                "ತುರ್ತು ಸ್ಥಿತಿ, ವಯಸ್ಸು, ಸರಿಯಾದ ಸ್ಥಳ ಮತ್ತು ಮಾಡುತ್ತಿರುವ ಪ್ರಥಮ ಚಿಕಿತ್ಸೆ ತಿಳಿಸಿ."
            ),
            RescueStepUi(
                3,
                "Open the right guide",
                "ಸರಿಯಾದ ಮಾರ್ಗದರ್ಶನ ತೆರೆಯಿರಿ",
                "Use the protocol cards for choking, bleeding, burns, fracture, stroke, or poisoning.",
                "ಉಸಿರುಗಟ್ಟಿಕೆ, ರಕ್ತಸ್ರಾವ, ಸುಟ್ಟ ಗಾಯ, ಮೂಳೆ ಮುರಿತ, ಸ್ಟ್ರೋಕ್ ಅಥವಾ ವಿಷಕ್ಕೆ ಸರಿಯಾದ ಕಾರ್ಡ್ ಬಳಸಿ."
            ),
            RescueStepUi(
                4,
                "Share location and stay",
                "ಸ್ಥಳ ಹಂಚಿ ಜೊತೆಯಲ್ಲಿರಿ",
                "Ask one person to guide the ambulance while another stays with the patient.",
                "ಒಬ್ಬರು ಆಂಬ್ಯುಲೆನ್ಸ್‌ಗೆ ದಾರಿ ತೋರಲಿ, ಇನ್ನೊಬ್ಬರು ರೋಗಿಯ ಜೊತೆಯಲ್ಲಿ ಇರಲಿ."
            )
        )
    }
    val checkedCount = planSteps.count { checkedItems[it.number] == true }
    val progress by animateFloatAsState(
        targetValue = checkedCount / planSteps.size.toFloat(),
        animationSpec = tween(420, easing = FastOutSlowInEasing),
        label = "rescueProgress"
    )

    AppBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ScreenHeader(
                    title = if (isEnglish) "Rescue plan" else "ರಕ್ಷಣಾ ಯೋಜನೆ",
                    subtitle = if (isEnglish) "A calm 60-second flow for real emergencies" else "ತುರ್ತು ಸಂದರ್ಭಕ್ಕೆ ಶಾಂತ ಕ್ರಮ",
                    icon = Icons.Rounded.Shield,
                    onBack = { navController.popBackStack() }
                )
            }
            item {
                RescueCommandCard(
                    isEnglish = isEnglish,
                    progress = progress,
                    checked = checkedCount,
                    total = planSteps.size,
                    onCall = { openDialer(context, Constants.EMERGENCY_NUMBER) },
                    onMaps = { openMapSearch(context, "nearest emergency hospital") },
                    onShare = { shareEmergencyStatus(context) }
                )
            }
            items(planSteps, key = { it.number }) { step ->
                RescueStepCard(
                    step = step,
                    isEnglish = isEnglish,
                    checked = checkedItems[step.number] == true,
                    onCheckedChange = { checkedItems[step.number] = it }
                )
            }
        }
    }
}

@Composable
private fun RescueCommandCard(
    isEnglish: Boolean,
    progress: Float,
    checked: Int,
    total: Int,
    onCall: () -> Unit,
    onMaps: () -> Unit,
    onShare: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(14.dp, RoundedCornerShape(8.dp), clip = false),
        shape = RoundedCornerShape(8.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.20f))
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF073B35), Color(0xFF006C5B), Color(0xFFD32F2F))
                    )
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White.copy(alpha = 0.18f))
                        .border(1.dp, Color.White.copy(alpha = 0.26f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.HealthAndSafety, contentDescription = null, tint = Color.White)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEnglish) "Emergency mode" else "ತುರ್ತು ಮೋಡ್",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = if (isEnglish) "$checked of $total actions checked" else "$checked / $total ಕ್ರಮಗಳು",
                        color = Color.White.copy(alpha = 0.86f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp)),
                color = Color.White,
                trackColor = Color.White.copy(alpha = 0.22f)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RescueActionButton(
                    label = if (isEnglish) "108" else "108",
                    icon = Icons.Rounded.Call,
                    onClick = onCall,
                    modifier = Modifier.weight(1f)
                )
                RescueActionButton(
                    label = if (isEnglish) "Maps" else "Maps",
                    icon = Icons.Rounded.LocalHospital,
                    onClick = onMaps,
                    modifier = Modifier.weight(1f)
                )
                RescueActionButton(
                    label = if (isEnglish) "Share" else "ಹಂಚಿ",
                    icon = Icons.AutoMirrored.Rounded.ArrowForward,
                    onClick = onShare,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun RescueActionButton(label: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = tween(160, easing = FastOutSlowInEasing),
        label = "rescueActionScale"
    )
    Surface(
        modifier = modifier
            .height(48.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            ),
        shape = RoundedCornerShape(8.dp),
        color = Color.White.copy(alpha = 0.18f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(label, color = Color.White, fontWeight = FontWeight.Black, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun RescueStepCard(
    step: RescueStepUi,
    isEnglish: Boolean,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val accent = if (checked) MaterialTheme.colorScheme.primary else severitySignalColor(Severity.Urgent)
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "rescueStepScale"
    )
    val container by androidx.compose.animation.animateColorAsState(
        targetValue = if (checked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        animationSpec = tween(240, easing = FastOutSlowInEasing),
        label = "rescueStepContainer"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current
            ) { onCheckedChange(!checked) },
        shape = RoundedCornerShape(8.dp),
        color = container,
        border = BorderStroke(1.dp, accent.copy(alpha = if (checked) 0.34f else 0.18f))
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Text(step.number.toString(), color = accent, fontWeight = FontWeight.Black)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isEnglish) step.titleEn else step.titleKn,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Black,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (isEnglish) step.bodyEn else step.bodyKn,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 18.sp
                )
            }
            Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}

@Composable
private fun HospitalFinderScreen(navController: NavHostController, viewModel: MainViewModel) {
    val isEnglish by viewModel.isEnglishSelected.collectAsState()
    val context = LocalContext.current

    AppBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ScreenHeader(
                    title = if (isEnglish) "Emergency care map" else "ತುರ್ತು ಕೇಂದ್ರಗಳು",
                    subtitle = if (isEnglish) "Distance and ETA open live in Maps" else "Maps ನಲ್ಲಿ ನಿಜವಾದ ದೂರ ಮತ್ತು ಸಮಯ",
                    icon = Icons.Rounded.LocalHospital,
                    onBack = { navController.popBackStack() }
                )
            }
            item {
                HospitalMapPreview(
                    isEnglish = isEnglish,
                    onNearest = { openMapSearch(context, "nearest emergency hospital") }
                )
            }
            items(EmergencyData.hospitals) { hospital ->
                HospitalCard(
                    hospital = hospital,
                    isEnglish = isEnglish,
                    onDirections = { openMapSearch(context, "${hospital.name}, ${hospital.address}") }
                )
            }
        }
    }
}

@Composable
private fun ScreenHeader(title: String, subtitle: String, icon: ImageVector, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.16f))
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleLarge)
            Text(subtitle, color = Color.White.copy(alpha = 0.76f), style = MaterialTheme.typography.bodySmall)
        }
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White)
        }
    }
}

@Composable
private fun HospitalMapPreview(isEnglish: Boolean, onNearest: () -> Unit) {
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.35f || isSystemInDarkTheme()
    val mapColors = if (dark) {
        listOf(Color(0xFF10241F), Color(0xFF253018), Color(0xFF311719))
    } else {
        listOf(Color(0xFFE7F7F0), Color(0xFFFFF4D8), Color(0xFFFFE5E2))
    }
    val mapTextColor = if (dark) Color(0xFFF4FFF9) else Color(0xFF17201C)
    val routeTrackColor = if (dark) Color(0xFF7ADCC7) else MaterialTheme.colorScheme.primary
    val infiniteTransition = rememberInfiniteTransition(label = "routePulse")
    val routePulse by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "routePulseAlpha"
    )
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        animationSpec = tween(160, easing = FastOutSlowInEasing),
        label = "hospitalPreviewScale"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(178.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .shadow(12.dp, RoundedCornerShape(8.dp), clip = false),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(mapColors)
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = LocalIndication.current,
                    onClick = onNearest
                )
                .padding(16.dp)
        ) {
            Text(
                text = if (isEnglish) "Call 108 first. Use Maps for live distance, traffic, and route." else "ಮೊದಲು 108 ಕರೆ ಮಾಡಿ. ನಿಜವಾದ ಮಾರ್ಗಕ್ಕೆ Maps ಬಳಸಿ.",
                modifier = Modifier.align(Alignment.TopStart),
                fontWeight = FontWeight.Black,
                color = mapTextColor,
                lineHeight = 19.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .padding(top = 34.dp)
                    .height(3.dp)
                    .background(routeTrackColor.copy(alpha = 0.16f + routePulse * 0.18f))
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 42.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoutePin("You", MaterialTheme.colorScheme.primary)
                RoutePin(if (isEnglish) "Maps" else "Maps", Color(0xFFE67817))
                RoutePin("108", MaterialTheme.colorScheme.error, active = true)
            }
            Surface(
                modifier = Modifier.align(Alignment.BottomEnd),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.error,
                shadowElevation = 5.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Search, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isEnglish) "Nearest care" else "ಸಮೀಪದ",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun RoutePin(label: String, color: Color, active: Boolean = false) {
    val infiniteTransition = rememberInfiniteTransition(label = "pinPulse")
    val activeScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(850, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pinScale"
    )
    val scale = if (active) activeScale else 1f
    Column(
        modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
        Spacer(modifier = Modifier.height(5.dp))
        Text(label, color = color, fontWeight = FontWeight.Black, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun HospitalCard(
    hospital: Hospital,
    isEnglish: Boolean,
    onDirections: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        animationSpec = tween(160, easing = FastOutSlowInEasing),
        label = "hospitalCardScale"
    )
    val elevation by animateDpAsState(
        targetValue = if (pressed) 3.dp else 8.dp,
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "hospitalCardElevation"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .shadow(elevation, RoundedCornerShape(8.dp), clip = false)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onDirections
            ),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(modifier = Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.LocalHospital, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(hospital.name, fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleMedium)
                Text(hospital.address, maxLines = 1, overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(4.dp))
                InfoChip(
                    text = if (isEnglish) "Live route in Maps" else "Maps ನಲ್ಲಿ ಮಾರ್ಗ",
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = hospital.specialty,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (isEnglish) hospital.note else "ನಿಜವಾದ ದೂರ ಮತ್ತು ಸಮಯ Maps ನಲ್ಲಿ",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(
                onClick = onDirections,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.Rounded.Search, contentDescription = "Open in Maps", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}

@Composable
private fun InfoChip(text: String, color: Color) {
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.35f || isSystemInDarkTheme()
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = if (dark) 0.22f else 0.12f),
        border = BorderStroke(1.dp, color.copy(alpha = if (dark) 0.30f else 0.14f))
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
            color = if (dark) Color.White else color,
            fontWeight = FontWeight.Black,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
private fun FirstAidKitScreen(navController: NavHostController, viewModel: MainViewModel) {
    val isEnglish by viewModel.isEnglishSelected.collectAsState()
    val checkedItems = remember { mutableStateMapOf<String, Boolean>() }
    val checkedCount = EmergencyData.kitItems.count { checkedItems[it.nameEn] == true }
    val animatedCount by animateIntAsState(
        targetValue = checkedCount,
        animationSpec = tween(320, easing = FastOutSlowInEasing),
        label = "checkedCount"
    )
    val progress = checkedCount / EmergencyData.kitItems.size.toFloat()

    AppBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ScreenHeader(
                    title = if (isEnglish) "Emergency kit" else "ತುರ್ತು ಕಿಟ್",
                    subtitle = if (isEnglish) "Prepared kit. Faster care." else "ಸಿದ್ಧ ಕಿಟ್ ಗಾಬರಿಯನ್ನು ಕ್ರಮವಾಗಿ ಬದಲಿಸುತ್ತದೆ",
                    icon = Icons.Rounded.MedicalServices,
                    onBack = { navController.popBackStack() }
                )
            }
            item {
                KitProgressCard(
                    checked = animatedCount,
                    total = EmergencyData.kitItems.size,
                    progress = progress,
                    isEnglish = isEnglish
                )
            }
            items(EmergencyData.kitItems) { item ->
                val key = item.nameEn
                KitCard(
                    item = item,
                    isEnglish = isEnglish,
                    checked = checkedItems[key] == true,
                    onCheckedChange = { checkedItems[key] = it }
                )
            }
        }
    }
}

@Composable
private fun KitProgressCard(checked: Int, total: Int, progress: Float, isEnglish: Boolean) {
    val smoothProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(420, easing = FastOutSlowInEasing),
        label = "kitProgress"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(12.dp, RoundedCornerShape(8.dp), clip = false),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$checked", fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEnglish) "$checked of $total packed" else "$checked / $total ಸಿದ್ಧ",
                        fontWeight = FontWeight.Black,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = if (isEnglish) "Keep essentials dry, visible, and reachable." else "ಅಗತ್ಯ ವಸ್ತುಗಳು ಕಾಣುವ, ಒಣ ಮತ್ತು ಸುಲಭವಾಗಿ ತಲುಪುವಂತಿರಲಿ.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            LinearProgressIndicator(
                progress = { smoothProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outlineVariant
            )
        }
    }
}

@Composable
private fun KitCard(item: KitItem, isEnglish: Boolean, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = when {
            pressed -> 0.985f
            checked -> 1.01f
            else -> 1f
        },
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "kitCardScale"
    )
    val container by androidx.compose.animation.animateColorAsState(
        targetValue = if (checked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "kitContainer"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current
            ) { onCheckedChange(!checked) },
        shape = RoundedCornerShape(8.dp),
        color = container,
        border = BorderStroke(
            1.dp,
            if (checked) MaterialTheme.colorScheme.primary.copy(alpha = 0.28f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(modifier = Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = onCheckedChange)
            Spacer(modifier = Modifier.width(9.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(if (isEnglish) item.nameEn else item.nameKn, fontWeight = FontWeight.Black)
                Text(
                    if (isEnglish) item.noteEn else item.noteKn,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun BottomNav(navController: NavHostController, selected: String, isEnglish: Boolean) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(14.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.98f),
        tonalElevation = 10.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            BottomNavItem(navController, selected, "home", Icons.Rounded.Home, if (isEnglish) "Home" else "ಮಾರ್ಗ", Modifier.weight(1f))
            BottomNavItem(navController, selected, "hospitals", Icons.Rounded.LocalHospital, if (isEnglish) "Care" else "ಆಸ್ಪತ್ರೆ", Modifier.weight(1f))
            BottomNavItem(navController, selected, "plan", Icons.Rounded.Shield, if (isEnglish) "Plan" else "ಯೋಜನೆ", Modifier.weight(1f))
            BottomNavItem(navController, selected, "kit", Icons.Rounded.MedicalServices, if (isEnglish) "Kit" else "ಕಿಟ್", Modifier.weight(1f))
        }
    }
}

@Composable
private fun BottomNavItem(
    navController: NavHostController,
    selected: String,
    route: String,
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    val active = selected == route
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = when {
            pressed -> 0.94f
            active -> 1.03f
            else -> 1f
        },
        animationSpec = tween(180, easing = FastOutSlowInEasing),
        label = "bottomNavScale"
    )
    val container by androidx.compose.animation.animateColorAsState(
        targetValue = if (active) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "bottomNavContainer"
    )
    val content by androidx.compose.animation.animateColorAsState(
        targetValue = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "bottomNavContent"
    )

    Surface(
        modifier = modifier
            .height(62.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current
            ) {
                    if (!active) {
                        navController.navigate(route) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo("home") { saveState = true }
                        }
                    }
            },
        shape = RoundedCornerShape(8.dp),
        color = container
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = label, tint = content, modifier = Modifier.size(if (active) 25.dp else 23.dp))
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = label,
                color = content,
                fontWeight = if (active) FontWeight.Black else FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun EmergencySymbol(title: String, accent: Color, modifier: Modifier = Modifier) {
    when (title) {
        "Fracture" -> FractureSymbol(accent, modifier)
        "Sprain" -> SprainSymbol(accent, modifier)
        else -> Icon(getEmergencyIcon(title), contentDescription = null, tint = accent, modifier = modifier)
    }
}

@Composable
private fun FractureSymbol(accent: Color, modifier: Modifier = Modifier) {
    val cutColor = MaterialTheme.colorScheme.surface
    Canvas(modifier = modifier) {
        val strokeWidth = size.minDimension * 0.16f
        val start = Offset(size.width * 0.18f, size.height * 0.68f)
        val end = Offset(size.width * 0.82f, size.height * 0.32f)
        drawLine(accent, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
        drawCircle(accent, radius = strokeWidth * 0.66f, center = start)
        drawCircle(accent, radius = strokeWidth * 0.66f, center = end)
        drawLine(
            cutColor,
            Offset(size.width * 0.46f, size.height * 0.46f),
            Offset(size.width * 0.55f, size.height * 0.58f),
            strokeWidth = strokeWidth * 0.28f,
            cap = StrokeCap.Round
        )
        drawLine(
            cutColor,
            Offset(size.width * 0.55f, size.height * 0.43f),
            Offset(size.width * 0.62f, size.height * 0.52f),
            strokeWidth = strokeWidth * 0.22f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun SprainSymbol(accent: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeWidth = size.minDimension * 0.13f
        val joint = Offset(size.width * 0.46f, size.height * 0.56f)
        drawLine(
            accent,
            Offset(size.width * 0.20f, size.height * 0.80f),
            joint,
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            accent,
            joint,
            Offset(size.width * 0.76f, size.height * 0.30f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawCircle(accent, radius = strokeWidth * 0.86f, center = joint)
        drawCircle(
            accent.copy(alpha = 0.30f),
            radius = size.minDimension * 0.30f,
            center = joint,
            style = Stroke(width = strokeWidth * 0.35f)
        )
        drawCircle(
            accent.copy(alpha = 0.16f),
            radius = size.minDimension * 0.42f,
            center = joint,
            style = Stroke(width = strokeWidth * 0.24f)
        )
    }
}

private fun getEmergencyIcon(title: String): ImageVector {
    return when (title) {
        "Snake Bite" -> Icons.Rounded.Warning
        "Heart Attack" -> Icons.Rounded.Favorite
        "Choking" -> Icons.Rounded.Bolt
        "Burns" -> Icons.Rounded.Whatshot
        "Fracture", "Sprain" -> Icons.Rounded.Build
        "Heavy Bleeding", "Nosebleed" -> Icons.Rounded.WaterDrop
        "Electric Shock" -> Icons.Rounded.FlashOn
        "Stroke", "Seizure", "Fainting" -> Icons.Rounded.HealthAndSafety
        "Poisoning", "Allergic Reaction" -> Icons.Rounded.Shield
        else -> Icons.Rounded.Info
    }
}
