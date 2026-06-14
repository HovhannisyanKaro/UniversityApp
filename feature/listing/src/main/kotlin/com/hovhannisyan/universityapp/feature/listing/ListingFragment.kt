package com.hovhannisyan.universityapp.feature.listing

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import com.hovhannisyan.universityapp.core.navigation.NavKeys
import com.hovhannisyan.universityapp.core.ui.collectWithLifecycle
import com.hovhannisyan.universityapp.domain.model.UniversityNavSerializer
import com.hovhannisyan.universityapp.feature.listing.ui.ListingScreen
import dagger.hilt.android.AndroidEntryPoint
import com.hovhannisyan.universityapp.core.R as CoreR

@AndroidEntryPoint
class ListingFragment : Fragment() {
    private val viewModel: ListingViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            MaterialTheme {
                val state by viewModel.state.collectAsStateWithLifecycle()
                ListingScreen(state = state, onIntent = viewModel::onIntent)
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        collectWithLifecycle(viewModel.effect) { handleEffect(it) }
        observeRefreshResult()
    }

    private fun observeRefreshResult() {
        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle ?: return
        savedStateHandle.getLiveData<Boolean>(NavKeys.RESULT_REFRESH)
            .observe(viewLifecycleOwner) { shouldRefresh ->
                if (shouldRefresh == true) {
                    viewModel.onIntent(ListingIntent.Refresh)
                    savedStateHandle[NavKeys.RESULT_REFRESH] = false
                }
            }
    }

    private fun handleEffect(effect: ListingEffect) {
        when (effect) {
            is ListingEffect.NavigateToDetails -> {
                val arg = UniversityNavSerializer.encode(effect.university)
                findNavController().navigate(
                    CoreR.id.detailsFragment,
                    bundleOf(NavKeys.ARG_UNIVERSITY to arg),
                )
            }
        }
    }
}
