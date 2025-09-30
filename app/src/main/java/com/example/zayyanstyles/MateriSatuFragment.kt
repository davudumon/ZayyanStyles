package com.example.zayyanstyles

import Materi
import MateriAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zayyanstyles.databinding.FragmentMateriSatuBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [MateriSatuFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class MateriSatuFragment : Fragment() {

    private var _binding: FragmentMateriSatuBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: MateriAdapter

    private val dataList = listOf(
        Materi("Pertemuan 1", "Semangat Pagi teman-teman!", "01 Oktober 2025"),
        Materi("Pertemuan 2", "Semangat Siang teman-teman!", "08 Oktober 2025"),
        Materi("Pertemuan 3", "Semangat Sore teman-teman!", "15 Oktober 2025"),
        Materi("Pertemuan 4", "Semangat Malam teman-teman!", "22 Oktober 2025"),
        Materi("Pertemuan 5", "Semangat Belajar teman-teman!", "29 Oktober 2025"),
        Materi("Pertemuan 6", "Semangat Kerja teman-teman!", "05 November 2025"),
        Materi("Pertemuan 7", "Semangat Hidup teman-teman!", "12 November 2025"),
        Materi("Pertemuan 8", "Semangat Olahraga teman-teman!", "19 November 2025"),
        Materi("Pertemuan 9", "Semangat Berkarya teman-teman!", "26 November 2025"),
        Materi("Pertemuan 10", "Semangat Sukses teman-teman!", "03 Desember 2025")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMateriSatuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MateriAdapter(dataList) { materi ->
            Toast.makeText(requireContext(), "${materi.judul}", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerViewMateriSatu.layoutManager = LinearLayoutManager(context)
        binding.recyclerViewMateriSatu.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

