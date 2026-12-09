package com.clearflow.tankcare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.clearflow.tankcare.data.local.ClearFlowDatabase
import com.clearflow.tankcare.data.repository.LeadRepository
import com.clearflow.tankcare.ui.ClearFlowScreen
import com.clearflow.tankcare.ui.ClearFlowViewModel
import com.clearflow.tankcare.ui.theme.ClearFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = ClearFlowDatabase.getInstance(applicationContext)
        val repository = LeadRepository(database.leadDao())

        setContent {
            ClearFlowTheme {
                val viewModel: ClearFlowViewModel = viewModel(
                    factory = ClearFlowViewModel.Factory(repository)
                )
                ClearFlowScreen(viewModel = viewModel)
            }
        }
    }
}
