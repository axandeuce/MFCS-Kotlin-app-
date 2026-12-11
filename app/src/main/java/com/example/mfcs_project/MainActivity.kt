package com.example.mfcs_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mfcs_project.ui.theme.MFCSKotlinappTheme
import kotlinx.coroutines.launch

private val MainBgBlack = Color(0xFF000000)
private val MainCardDark = Color(0xFF141414)
private val MainAccentRed = Color(0xFFE50914)
private val MainBorderGray = Color(0xFF262626)
private val MainTextWhite = Color(0xFFFFFFFF)
private val MainTextGray = Color(0xFFA6A6A6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MFCSKotlinappTheme {
                MfcsMainScreen()
            }
        }
    }
}

@Composable
private fun MfcsMainScreen() {
    var currentUser by remember { mutableStateOf<AuthUserSession?>(null) }
    var showAuthSheet by remember { mutableStateOf(false) }
    var authInitialMode by remember { mutableStateOf(AuthMode.LOGIN) }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    if (showAuthSheet) {
        MfcsAuthBottomSheet(
            initialMode = authInitialMode,
            onDismiss = { showAuthSheet = false },
            onAuthSuccess = { session ->
                currentUser = session
                val message = if (session.isNewRegistration) {
                    "Бүртгэл амжилттай үүслээ, ${session.displayName}!"
                } else {
                    "Тавтай морил, ${session.displayName}!"
                }
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(message)
                }
            }
        )
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBgBlack),
        containerColor = MainBgBlack,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            AccountStatusBar(
                user = currentUser,
                onLoginClick = {
                    authInitialMode = AuthMode.LOGIN
                    showAuthSheet = true
                },
                onLogoutClick = {
                    currentUser = null
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Акаунтаас гарлаа.")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MainBgBlack)
                .padding(innerPadding)
        ) {
            MfcsAthletesScreen()
        }
    }
}

@Composable
private fun AccountStatusBar(
    user: AuthUserSession?,
    onLoginClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MainBgBlack)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                tint = if (user != null) MainAccentRed else MainTextGray
            )
            Column {
                Text(
                    text = user?.displayName ?: "Зочин хэрэглэгч",
                    color = MainTextWhite,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = user?.contact ?: "Нэвтэрч профайлаа холбоно уу",
                    color = MainTextGray,
                    fontSize = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        if (user == null) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MainAccentRed)
                    .clickable { onLoginClick() }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                Text(
                    text = "НЭВТРЭХ",
                    color = MainTextWhite,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MainCardDark)
                    .border(1.dp, MainBorderGray, RoundedCornerShape(8.dp))
                    .clickable { onLogoutClick() }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Logout,
                    contentDescription = "Гарах",
                    tint = MainTextGray
                )
                Text(
                    text = "ГАРАХ",
                    color = MainTextGray,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}