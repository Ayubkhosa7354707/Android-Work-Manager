package com.ayub.khosa.android_work_manager.feature

import android.annotation.SuppressLint
import android.content.Context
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
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.ayub.khosa.android_work_manager.R
import com.ayub.khosa.android_work_manager.utils.KEY_output_data
import com.ayub.khosa.android_work_manager.utils.PrintLogs

@SuppressLint("SuspiciousIndentation")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(  description: String, modifier: Modifier = Modifier) {


    val viewModel: MainScreenViewModel = hiltViewModel()


    val uiState by viewModel.blurUiState.collectAsStateWithLifecycle()



    Box(
            modifier = modifier.wrapContentSize(),
            contentAlignment = Alignment.Center
        ) {


            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center, // Centers children vertically in the main axis
                horizontalAlignment = Alignment.CenterHorizontally // Centers children horizontally in the cross axis
            ) {


                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    "Start One Time Worker ", modifier = Modifier
                        .padding(16.dp)
                        .clickable {

                            val randomInteger = (1..100).random()
                            viewModel.applyBlur(randomInteger)
                        })

                Text(
                    "Cancel One Time Worker ", modifier = Modifier
                        .padding(16.dp)
                        .clickable {

                            viewModel.cancelWork()
                        })
                when (uiState) {
                    is BlurUiState.Default -> {
                        PrintLogs.printInfo(" BlurUiState.Default ")
                    }

                    is BlurUiState.Loading -> {
                        PrintLogs.printInfo(" BlurUiState.Loading ")
                        Text(" Loading ")
                    }

                    is BlurUiState.Complete -> {
                        PrintLogs.printInfo(" BlurUiState.Complete ")
                        Text("  "+ (uiState as BlurUiState.Complete).outputUri)
                    }
                }

//                val context: Context = LocalContext.current
//                val workManager = remember { WorkManager.getInstance(context) }
//                val workInfos = workManager.getWorkInfosByTagLiveData("TAG_WORK_NAME").observeAsState()
//
//                workInfos.value?.forEach {workInfo->
//                    if (workInfo?.state == WorkInfo.State.SUCCEEDED) {
//                        val data = workInfo?.outputData?.getString(KEY_output_data)
//                        PrintLogs.printInfo(" data "+data)
//                        Text(" uiState Complete "+ data)
//                    }
//                }





            }
        }


}