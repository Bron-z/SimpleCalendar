package com.example.simplecalender

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import android.content.Context
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.simplecalender.ui.theme.SimpleCalenderTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import android.content.Intent
import android.net.Uri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleCalenderTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalendarApp()
                }
            }
        }
    }
}

@Composable
fun SplashScreen() {
    var startAnimation by remember { mutableStateOf(false) }
    val alphaAnim = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "alpha"
    )
    val scaleAnim = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.5f,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "scale"
    )
    
    LaunchedEffect(Unit) {
        startAnimation = true
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
    ) {
        // Main content centered
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    alpha = alphaAnim.value
                    scaleX = scaleAnim.value
                    scaleY = scaleAnim.value
                }
        ) {
            // App Icon (using your actual app icon from mipmap)
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Fynance App Icon",
                modifier = Modifier.size(120.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // App Name
            Text(
                text = "Fynance",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        
        // Powered by text at the bottom
        Text(
            text = "Powered by Celebronz Apps",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .graphicsLayer {
                    alpha = alphaAnim.value
                }
        )
    }
}

@Composable
fun WelcomeScreen(onGetStarted: () -> Unit) {
    var currentPage by remember { mutableStateOf(0) }
    val pages = listOf(
        WelcomePage(
            title = "Welcome to Fynance",
            subtitle = "Your Personal Financial Calendar",
            description = "Fynance is more than just a calendar. It's your personal financial tracking companion designed to help you monitor your spending habits, track your budget, and achieve your financial goals.",
            icon = Icons.Default.Menu
        ),
        WelcomePage(
            title = "Track Your Activities",
            subtitle = "Create & Monitor Financial Activities",
            description = "Create different financial activities like 'Grocery Budget', 'Entertainment', or 'Savings Goal'. Each activity has its own starting balance and deductible amount.",
            icon = Icons.Default.Add
        ),
        WelcomePage(
            title = "Mark Your Progress",
            subtitle = "Daily Financial Tracking",
            description = "Mark each day with a tick (✓) when you spend within budget, or a cross (✗) when you exceed it. Watch your balance update in real-time as you track your daily financial decisions.",
            icon = Icons.Rounded.Refresh
        ),
        WelcomePage(
            title = "Developer Note",
            subtitle = "Why Fynance Was Created",
            description = "Fynance was created to solve a common problem: people often lose track of their daily spending habits. Traditional budgeting apps are complex and overwhelming. Fynance simplifies financial tracking by combining the familiarity of a calendar with powerful financial monitoring tools.\n\nThis app helps you build better financial habits through daily accountability and visual progress tracking.",
            icon = Icons.Default.Menu
        )
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primaryContainer
                    )
                )
            )
    ) {
        // Page content
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            // Icon
            Icon(
                imageVector = pages[currentPage].icon,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Title
            Text(
                text = pages[currentPage].title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Subtitle
            Text(
                text = pages[currentPage].subtitle,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Description
            Text(
                text = pages[currentPage].description,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Page indicators
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                repeat(pages.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                color = if (index == currentPage) 
                                    MaterialTheme.colorScheme.onPrimary 
                                else 
                                    MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 4.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Navigation buttons
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (currentPage > 0) {
                    TextButton(
                        onClick = { currentPage-- },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Previous")
                    }
                } else {
                    Spacer(modifier = Modifier.width(80.dp))
                }
                
                if (currentPage < pages.size - 1) {
                    Button(
                        onClick = { currentPage++ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.onPrimary,
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Text("Next")
                    }
                } else {
                    Button(
                        onClick = onGetStarted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.onPrimary,
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Text("Get Started")
                    }
                }
            }
        }
        
        // Skip button
        TextButton(
            onClick = onGetStarted,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
            )
        ) {
            Text("Skip")
        }
    }
}

data class WelcomePage(
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun HelpOverlay(onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable { onDismiss() }
    ) {
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(32.dp)
                .clickable(enabled = false) { },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "How to Use Fynance",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                HelpItem(
                    icon = Icons.Default.Add,
                    title = "Create Activities",
                    description = "Tap the + button to create financial activities like 'Grocery Budget' or 'Entertainment'"
                )
                
                HelpItem(
                    icon = Icons.Default.Menu,
                    title = "Access Activities",
                    description = "Tap the sandwich menu (☰) to see all your activities and switch between them"
                )
                
                HelpItem(
                    icon = Icons.Rounded.Refresh,
                    title = "Mark Your Days",
                    description = "Tap any calendar day to mark it with ✓ (within budget) or ✗ (exceeded budget)"
                )
                
                HelpItem(
                    icon = Icons.Default.Info,
                    title = "Track Balance",
                    description = "Your current balance is shown above the home button and updates automatically"
                )
                
                HelpItem(
                    icon = Icons.Default.Menu,
                    title = "Manage Activities",
                    description = "Tap the ⋮ menu on any activity card to edit or delete it"
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Got it!")
                }
            }
        }
    }
}

