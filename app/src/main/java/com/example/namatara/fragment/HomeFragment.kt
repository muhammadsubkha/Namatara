package com.example.namatara.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.namatara.DestinationAdapter
import com.example.namatara.api.ApiClient
import com.example.namatara.data.model.DestinationResponse
import com.example.namatara.databinding.HomefragmentactivityBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private var _binding: HomefragmentactivityBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: DestinationAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HomefragmentactivityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        fetchDataFromApi()
    }

    private fun setupRecyclerView() {
        val layoutManager = LinearLayoutManager(context)
        binding.rvDestination.layoutManager = layoutManager
    }

    private fun fetchDataFromApi() {
        ApiClient.instance.getDestinations().enqueue(object : Callback<DestinationResponse> {
            override fun onResponse(
                call: Call<DestinationResponse>,
                response: Response<DestinationResponse>
            ) {
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    val items = responseBody?.data ?: emptyList()
                    Log.d("HomeFragment", "Jumlah data diterima: ${items.size}")

                    adapter = DestinationAdapter(items)
                    binding.rvDestination.adapter = adapter
                } else {
                    Toast.makeText(context, "Gagal: ${response.message()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<DestinationResponse>, t: Throwable) {
                Toast.makeText(context, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                Log.e("HomeFragment", "Error: ${t.message}")
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}