package ni.edu.uam.pruebascalculadoracompose



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import ni.edu.uam.pruebascalculadoracompose.ui.theme.PruebasCalculadoraComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PruebasCalculadoraComposeTheme {
                PantallaCalculadora()
            }
        }
    }
}

@Composable
fun PantallaCalculadora() {

    val calculadora = Calculadora()
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {
                resultado = calculadora.sumar(5, 3).toString()
            }
        ) {
            Text("Calcular")
        }

        Text(
            text = resultado,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.testTag("resultado")
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaCalculadoraPreview() {
    PruebasCalculadoraComposeTheme {
        PantallaCalculadora()
    }
}