@Composable
fun SettingsOverlay(onDismiss: () -> Unit, onBackToHome: () -> Unit) {
    var selectedCategory by remember { mutableStateOf("General") }
    val context = LocalContext.current
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable { onDismiss() }
    ) {
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
                .clickable(enabled = false) { },
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackToHome) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back to Home"
                        )
                    }
                    
                    Text(
                        text = "Settings",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Close"
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Settings content
                GeneralSettings()
            }
        }
    }
}

@Composable
fun GeneralSettings() {
    val context = LocalContext.current
    var autoNavigateToActiveMonth by remember { mutableStateOf(true) }
    var showNotifications by remember { mutableStateOf(true) }
    var firstTimeHint by remember { mutableStateOf(true) }
    
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SettingsSection(title = "Navigation")
        }
        
        item {
            SettingsSwitch(
                icon = Icons.Default.Menu,
                title = "Auto-navigate to active month",
                description = "Automatically show the month with most marked days when opening an activity",
                checked = autoNavigateToActiveMonth,
                onCheckedChange = { autoNavigateToActiveMonth = it }
            )
        }
        
        item {
            SettingsSection(title = "Notifications")
        }
        
        item {
            SettingsSwitch(
                icon = Icons.Default.Notifications,
                title = "Show notifications",
                description = "Display helpful notifications and tips",
                checked = showNotifications,
                onCheckedChange = { showNotifications = it }
            )
        }
        
        item {
            SettingsSwitch(
                icon = Icons.Default.Info,
                title = "Show first-time hints",
                description = "Display helpful hints for new users",
                checked = firstTimeHint,
                onCheckedChange = { firstTimeHint = it }
            )
        }
        
        item {
            SettingsSection(title = "About")
        }
        
        item {
            SettingsInfo(
                icon = Icons.Default.Info,
                title = "Version",
                value = "1.0.0"
            )
        }
        
        item {
            SettingsInfo(
                icon = Icons.Default.Info,
                title = "Developer",
                value = "Celebronz Apps"
            )
        }
        
        item {
            SettingsSection(title = "Contact Us")
        }
        
        item {
            SettingsButton(
                icon = Icons.Default.Email,
                title = "Email",
                description = "celebronzc@gmail.com",
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.parse("mailto:celebronzc@gmail.com")
                        putExtra(Intent.EXTRA_SUBJECT, "Fynance App Support")
                    }
                    context.startActivity(intent)
                }
            )
        }
        
        item {
            SettingsButton(
                icon = Icons.Default.Phone,
                title = "Phone",
                description = "0114458554",
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:0114458554")
                    }
                    context.startActivity(intent)
                }
            )
        }
        
        item {
            SettingsButton(
                icon = Icons.Default.Info,
                title = "WhatsApp",
                description = "Chat with us on WhatsApp",
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("https://wa.me/qr/UPLJCSNH7NISK1")
                    }
                    context.startActivity(intent)
                }
            )
        }
    }
}





