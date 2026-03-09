@file:OptIn(ExperimentalMaterial3Api::class)

package it.esercizio.tipsplitter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import it.esercizio.tipsplitter.ui.theme.TipSplitterTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {TipSplitterTheme {
            BaseFun(){

            }
        }

        }
    }
}
@Composable
fun BaseFun(contentFun : @Composable ()->Unit){
    Surface(modifier= Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally) {
            ViewPerPerson()
            Inf()
            TipPercent()
            contentFun()
        }

      
}

}


@Preview(showBackground= false)
@Composable
fun ViewPerPerson(){
        ElevatedCard(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(20.dp)) {
            Column(modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Text("ciaoo")
                Text("caioo2")
            }
    }
}
@Composable
fun Inf(){
    ElevatedCard(modifier = Modifier
        .fillMaxWidth()
        .height(150.dp)
        .padding(20.dp)) {
        Column() {
            Row() {
                Text("ciaooa")
                Text("    Ciaooo")
            }
            Row() {
                Text("ciaooa")
                Text("    Ciaooo")
            }
            Row() {
                Text("ciaooa")
                Text("    Ciaooo")
            }

        }
    }

}

@Composable
fun TipPercent(){
    Slider(state= SliderState(0F,1 ,{
        println("sss")

    }, )){

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TipSplitterTheme {
        BaseFun {

        }
    }
}