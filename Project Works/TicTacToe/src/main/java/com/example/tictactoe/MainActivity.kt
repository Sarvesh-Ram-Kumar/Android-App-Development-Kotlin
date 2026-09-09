package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TicTacToeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TicTacToeApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TicTacToeApp(modifier: Modifier = Modifier) {
    var board by remember {
        mutableStateOf(List(9) { "" }) // Stores the 9 spaces on the board
    }
    var currentPlayer by remember {
        mutableStateOf("X") // Keeps track of whose turn it is
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tic Tac Toe",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "$currentPlayer's turn",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        TicTacToeBoard(
            board = board,
            onCellClick = { index ->
                board = board.toMutableList().also {
                    it[index] = currentPlayer // Put X or O into the clicked cell
                }

                currentPlayer = if (currentPlayer == "X") "O" else "X" // Switch player
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                board = List(9) { "" } // Clear the board
                currentPlayer = "X" // X starts again
            }
        ) {
            Text("New Game")
        }
    }
}

@Composable
fun TicTacToeBoard(
    board: List<String>,
    onCellClick: (Int) -> Unit
) {
    Column {
        for (row in 0..2) {
            Row {
                for (column in 0..2) {
                    val index = row * 3 + column // Convert row and column to a board index

                    TicTacToeCell(
                        value = board[index],
                        onClick = {
                            if (board[index] == "") {
                                onCellClick(index) // Tell the app which cell was clicked
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TicTacToeCell(
    value: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(100.dp)
            .padding(4.dp)
    ) {
        Text(
            text = value,
            fontSize = 32.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TicTacToePreview() {
    TicTacToeTheme {
        TicTacToeApp()
    }
}