@Composable
fun SettingsSection(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun SettingsSwitch(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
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
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    lineHeight = 18.sp
                )
            }
            
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                    checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsDropdown(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        lineHeight = 18.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedOption,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                onOptionSelected(option)
                                expanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit,
    isDestructive: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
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
                tint = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
fun SettingsInfo(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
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
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = value,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun HelpItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier
                .size(24.dp)
                .padding(top = 2.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            
            Text(
                text = description,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                lineHeight = 16.sp
            )
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun CalendarApp() {
    var showSplash by remember { mutableStateOf(true) }
    var showWelcome by remember { mutableStateOf(false) }
    var selectedMonth by remember { mutableStateOf(LocalDate.now().monthValue) }
    var showActivityDialog by remember { mutableStateOf(false) }
    var showSidePanel by remember { mutableStateOf(false) }
    var activities by remember { mutableStateOf(mutableListOf<ActivityData>()) }
    var currentView by remember { mutableStateOf<ViewType>(ViewType.MainCalendar) }
    var selectedActivity by remember { mutableStateOf<ActivityData?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var activityToDelete by remember { mutableStateOf<ActivityData?>(null) }
    var activityToEdit by remember { mutableStateOf<ActivityData?>(null) }
    var refreshTrigger by remember { mutableStateOf(0) }
    var showHelp by remember { mutableStateOf(false) }
    var showFirstTimeHint by remember { mutableStateOf(true) }
    var showSettings by remember { mutableStateOf(false) }
    
    // Get context for data persistence
    val context = LocalContext.current
    
    // Check if this is the first time opening the app
    LaunchedEffect(Unit) {
        delay(2000)
        showSplash = false
        
        val sharedPrefs = context.getSharedPreferences("CalendarApp", Context.MODE_PRIVATE)
        val isFirstTime = sharedPrefs.getBoolean("is_first_time", true)
        
        if (isFirstTime) {
            showWelcome = true
        }
    }
    
    if (showSplash) {
        SplashScreen()
    } else if (showWelcome) {
        WelcomeScreen(
            onGetStarted = {
                // Mark that the user has seen the welcome screen
                val sharedPrefs = context.getSharedPreferences("CalendarApp", Context.MODE_PRIVATE)
                sharedPrefs.edit().putBoolean("is_first_time", false).apply()
                showWelcome = false
            }
        )
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(
                targetState = currentView,
                transitionSpec = {
                    slideInHorizontally(
                        animationSpec = tween(400, easing = FastOutSlowInEasing)
                    ) { fullWidth -> fullWidth } + fadeIn(
                        animationSpec = tween(400)
                    ) togetherWith slideOutHorizontally(
                        animationSpec = tween(400, easing = FastOutSlowInEasing)
                    ) { fullWidth -> -fullWidth } + fadeOut(
                        animationSpec = tween(400)
                    )
                },
                label = "view_transition"
            ) { view ->
                when (view) {
                    ViewType.MainCalendar -> {
                        // Main calendar view
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {
                            // Top bar with sandwich menu
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { showSidePanel = true }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = "Menu",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                
                                Text(
                                    text = "Fynance",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                
                                IconButton(
                                    onClick = { showHelp = true }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Help",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Month selector
                            MonthSelector(
                                selectedMonth = selectedMonth,
                                onMonthSelected = { selectedMonth = it }
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Calendar
                            MonthCalendar(
                                month = selectedMonth,
                                year = 2025,
                                markedDays = mutableMapOf(),
                                onDayMarked = { _, _ -> } // No-op for main calendar
                            )
                            
                            // Calendar takes full height
                            Spacer(modifier = Modifier.weight(1f))
                            

                        }
                        
                        // Help overlay
                        if (showHelp) {
                            HelpOverlay(
                                onDismiss = { showHelp = false }
                            )
                        }
                        
                        // Settings overlay
                        if (showSettings) {
                            SettingsOverlay(
                                onDismiss = { showSettings = false },
                                onBackToHome = { 
                                    showSettings = false
                                    currentView = ViewType.MainCalendar
                                    selectedActivity = null
                                }
                            )
                        }
                    }
                    
                    ViewType.ActivityCalendar -> {
                        // Activity-specific calendar view
                        selectedActivity?.let { activity ->
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp)
                            ) {
                                // Top bar with back arrow and activity name
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Back arrow button
                                    IconButton(
                                        onClick = { 
                                            currentView = ViewType.MainCalendar
                                            selectedActivity = null
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ArrowBack,
                                            contentDescription = "Back to Home",
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    
                                    Text(
                                        text = activity.activity,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.weight(1f)
                                    )
                                    
                                    Row {
                                        // Refresh balance button
                                        var isRefreshing by remember { mutableStateOf(false) }
                                        val rotation by animateFloatAsState(
                                            targetValue = if (isRefreshing) 360f else 0f,
                                            animationSpec = tween(1000, easing = LinearEasing),
                                            label = "rotation"
                                        )
                                        
                                        IconButton(
                                            onClick = { 
                                                isRefreshing = true
                                                refreshTrigger++
                                                // Reset rotation after animation
                                                CoroutineScope(Dispatchers.Main).launch {
                                                    delay(1000)
                                                    isRefreshing = false
                                                }
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Refresh,
                                                contentDescription = "Refresh Balance",
                                                tint = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.graphicsLayer {
                                                    rotationZ = rotation
                                                }
                                            )
                                        }
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                // Show notification if we're viewing the most active month
                                val mostActiveMonth = findMostActiveMonth(activity)
                                var showAutoNavigateNotification by remember { mutableStateOf(false) }
                                
                                // Show notification when activity is first opened and we're on the most active month
                                LaunchedEffect(activity.activity) {
                                    if (selectedMonth == mostActiveMonth && activity.markedDays.isNotEmpty()) {
                                        showAutoNavigateNotification = true
                                        delay(3000) // Auto-dismiss after 3 seconds
                                        showAutoNavigateNotification = false
                                    }
                                }
                                
                                if (showAutoNavigateNotification) {
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 8.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Info,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            
                                            Spacer(modifier = Modifier.width(8.dp))
                                            
                                            Text(
                                                text = "Showing ${getMonthName(selectedMonth)} - your most active month",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                                lineHeight = 16.sp
                                            )
                                        }
                                    }
                                }
                                
                                // Month selector
                                MonthSelector(
                                    selectedMonth = selectedMonth,
                                    onMonthSelected = { selectedMonth = it }
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                // Calendar
                                MonthCalendar(
                                    month = selectedMonth,
                                    year = 2025,
                                    markedDays = activity.markedDays,
                                    onDayMarked = { day, mark ->
                                        if (mark != null) {
                                            activity.markedDays["$selectedMonth-$day"] = mark
                                        } else {
                                            activity.markedDays.remove("$selectedMonth-$day")
                                        }
                                        // Force recomposition
                                        activities = activities.toMutableList()
                                        // Save activities to persistent storage
                                        saveActivities(context, activities)
                                    }
                                )
                                
                                // Calendar takes full height
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
            
            // Add Activity FAB (positioned at bottom right)
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomEnd
            ) {
                AnimatedVisibility(
                    visible = currentView == ViewType.MainCalendar && !showSettings,
                    enter = scaleIn(
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeIn(animationSpec = tween(300)),
                    exit = scaleOut(
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeOut(animationSpec = tween(300))
                ) {
                    FloatingActionButton(
                        onClick = { showActivityDialog = true },
                        modifier = Modifier
                            .padding(16.dp)
                            .graphicsLayer {
                                shadowElevation = 8f
                                shape = RoundedCornerShape(16.dp)
                            },
                        containerColor = MaterialTheme.colorScheme.primary,
                        elevation = FloatingActionButtonDefaults.elevation(
                            defaultElevation = 8.dp
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Activity",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                
                // Load saved data when the app starts
                LaunchedEffect(Unit) {
                    loadActivities(context)?.let { savedActivities ->
                        activities = savedActivities.toMutableList()
                    }
                }
            }
            
            // Balance Display Slot (above home button)
            if (currentView == ViewType.ActivityCalendar && selectedActivity != null) {
                // Use refreshTrigger to force recalculation
                val currentBalance = calculateCurrentBalance(selectedActivity!!)
                refreshTrigger // This forces recomposition when refreshTrigger changes
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 32.dp)
                            .padding(bottom = 80.dp)
                            .graphicsLayer {
                                shadowElevation = 8f
                                shape = RoundedCornerShape(16.dp)
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Current Balance",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                            )
                            Text(
                                text = "$${String.format("%.2f", currentBalance)}",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            // Deductible information
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "Deductible",
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                                    )
                                    Text(
                                        text = "$${String.format("%.2f", selectedActivity!!.amountDeductible)}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                                
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "Total Deducted",
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                                    )
                                    val totalDeducted = selectedActivity!!.startingBalance - currentBalance
                                    Text(
                                        text = "$${String.format("%.2f", totalDeducted)}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            // First-time hint (above home button)
            if (activities.isEmpty() && showFirstTimeHint && currentView == ViewType.MainCalendar) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 80.dp), // Position above home button
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            
                            Spacer(modifier = Modifier.width(12.dp))
                            
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Get Started with Fynance",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Tap the + button to create your first financial activity and start tracking your budget!",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                    lineHeight = 16.sp
                                )
                            }
                            
                            IconButton(
                                onClick = { showFirstTimeHint = false },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Dismiss",
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
            
            // Persistent Home Button (always visible at bottom center)
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {
                AnimatedVisibility(
                    visible = !showSettings,
                    enter = scaleIn(
                        animationSpec = tween(400, easing = FastOutSlowInEasing)
                    ) + fadeIn(animationSpec = tween(400)),
                    exit = scaleOut(
                        animationSpec = tween(400, easing = FastOutSlowInEasing)
                    ) + fadeOut(animationSpec = tween(400))
                ) {
                    FloatingActionButton(
                        onClick = { 
                            currentView = ViewType.MainCalendar
                            selectedActivity = null
                            showSidePanel = false
                        },
                        modifier = Modifier
                            .padding(bottom = 16.dp)
                            .graphicsLayer {
                                shadowElevation = 12f
                                shape = RoundedCornerShape(20.dp)
                            },
                        containerColor = MaterialTheme.colorScheme.secondary,
                        elevation = FloatingActionButtonDefaults.elevation(
                            defaultElevation = 12.dp
                        )
                    ) {
                        Text(
                            text = "🏠",
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onSecondary
                        )
                    }
                }
            }
            
            // Side Panel (Hidden by default)
            AnimatedVisibility(
                visible = showSidePanel,
                enter = slideInHorizontally(
                    animationSpec = tween(400, easing = FastOutSlowInEasing)
                ) { fullWidth -> -fullWidth } + fadeIn(
                    animationSpec = tween(400)
                ),
                exit = slideOutHorizontally(
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) { fullWidth -> -fullWidth } + fadeOut(
                    animationSpec = tween(300)
                )
            ) {
                if (showSidePanel) {
                    SidePanel(
                        activities = activities,
                        onClose = { showSidePanel = false },
                        onActivitySelected = { activity ->
                            selectedActivity = activity
                            // Automatically set the month to the most active month for this activity
                            val mostActiveMonth = findMostActiveMonth(activity)
                            selectedMonth = mostActiveMonth
                            currentView = ViewType.ActivityCalendar
                            showSidePanel = false
                        },
                        onActivityEdit = { activity ->
                            activityToEdit = activity
                            showEditDialog = true
                            showSidePanel = false
                        },
                        onActivityDelete = { activity ->
                            activityToDelete = activity
                            showDeleteDialog = true
                            showSidePanel = false
                        },
                        onSettingsClick = {
                            showSettings = true
                            showSidePanel = false
                        }
                    )
                }
            }
            
            // Activity Dialog
            AnimatedVisibility(
                visible = showActivityDialog,
                enter = scaleIn(
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(300)),
                exit = scaleOut(
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(300))
            ) {
                if (showActivityDialog) {
                    ActivityDialog(
                        onDismiss = { showActivityDialog = false },
                        onSave = { activity ->
                            activities.add(activity)
                            // Save activities to persistent storage
                            saveActivities(context, activities)
                            showActivityDialog = false
                        }
                    )
                }
            }
            
            // Edit Activity Dialog
            if (showEditDialog && activityToEdit != null) {
                EditActivityDialog(
                    activity = activityToEdit!!,
                    onDismiss = { 
                        showEditDialog = false 
                        activityToEdit = null
                    },
                    onSave = { updatedActivity ->
                        val index = activities.indexOfFirst { it.activity == activityToEdit!!.activity }
                        if (index != -1) {
                            activities[index] = updatedActivity
                            if (selectedActivity?.activity == activityToEdit!!.activity) {
                                selectedActivity = updatedActivity
                            }
                            activities = activities.toMutableList()
                            // Save activities to persistent storage
                            saveActivities(context, activities)
                        }
                        showEditDialog = false
                        activityToEdit = null
                    }
                )
            }
            
            // Delete Confirmation Dialog
            if (showDeleteDialog && activityToDelete != null) {
                AlertDialog(
                    onDismissRequest = { 
                        showDeleteDialog = false 
                        activityToDelete = null
                    },
                    title = { Text("Delete Activity") },
                    text = { Text("Are you sure you want to delete '${activityToDelete!!.activity}'? This action cannot be undone.") },
                    confirmButton = {
                        Button(
                            onClick = {
                                activities.removeAll { it.activity == activityToDelete!!.activity }
                                if (currentView == ViewType.ActivityCalendar && selectedActivity?.activity == activityToDelete!!.activity) {
                                    currentView = ViewType.MainCalendar
                                    selectedActivity = null
                                }
                                activities = activities.toMutableList()
                                // Save activities to persistent storage
                                saveActivities(context, activities)
                                showDeleteDialog = false
                                activityToDelete = null
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("Delete")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = { 
                                showDeleteDialog = false 
                                activityToDelete = null
                            }
                        ) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}

// Data classes and enums
data class ActivityData(
    val activity: String,
    val startingBalance: Double,
    val amountDeductible: Double,
    val markedDays: MutableMap<String, String>
)

sealed class ViewType {
    object MainCalendar : ViewType()
    object ActivityCalendar : ViewType()
}

// Function to calculate current balance based on ticks
fun calculateCurrentBalance(activity: ActivityData): Double {
    val totalTicks = activity.markedDays.values.count { it == "✓" }
    val totalDeducted = totalTicks * activity.amountDeductible
    return activity.startingBalance - totalDeducted
}

// Function to find the month with the most marked days for an activity
fun findMostActiveMonth(activity: ActivityData): Int {
    val monthCounts = mutableMapOf<Int, Int>()
    
    // Count marked days per month
    activity.markedDays.keys.forEach { dayKey ->
        val parts = dayKey.split("-")
        if (parts.size == 2) {
            val month = parts[0].toIntOrNull()
            if (month != null && month in 1..12) {
                monthCounts[month] = monthCounts.getOrDefault(month, 0) + 1
            }
        }
    }
    
    // Return the month with the most marked days, or current month if none found
    return monthCounts.maxByOrNull { it.value }?.key ?: LocalDate.now().monthValue
}

// Helper function to get month name from month number
fun getMonthName(monthNumber: Int): String {
    val months = listOf("January", "February", "March", "April", "May", "June",
                        "July", "August", "September", "October", "November", "December")
    return if (monthNumber in 1..12) months[monthNumber - 1] else "Unknown"
}

// Data persistence functions
fun saveActivities(context: Context, activities: List<ActivityData>) {
    val sharedPrefs = context.getSharedPreferences("CalendarApp", Context.MODE_PRIVATE)
    val editor = sharedPrefs.edit()
    
    // Save activities count
    editor.putInt("activities_count", activities.size)
    
    // Save each activity
    activities.forEachIndexed { index, activity ->
        val prefix = "activity_$index"
        editor.putString("${prefix}_name", activity.activity)
        editor.putFloat("${prefix}_starting_balance", activity.startingBalance.toFloat())
        editor.putFloat("${prefix}_amount_deductible", activity.amountDeductible.toFloat())
        
        // Save marked days
        val markedDaysJson = activity.markedDays.entries.joinToString(";") { "${it.key}=${it.value}" }
        editor.putString("${prefix}_marked_days", markedDaysJson)
    }
    
    editor.apply()
}

fun loadActivities(context: Context): List<ActivityData>? {
    val sharedPrefs = context.getSharedPreferences("CalendarApp", Context.MODE_PRIVATE)
    val activitiesCount = sharedPrefs.getInt("activities_count", 0)
    
    if (activitiesCount == 0) return null
    
    val activities = mutableListOf<ActivityData>()
    
    for (index in 0 until activitiesCount) {
        val prefix = "activity_$index"
        val name = sharedPrefs.getString("${prefix}_name", "") ?: ""
        val startingBalance = sharedPrefs.getFloat("${prefix}_starting_balance", 0f).toDouble()
        val amountDeductible = sharedPrefs.getFloat("${prefix}_amount_deductible", 0f).toDouble()
        
        // Load marked days
        val markedDaysJson = sharedPrefs.getString("${prefix}_marked_days", "") ?: ""
        val markedDays = mutableMapOf<String, String>()
        
        if (markedDaysJson.isNotEmpty()) {
            markedDaysJson.split(";").forEach { entry ->
                val parts = entry.split("=")
                if (parts.size == 2) {
                    markedDays[parts[0]] = parts[1]
                }
            }
        }
        
        activities.add(ActivityData(name, startingBalance, amountDeductible, markedDays))
    }
    
    return activities
}

@Composable
fun MonthSelector(
    selectedMonth: Int,
    onMonthSelected: (Int) -> Unit
) {
    val months = listOf("January", "February", "March", "April", "May", "June",
                        "July", "August", "September", "October", "November", "December")
    
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(8.dp),
        horizontalArrangement = Arrangement.Center,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(months.size) { monthIndex ->
            val monthNumber = monthIndex + 1
            val isSelected = monthNumber == selectedMonth
            
            Box(
                modifier = Modifier
                    .width(200.dp)
                    .height(60.dp)
                    .padding(horizontal = 8.dp)
                    .clickable { onMonthSelected(monthNumber) }
                    .background(
                        color = if (isSelected) MaterialTheme.colorScheme.primary 
                               else Color.Transparent,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .border(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) MaterialTheme.colorScheme.primary 
                               else MaterialTheme.colorScheme.outline,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .graphicsLayer {
                        shadowElevation = if (isSelected) 8f else 0f
                        shape = RoundedCornerShape(16.dp)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = months[monthIndex],
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary 
                           else MaterialTheme.colorScheme.onSurface,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = if (isSelected) 16.sp else 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun MonthCalendar(
    month: Int, 
    year: Int,
    markedDays: MutableMap<String, String>,
    onDayMarked: (Int, String?) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var selectedDay by remember { mutableStateOf<Int?>(null) }
    
    val firstDayOfMonth = LocalDate.of(year, month, 1)
    val lastDayOfMonth = firstDayOfMonth.plusMonths(1).minusDays(1)
    val firstDayOfWeek = firstDayOfMonth.dayOfWeek.value % 7 // Sunday = 0
    
    val daysInMonth = lastDayOfMonth.dayOfMonth
    val monthName = firstDayOfMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
    
    Column {
        // Month header
        Text(
            text = monthName,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp)
        )
        
        // Day headers
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach { day ->
                Text(
                    text = day,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            width = 0.5.dp,
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(vertical = 4.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Calendar grid - Fixed layout
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            val totalWeeks = 6
            repeat(totalWeeks) { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    repeat(7) { dayOfWeek ->
                        val dayNumber = week * 7 + dayOfWeek - firstDayOfWeek + 1
                        val isValidDay = dayNumber > 0 && dayNumber <= daysInMonth
                        val mark = if (isValidDay) markedDays["$month-$dayNumber"] else null
                        
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .padding(2.dp)
                                .clickable(
                                    enabled = isValidDay
                                ) {
                                    selectedDay = dayNumber
                                    showDialog = true
                                }
                                .then(
                                    if (mark != null) {
                                        Modifier
                                            .background(
                                                color = if (mark == "✓") 
                                                    Color(0xFF4CAF50).copy(alpha = 0.3f)
                                                else 
                                                    Color(0xFFE57373).copy(alpha = 0.3f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .border(
                                                width = 2.dp,
                                                color = if (mark == "✓") 
                                                    Color(0xFF4CAF50).copy(alpha = 0.6f)
                                                else 
                                                    Color(0xFFE57373).copy(alpha = 0.6f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                    } else {
                                        Modifier
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isValidDay) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = dayNumber.toString(),
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    if (mark != null) {
                                        Text(
                                            text = mark,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (mark == "✓") Color.Green else Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    // Marking Dialog
    if (showDialog && selectedDay != null) {
        AlertDialog(
            onDismissRequest = { 
                showDialog = false 
                selectedDay = null
            },
            title = { Text("Mark Day ${selectedDay}") },
            text = { Text("Choose how to mark this day:") },
            confirmButton = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onDayMarked(selectedDay!!, "✓")
                            showDialog = false
                            selectedDay = null
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4CAF50).copy(alpha = 0.7f)
                        )
                    ) {
                        Text("✓ Tick", color = Color.White)
                    }
                    
                    Button(
                        onClick = {
                            onDayMarked(selectedDay!!, "✗")
                            showDialog = false
                            selectedDay = null
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE57373).copy(alpha = 0.7f)
                        )
                    ) {
                        Text("✗ X", color = Color.White)
                    }
                    
                    TextButton(
                        onClick = {
                            onDayMarked(selectedDay!!, null)
                            showDialog = false
                            selectedDay = null
                        }
                    ) {
                        Text("Remove Mark")
                    }
                }
            }
        )
    }
}

@Composable
fun SidePanel(
    activities: List<ActivityData>,
    onClose: () -> Unit,
    onActivitySelected: (ActivityData) -> Unit,
    onActivityEdit: (ActivityData) -> Unit,
    onActivityDelete: (ActivityData) -> Unit,
    onSettingsClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onClose() }
    ) {
        Card(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .width(300.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Activities",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Close"
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Activities list with weight
                Column(modifier = Modifier.weight(1f)) {
                    if (activities.isEmpty()) {
                        Text(
                            text = "No activities yet.\nTap the + button to add one!",
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    } else {
                        LazyColumn {
                            items(activities) { activity ->
                                ActivityItem(
                                    activity = activity,
                                    onClick = { onActivitySelected(activity) },
                                    onLongPress = { onActivityEdit(activity) },
                                    onDelete = { onActivityDelete(activity) }
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }
                
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSettingsClick() },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        
                        Spacer(modifier = Modifier.width(12.dp))
                        
                        Text(
                            text = "Settings",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityItem(
    activity: ActivityData,
    onClick: () -> Unit,
    onLongPress: () -> Unit,
    onDelete: () -> Unit
) {
    var showOptions by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .graphicsLayer {
                shadowElevation = 4f
                shape = RoundedCornerShape(12.dp)
            },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = activity.activity,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Balance: $${String.format("%.2f", calculateCurrentBalance(activity))}",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
                
                IconButton(
                    onClick = { showOptions = !showOptions }
                ) {
                    Text("⋮", fontSize = 20.sp)
                }
            }
            
            AnimatedVisibility(
                visible = showOptions,
                enter = scaleIn(
                    animationSpec = tween(200, easing = FastOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(200)),
                exit = scaleOut(
                    animationSpec = tween(200, easing = FastOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(200))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(
                        onClick = {
                            onLongPress()
                            showOptions = false
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("✏️ Edit")
                    }
                    
                    TextButton(
                        onClick = {
                            onDelete()
                            showOptions = false
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("🗑️ Delete")
                    }
                }
            }
        }
    }
}

@Composable
fun EditActivityDialog(
    activity: ActivityData,
    onDismiss: () -> Unit,
    onSave: (ActivityData) -> Unit
) {
    var activityName by remember { mutableStateOf(activity.activity) }
    var startingBalance by remember { mutableStateOf(activity.startingBalance.toString()) }
    var amountDeductible by remember { mutableStateOf(activity.amountDeductible.toString()) }
    
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Edit Activity",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Activity input
                OutlinedTextField(
                    value = activityName,
                    onValueChange = { activityName = it },
                    label = { Text("Activity") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Starting balance input
                OutlinedTextField(
                    value = startingBalance,
                    onValueChange = { startingBalance = it },
                    label = { Text("Starting Balance") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Amount deductible input
                OutlinedTextField(
                    value = amountDeductible,
                    onValueChange = { amountDeductible = it },
                    label = { Text("Amount Deductible") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }
                    
                    Button(
                        onClick = {
                            if (activityName.isNotBlank() && startingBalance.isNotBlank() && amountDeductible.isNotBlank()) {
                                onSave(
                                    ActivityData(
                                        activity = activityName,
                                        startingBalance = startingBalance.toDoubleOrNull() ?: 0.0,
                                        amountDeductible = amountDeductible.toDoubleOrNull() ?: 0.0,
                                        markedDays = activity.markedDays // Preserve existing marks
                                    )
                                )
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = activityName.isNotBlank() && startingBalance.isNotBlank() && amountDeductible.isNotBlank()
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityDialog(
    onDismiss: () -> Unit,
    onSave: (ActivityData) -> Unit
) {
    var activity by remember { mutableStateOf("") }
    var startingBalance by remember { mutableStateOf("") }
    var amountDeductible by remember { mutableStateOf("") }
    
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Add New Activity",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Activity input
                OutlinedTextField(
                    value = activity,
                    onValueChange = { activity = it },
                    label = { Text("Activity") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Starting balance input
                OutlinedTextField(
                    value = startingBalance,
                    onValueChange = { startingBalance = it },
                    label = { Text("Starting Balance") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Amount deductible input
                OutlinedTextField(
                    value = amountDeductible,
                    onValueChange = { amountDeductible = it },
                    label = { Text("Amount Deductible") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }
                    
                    Button(
                        onClick = {
                            if (activity.isNotBlank() && startingBalance.isNotBlank() && amountDeductible.isNotBlank()) {
                                onSave(
                                    ActivityData(
                                        activity = activity,
                                        startingBalance = startingBalance.toDoubleOrNull() ?: 0.0,
                                        amountDeductible = amountDeductible.toDoubleOrNull() ?: 0.0,
                                        markedDays = mutableMapOf()
                                    )
                                )
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = activity.isNotBlank() && startingBalance.isNotBlank() && amountDeductible.isNotBlank()
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalendarAppPreview() {
    SimpleCalenderTheme {
        CalendarApp()
    }
}