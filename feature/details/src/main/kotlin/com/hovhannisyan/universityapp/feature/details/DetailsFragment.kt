package com.hovhannisyan.universityapp.feature.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.hovhannisyan.universityapp.core.navigation.NavKeys
import com.hovhannisyan.universityapp.core.ui.collectWithLifecycle
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.feature.details.databinding.FragmentDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsFragment : Fragment() {
    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = requireNotNull(_binding)

    private val viewModel: DetailsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.setNavigationOnClickListener { viewModel.onIntent(DetailsIntent.Back) }
        binding.refreshButton.setOnClickListener { viewModel.onIntent(DetailsIntent.Refresh) }

        collectWithLifecycle(viewModel.state) { render(it) }
        collectWithLifecycle(viewModel.effect) { handleEffect(it) }
    }

    private fun render(state: DetailsState) {
        val university = state.university ?: return
        bind(university)
    }

    private fun bind(university: University) = with(binding) {
        val notAvailable = getString(R.string.value_not_available)

        nameTextView.text = university.name
        countryTextView.text = getString(
            R.string.country_with_code,
            university.country,
            university.alphaTwoCode,
        )
        stateTextView.text = university.stateProvince?.takeIf { it.isNotBlank() } ?: notAvailable
        webPagesTextView.text = university.webPages.joinToString("\n").ifBlank { notAvailable }
        domainsTextView.text = university.domains.joinToString("\n").ifBlank { notAvailable }
    }

    private fun handleEffect(effect: DetailsEffect) {
        when (effect) {
            DetailsEffect.CloseAndRefresh -> {
                findNavController().previousBackStackEntry
                    ?.savedStateHandle
                    ?.set(NavKeys.RESULT_REFRESH, true)
                findNavController().popBackStack()
            }

            DetailsEffect.NavigateBack -> findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
