package com.example.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpack.ui.theme.JetpackTheme
import kotlinx.coroutines.flow.MutableStateFlow


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetpackTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}


class SharedViewModel : ViewModel() {

    val cnt1 = MutableStateFlow(0)
    val cnt2 = MutableStateFlow(0)
    val cnt3 = MutableStateFlow(0)

    fun incCnt1()
    {
        cnt1.value++
    }

    fun incCnt2()
    {
        cnt2.value++
    }

    fun incCnt3()
    {
        cnt3.value++
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val sharedViewModel: SharedViewModel = viewModel()

    NavHost(navController = navController, startDestination = "ekran1") {

        composable("ekran1") {
            Ekran1(sharedViewModel, onNavigate = {
                navController.navigate("ekran2")
            })
        }
        composable("ekran2") {
            Ekran2(sharedViewModel, onNavigate = {
                navController.navigate("ekran3")
            })
        }
        composable("ekran3") {
            Ekran3(sharedViewModel, onNavigate = {
                navController.navigate("ekran1") {
                    popUpTo("ekran1") {
                        inclusive = true
                    }
                }
            })
        }
    }
}


@Composable
fun Ekran1(viewModel: SharedViewModel, onNavigate: () -> Unit) {

    val cnt1 = viewModel.cnt1.collectAsState()
    val cnt2 = viewModel.cnt2.collectAsState()
    val cnt3 = viewModel.cnt3.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF7F0000)), // Red color
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "To jest ekran nr 1",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF0000))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk na nim został on dotknięty: ${cnt1.value} razy",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF0000))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Inne przyciski zostały dotknięte:",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF0000))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier
                .fillMaxWidth()

        )
        {
            Text(
                text = "Ekran nr 2: ${cnt2.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF00FF00))
                    .padding(16.dp)
            )
            Text(
                text = "Ekran nr 3: ${cnt3.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0000FF))
                    .padding(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk ekranu nr 1",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF0000))
                .clickable(onClick = { viewModel.incCnt1() })
                .padding(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Zmień ekran",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFF0000))
                .clickable(onClick = onNavigate)
                .padding(16.dp)
        )
    }
}

@Composable
fun Ekran2(viewModel: SharedViewModel, onNavigate: () -> Unit) {

    val cnt1 = viewModel.cnt1.collectAsState()
    val cnt2 = viewModel.cnt2.collectAsState()
    val cnt3 = viewModel.cnt3.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF007F00)), // Red color
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "To jest ekran nr 2",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF00FF00))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk na nim został on dotknięty: ${cnt2.value} razy",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF00FF00))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Inne przyciski zostały dotknięte:",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF00FF00))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier
                .fillMaxWidth()

        )
        {
            Text(
                text = "Ekran nr 1: ${cnt1.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFFF0000))
                    .padding(16.dp)
            )
            Text(
                text = "Ekran nr 3: ${cnt3.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0000FF))
                    .padding(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk ekranu nr 2",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF00FF00))
                .clickable(onClick = {viewModel.incCnt2()})
                .padding(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Zmień ekran",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF00FF00))
                .clickable(onClick = onNavigate)
                .padding(16.dp)
        )
    }
}

@Composable
fun Ekran3(viewModel: SharedViewModel, onNavigate: () -> Unit) {

    val cnt1 = viewModel.cnt1.collectAsState()
    val cnt2 = viewModel.cnt2.collectAsState()
    val cnt3 = viewModel.cnt3.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF00007F)), // Red color
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "To jest ekran nr 3",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0000FF))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk na nim został on dotknięty: ${cnt3.value} razy",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0000FF))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Inne przyciski zostały dotknięte:",
            fontSize = 16.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0000FF))
                .padding(16.dp)

        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier
                .fillMaxWidth()

        )
        {
            Text(
                text = "Ekran nr 1: ${cnt1.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFFF0000))
                    .padding(16.dp)
            )
            Text(
                text = "Ekran nr 2: ${cnt2.value} razy",
                fontSize = 16.sp,

                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF00FF00))
                    .padding(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Przycisk ekranu nr 3",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0000FF))
                .clickable(onClick = {viewModel.incCnt3()})
                .padding(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Zmień ekran",
            fontSize = 24.sp,

            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF0000FF))
                .clickable(onClick = onNavigate)
                .padding(16.dp)
        )
    }
}