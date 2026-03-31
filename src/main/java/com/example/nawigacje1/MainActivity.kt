package com.example.nawigacje1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.example.nawigacje1.data.dataSources.BeaconDataSource
import com.example.nawigacje1.domain.model.Beacon
import com.example.nawigacje1.ui.MainViewModel
import androidx.compose.ui.tooling.preview.Preview
import com.example.nawigacje1.ui.theme.Nawigacje1Theme

class MainActivity : ComponentActivity() {
    companion object {
        private const val BEACONS_FILE_NAME = "beacons.json"
    }
    private val dataSource = BeaconDataSource({assets.open(BEACONS_FILE_NAME)}) // otwieram plik json i przekazauję go jako funkcję InputStream i tworzę BeconDataSurce
    private val viewModel = MainViewModel(dataSource)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nawigacje1Theme {
                Scaffold( //Podstawowy layout
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    BeaconList( //lista beaconów
                        viewModel = viewModel, //przekazuję viewModel do ui
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        viewModel.loadBeacons()
    }
}

@Composable
fun BeaconList(
    viewModel: MainViewModel,
    modifier: Modifier
) {
    val beacons = viewModel.beacons.collectAsState() //pobieranie danych

    LazyColumn(modifier) {
        items (beacons.value) {beacon: Beacon -> //iteracja po każdym z elementów z listy
            Text(
                text = beacon.name,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Nawigacje1Theme {
//        Greeting("Android")
//    }
//}


//Cały flow do tej pory:
//beacons.json (assets)
//↓
//BeaconDataSource
//↓
//ViewModel (loadBeacons)
//↓
//StateFlow<List<Beacon>>
//↓
//collectAsState()
//↓
//LazyColumn (UI)