package com.ahmaddudayef.moviesmade.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.ahmaddudayef.moviesmade.core.domain.usecase.MovieUseCase
import com.ahmaddudayef.moviesmade.core.domain.usecase.TvShowUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*

@FlowPreview
@ExperimentalCoroutinesApi
class SearchViewModel(
    private val movieUseCase: MovieUseCase,
    private val tvShowUseCase: TvShowUseCase
) : ViewModel() {

    val queryMovieChanel = MutableStateFlow("")
    val queryTvShowChannel = MutableStateFlow("")

    val searchMovieResult = queryMovieChanel
        .debounce(300)
        .distinctUntilChanged()
        .filter {
            it.trim().isNotEmpty()
        }
        .flatMapLatest {
            movieUseCase.searchMovies(it)
        }
        .asLiveData()

    val searchTvShowResult = queryTvShowChannel
        .debounce(300)
        .distinctUntilChanged()
        .filter {
            it.trim().isNotEmpty()
        }
        .flatMapConcat {
            tvShowUseCase.searchTvShow(it)
        }
        .asLiveData()

}