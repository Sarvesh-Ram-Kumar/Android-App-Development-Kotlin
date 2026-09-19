package com.example.mazesolver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mazesolver.ui.theme.MazeSolverTheme
import kotlin.math.sqrt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MazeSolverTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Maze(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Maze(name: String, modifier: Modifier = Modifier) {
    val level1 = listOf(
        "P", "", "", "", "", "", "", "", "",
        "", "W", "W", "W", "", "", "", "W", "",
        "", "", "", "W", "", "W", "", "W", "",
        "", "W", "", "W", "", "W", "", "W", "",
        "", "W", "", "", "", "W", "", "", "",
        "", "W", "W", "W", "", "W", "W", "W", "",
        "", "", "", "", "", "", "", "W", "",
        "", "W", "W", "W", "W", "W", "", "W", "",
        "", "", "", "", "", "", "", "", "G"
    )

    val level2 = listOf(
        "", "", "W", "", "", "", "W", "P", "",
        "", "W", "W", "", "W", "", "W", "", "",
        "", "", "", "", "W", "", "", "", "",
        "W", "W", "", "W", "W", "", "W", "W", "",
        "", "", "", "", "", "", "", "W", "",
        "", "W", "W", "W", "", "W", "", "W", "",
        "", "", "", "W", "", "W", "", "", "",
        "", "W", "", "", "", "W", "W", "W", "",
        "", "", "", "", "G", "", "", "", ""
    )

    val level3 = listOf(
        "", "W", "", "", "", "W", "", "", "",
        "", "W", "", "W", "P", "W", "", "W", "",
        "", "", "", "W", "", "", "", "W", "",
        "W", "W", "", "W", "W", "W", "", "W", "",
        "", "", "", "", "", "", "", "", "",
        "", "W", "W", "W", "", "W", "W", "W", "",
        "", "", "G", "W", "", "", "", "", "",
        "", "W", "W", "W", "", "W", "W", "W", "",
        "", "", "", "", "", "", "", "", ""
    )

    var currentLevel by remember {
        mutableStateOf(1)
    }

    var board by remember {
        mutableStateOf(level1)
    }

    var playerPosition by remember {
        mutableStateOf(0)
    }

    var hasWon by remember {
        mutableStateOf(false)
    }

    val size = sqrt(board.size.toDouble()).toInt()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        // Level selection
        Row {
            Button(
                onClick = {
                    currentLevel = 1
                    board = level1
                    playerPosition = 0
                    hasWon = false
                }
            ) {
                Text("Level 1")
            }
            Spacer(modifier = Modifier.size(10.dp))

            Button(
                onClick = {
                    currentLevel = 2
                    board = level2
                    playerPosition = 7
                    hasWon = false
                }
            ) {
                Text("Level 2")
            }
            Spacer(modifier = Modifier.size(10.dp))

            Button(
                onClick = {
                    currentLevel = 3
                    board = level3
                    playerPosition = 13
                    hasWon = false
                }
            ) {
                Text("Level 3")
            }
        }
        Spacer(modifier = Modifier.height(100.dp))

        Text(
            text = "Level $currentLevel",
            fontSize = 24.sp
        )

        Text(
            text = if (hasWon) "You Win!" else "Reach the goal!",
            fontSize = 20.sp
        )


        showboard(
            board = board,
            playerPosition = playerPosition,
            size = size
        )

    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    if (!hasWon) {
                        val new = playerPosition - size
                        if (new >= 0) {
                            if (board[new] != "W") {
                                if (board[new] == "G") {
                                    hasWon = true
                                }
                                board = board.toMutableList().also {
                                    it[playerPosition] = ""
                                    it[new] = "P"
                                }
                                playerPosition = new
                            }
                        }
                    }
                }
            ) {
                Text("W")
            }

            Row {
                Button(
                    onClick = {
                        if (!hasWon) {
                            val che = playerPosition % size
                            if (che != 0) {
                                val new = playerPosition - 1
                                if (board[new] != "W") {
                                    if (board[new] == "G") {
                                        hasWon = true
                                    }
                                    board = board.toMutableList().also {
                                        it[playerPosition] = ""
                                        it[new] = "P"
                                    }
                                    playerPosition = new
                                }
                            }
                        }
                    }
                ) {
                    Text("A")
                }

                Spacer(modifier = Modifier.size(40.dp))
                Button(
                    onClick = {
                        if (!hasWon) {
                            val che = playerPosition % size
                            if (che != size - 1) {
                                val new = playerPosition + 1
                                if (board[new] != "W") {
                                    if (board[new] == "G") {
                                        hasWon = true
                                    }
                                    board = board.toMutableList().also {
                                        it[playerPosition] = ""
                                        it[new] = "P"
                                    }
                                    playerPosition = new
                                }
                            }
                        }
                    }
                ) {
                    Text("D")
                }
            }

            Button(
                onClick = {
                    if (!hasWon) {
                        val new = playerPosition + size
                        if (new < board.size) {
                            if (board[new] != "W") {
                                if (board[new] == "G") {
                                    hasWon = true
                                }
                                board = board.toMutableList().also {
                                    it[playerPosition] = ""
                                    it[new] = "P"
                                }
                                playerPosition = new
                            }
                        }
                    }
                }
            ) {
                Text("S")
            }
        }
    }
}

@Composable
fun showboard(
    board: List<String>,
    playerPosition: Int,
    size: Int
) {
    Column {
        for (row in 0 until size) {
            Row {
                for (column in 0 until size) {

                    val index = row * size + column
                    val playerRow = playerPosition / size
                    val playerColumn = playerPosition % size
                    val isVisible =
                        index == playerPosition ||
                                row == playerRow && column == playerColumn - 1 ||
                                row == playerRow && column == playerColumn + 1 ||
                                row == playerRow - 1 && column == playerColumn ||
                                row == playerRow + 1 && column == playerColumn

                    val value = if (isVisible) board[index] else "D"

                    MazeCell(
                        value = value,
                        onClick = {}
                    )
                }
            }
        }
    }
}

@Composable
fun MazeCell(
    value: String,
    onClick: () -> Unit
) {
    val cellColor = when (value) {
        "W" -> Color(0xFF8B4513) // Wall
        "P" -> Color.Green       // Player
        "G" -> Color(0xFFFFD700) // Goal
        "D" -> Color.DarkGray    // Hidden
        else -> Color.Gray       // Normal
    }
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
            .padding(1.dp),
        shape = RoundedCornerShape(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = cellColor
        ),
        border = BorderStroke(1.dp, Color.Black)
    ) {
    }
}

@Preview(showBackground = true)
@Composable
fun MazeSolverPreview() {
    MazeSolverTheme {
        Maze("Android")
    }
}