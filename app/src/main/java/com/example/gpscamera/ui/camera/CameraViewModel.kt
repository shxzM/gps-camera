package com.example.gpscamera.ui.camera


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gpscamera.data.model.LocationData
import com.example.gpscamera.data.repository.LocationRepository
import kotlinx.coroutines.launch

class CameraViewModel(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _location = MutableLiveData<LocationData>()
    val location: LiveData<LocationData> get() = _location

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error

    fun fetchLocation() {
        viewModelScope.launch {
            val result = locationRepository.getCurrentLocation()
            result?.let {
                _location.postValue(
                    LocationData(
                        latitude = it.first,
                        longitude = it.second,
                        timestamp = System.currentTimeMillis()
                    )
                )
            }
        }
    }
}
