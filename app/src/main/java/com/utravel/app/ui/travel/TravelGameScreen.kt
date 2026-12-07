package com.utravel.app.ui.travel

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.utravel.app.data.model.TravelQuestion
import com.utravel.app.data.repository.MockTravelRepository
import com.utravel.app.ui.theme.BlueBrand
import com.utravel.app.ui.theme.CoralBrand

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelGameScreen(
    navController: NavHostController,
    viewModel: TravelViewModel = viewModel(factory = TravelViewModelFactory())
) {
    val questions by viewModel.questions.collectAsState()
    val walletPoints by viewModel.walletPoints.collectAsState()
    val streak by viewModel.currentStreak.collectAsState()

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var showFact by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Travel Quiz", fontWeight = FontWeight.Bold) },
                actions = {
                    Column(horizontalAlignment = Alignment.End, modifier = Modifier.padding(end = 16.dp)) {
                        Text("${walletPoints} pts", color = BlueBrand, fontWeight = FontWeight.Bold)
                        Text("Streak: $streak", style = MaterialTheme.typography.labelSmall)
                    }
                }
            )
        }
    ) { padding ->
        if (questions.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (currentQuestionIndex < questions.size) {
            val question = questions[currentQuestionIndex]
            
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(20.dp)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LinearProgressIndicator(
                    progress = { (currentQuestionIndex + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = BlueBrand,
                    trackColor = BlueBrand.copy(alpha = 0.2f)
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = question.category.displayName,
                    style = MaterialTheme.typography.labelLarge,
                    color = CoralBrand
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = question.questionText,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                question.options.forEachIndexed { index, option ->
                    val isCorrect = index == question.correctOptionIndex
                    val isSelected = selectedOption == index
                    
                    Button(
                        onClick = {
                            if (selectedOption == null) {
                                selectedOption = index
                                if (isCorrect) {
                                    viewModel.addPoints(question.difficulty.pointReward)
                                } else {
                                    viewModel.resetStreak()
                                }
                                showFact = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = when {
                                selectedOption == null -> Color.White
                                isCorrect -> Color(0xFF4CAF50)
                                isSelected -> Color(0xFFF44336)
                                else -> Color.White
                            },
                            contentColor = if (selectedOption != null && (isCorrect || isSelected)) Color.White else Color.Black
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text(option, modifier = Modifier.padding(8.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                AnimatedVisibility(visible = showFact) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BlueBrand.copy(alpha = 0.1f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Did you know?", fontWeight = FontWeight.Bold, color = BlueBrand)
                            Text(question.funFact, style = MaterialTheme.typography.bodyMedium)
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = {
                                    currentQuestionIndex++
                                    selectedOption = null
                                    showFact = false
                                },
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Text("Next Question")
                            }
                        }
                    }
                }
            }
        } else {
            // Quiz Finished
            Column(
                modifier = Modifier.fillMaxSize().padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Quiz Complete!", style = MaterialTheme.typography.headlineMedium)
                Text("You earned points for your next booking.")
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = { navController.popBackStack() }) {
                    Text("Back to Home")
                }
            }
        }
    }
}

@Suppress("UNCHECKED_CAST")
class TravelViewModelFactory : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return TravelViewModel(MockTravelRepository()) as T
    }
}
