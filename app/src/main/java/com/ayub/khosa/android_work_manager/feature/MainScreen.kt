package com.ayub.khosa.android_work_manager.feature

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ayub.khosa.android_work_manager.feature.mylist.UserListScreen
import com.ayub.khosa.android_work_manager.utils.PrintLogs
import com.ayub.khosa.android_work_manager.utils.showToast

@SuppressLint("SuspiciousIndentation")
@Composable
fun MainScreen(description: String, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val viewModel: MainScreenViewModel = hiltViewModel()
    val blurUiState by viewModel.blurUiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.wrapContentSize(), contentAlignment = Alignment.Center
    ) {


        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center, // Centers children vertically in the main axis
            horizontalAlignment = Alignment.CenterHorizontally // Centers children horizontally in the cross axis
        ) {


            Text(
                text = description, style = MaterialTheme.typography.bodyMedium
            )

            Text(
                "Get observeDataworkinfo ", modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        viewModel.getHeroesfromdb()
                    })

            when (blurUiState) {
                is BlurUiState.Default -> {
                    PrintLogs.printInfo(" BlurUiState.Default ")
                }

                is BlurUiState.Loading -> {
                    PrintLogs.printInfo(" BlurUiState.Loading ")
                    Text(" Loading ")
                }

                is BlurUiState.Complete -> {
                    PrintLogs.printInfo(" BlurUiState.Complete ")

                    if ((blurUiState as BlurUiState.Complete).outputUri) {
                        viewModel.getHeroesfromdb()
                        val uiState by viewModel.uiState.collectAsState()
                        if (uiState.dbuserslist.size > 0) {
                            UserListScreen(
                                users = uiState.dbuserslist, onUserClick = {
                                    showToast(context = context, msg = "" + it.name + " clicked")
                                }, modifier = modifier
                            )
                        } else {
                            Text(text = "No registered faces Mat")
                        }
                    }
                }
            }
        }
    }


}