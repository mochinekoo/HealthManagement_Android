package mochineko.healthmanagement_android

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.room.TypeConverter
import androidx.room3.ColumnTypeConverters
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import mochineko.healthmanagement_android.data.BodyData
import mochineko.healthmanagement_android.data.BodyDataDao
import mochineko.healthmanagement_android.ui.theme.HealthManagement_AndroidTheme
import java.time.LocalDateTime
import java.util.Date

class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder<AppDatabase>(applicationContext, "app_database")
                .setDriver(AndroidSQLiteDriver())
                .build()
        val userDao = db.bodyDao()
        lifecycleScope.launch {
            val users: List<BodyData> = userDao.getAll()
            userDao.insertAll(
                BodyData(weight = 1.0f, createdTime = LocalDateTime.now())
            )
            Log.d("database", users.toString());
        }
        

        setContent {
            HealthManagement_AndroidTheme(
                darkTheme = isSystemInDarkTheme(),
                dynamicColor = true,
                content = {
                    val drawerState = rememberDrawerState(
                        initialValue = DrawerValue.Closed
                    )
                    val scope = rememberCoroutineScope()
                    Drawer(drawerState = drawerState, scope = scope){
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = { TopBar(drawerState = drawerState, scope = scope) },
                            bottomBar = { BottomBar() }) { innerPadding ->
                            Content()
                        }
                    }
                }
            )
        }
    }
}


@Composable
fun TopBar(drawerState: DrawerState, scope: CoroutineScope) {
    TopAppBar(
        title = {
            Text("2026年12月")
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    scope.launch {
                        drawerState.open()
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "メニューを開く"
                )
            }
        }
    )
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun Drawer(drawerState: DrawerState, scope: CoroutineScope, function: @Composable () -> Unit) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {

                Text(
                    text = "メニュー",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge
                )

                NavigationDrawerItem(
                    label = { Text("ホーム") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("設定") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        },
        content = {
            function()
        }
    )
}

@Preview(showBackground = true)
@Composable
fun Content() {

}

@Composable
fun BottomBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "ホーム"
                )
            },
            label = {
                Text("ホーム")
            }
        )
    }
}