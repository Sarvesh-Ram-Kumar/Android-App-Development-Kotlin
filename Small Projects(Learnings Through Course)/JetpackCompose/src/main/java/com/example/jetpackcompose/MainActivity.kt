package com.example.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding -> 2.dp
                    JetpackComposeTheme {
                        GreetingImage(stringResource(R.string.jetpack_compose_tutorial),message2= stringResource(R.string.jetpack_compose_is_a_modern))
                    }
                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String,message2: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        fontSize = 24.sp,
        modifier = modifier
            .padding(16.dp)
    )
    Text(
        text = message2,
        fontSize = 16.sp,
        modifier = modifier
            .padding(8.dp)
    )
}
@Composable
fun GreetingImage(message: String,message2: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)
    Column{
        Image(
            painter = image,
            contentDescription = null,
            alpha = 0.5F
        )
        GreetingText(
            message = message,
            message2 = message2,
            modifier = Modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackComposeTheme {
        GreetingImage(stringResource(R.string.jetpack_compose_tutorial),message2= stringResource(R.string.jetpack_compose_is_a_modern))
    }
}