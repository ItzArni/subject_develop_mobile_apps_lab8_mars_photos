package com.example.marsphotos

import com.example.marsphotos.data.*
import com.example.marsphotos.network.*
import com.example.marsphotos.fake.*
import com.example.marsphotos.ui.screens.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import kotlinx.coroutines.delay
import org.junit.Test
import org.junit.Rule
import org.junit.Assert.*
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class MarsTests {
    @get:Rule val main = MainDispatcherRule()
    @Test fun networkMarsPhotosRepository_getMarsPhotos_verifyPhotoList() = runTest {
        val repository = NetworkMarsPhotosRepository(FakeMarsApiService())
        assertEquals(FakeDataSource.photosList, repository.getMarsPhotos())
    }
    @Test fun marsViewModel_getMarsPhotos_verifyMarsUiStateSuccess() = runTest {
        val vm = MarsViewModel(NetworkMarsPhotosRepository(FakeMarsApiService()))
        assertEquals(MarsUiState.Loading, vm.marsUiState)
        advanceUntilIdle()
        assertEquals(MarsUiState.Success(FakeDataSource.photosList), vm.marsUiState)
    }
    @Test fun networkFailureCanBeRetried() = runTest {
        var fail = true
        val repository = object : MarsPhotosRepository {
            override suspend fun getMarsPhotos(): List<MarsPhoto> {
                if (fail) throw IOException("offline")
                return FakeDataSource.photosList
            }
        }
        val vm = MarsViewModel(repository); advanceUntilIdle()
        assertEquals(MarsUiState.Error, vm.marsUiState)
        fail = false; vm.getMarsPhotos(); advanceUntilIdle()
        assertTrue(vm.marsUiState is MarsUiState.Success)
    }
    @Test fun retryCancelsPreviousRequest() = runTest {
        var cancellations = 0
        val repository = object : MarsPhotosRepository {
            override suspend fun getMarsPhotos(): List<MarsPhoto> {
                try { delay(1000) } catch (e: kotlinx.coroutines.CancellationException) { cancellations++; throw e }
                return emptyList()
            }
        }
        val vm = MarsViewModel(repository); runCurrent()
        vm.getMarsPhotos(); advanceUntilIdle()
        assertEquals(1, cancellations)
        assertEquals(MarsUiState.Success(emptyList()), vm.marsUiState)
    }
}
