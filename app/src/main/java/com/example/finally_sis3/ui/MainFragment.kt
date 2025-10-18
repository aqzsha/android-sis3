package com.example.finally_sis3.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.finally_sis3.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnItem1.setOnClickListener {
            val action = MainFragmentDirections
                .actionMainFragmentToDetailFragment(
                    title = "Элемент 1",
                    description = "Элемент 1"
                )
                findNavController().navigate(action)
        }

        binding.btnItem2.setOnClickListener {
            val action = MainFragmentDirections
                .actionMainFragmentToDetailFragment(
                    title = "Элемент 2",
                    description = "Элемент 2"
                )
            findNavController().navigate(action)
        }

        binding.btnItem3.setOnClickListener {
            val action = MainFragmentDirections
                .actionMainFragmentToDetailFragment(
                    title = "Элемент 3",
                    description = "Элемент 3"
                )
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
