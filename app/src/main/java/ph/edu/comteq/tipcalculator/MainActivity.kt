package ph.edu.comteq.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ph.edu.comteq.tipcalculator.ui.theme.TipCalculatorTheme
import java.security.AllPermission
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TipCalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun EditNumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
    ){
    OutlinedTextField(
        label = {Text(label)},
        singleLine = true,
        modifier = modifier,
        value = value,
        onValueChange = onValueChange
    )


}

@Composable
fun TipCalculator(
    modifier: Modifier = Modifier,
    ){
    var amountInput by remember {mutableStateOf("")}
    var tipInput by remember {mutableStateOf("")}

    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipInput.toDoubleOrNull() ?: 0.0

    var roundUp by remember {mutableStateOf(false)}

    val tip = calculateTip(amount, tipPercent, roundUp)

    Column(modifier = Modifier.fillMaxSize()
        .padding(horizontal = 30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            "Calculate Tip",
            style = MaterialTheme.typography.displaySmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        EditNumberField(
            label = "Bill amount",
            value = amountInput,
            onValueChange = {amountInput = it },
            modifier = Modifier.padding(bottom = 16.dp)
                .fillMaxWidth()

        )

        EditNumberField(
            label = "Tip Percentage",
            value = tipInput,
            onValueChange = {tipInput = it },
            modifier = Modifier.padding(bottom = 16.dp)
                .fillMaxWidth()

        )
        RoundTheTipRow(
            roundUp = roundUp,
            onRoundUpChanged = { roundUp = it},
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            "Tip Amount: $tip",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}


@Composable
fun calculateTip(amount: Double, tipPercent: Double, roundUp: Boolean): String? {
    var tip = tipPercent / 100 * amount
    if (roundUp){
        tip = kotlin.math.ceil(tip)
    }
    return NumberFormat.getCurrencyInstance().format(tip)
}


@Composable
fun RoundTheTipRow(
    roundUp: Boolean,
    onRoundUpChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .size(40.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Text(
            "Round the tip"
        )
        Switch(
            checked = roundUp,
            onCheckedChange = onRoundUpChanged
        )
    }
}




@Preview(showBackground = true)
@Composable
fun TipCalculatorPreview() {
    TipCalculatorTheme {
        TipCalculator()
    }
}