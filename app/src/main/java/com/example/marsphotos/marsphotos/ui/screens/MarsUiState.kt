package com.example.marsphotos.marsphotos.ui.screens

import com.example.marsphotos.marsphotos.model.Avatar

sealed interface MarsUiState {
    //data class Success(val photos: String) : MarsUiState
    data class Success(val photos: List<Avatar>) : MarsUiState
    object Error : MarsUiState
    object Loading : MarsUiState
}
