package com.example.zayyanstyles

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zayyanstyles.databinding.ActivityMainBinding
import com.example.zayyanstyles.databinding.ActivityMateriBinding
import com.google.android.material.tabs.TabLayoutMediator

class MateriActivity : AppCompatActivity() {

    companion object {
        @StringRes
        private val TAB_TITLES = intArrayOf(
            R.string.tab_materi_1,
            R.string.tab_materi_2
        )
    }

    private lateinit var binding : ActivityMateriBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMateriBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val sectionPageAdapter = SectionPageAdapter(this)


        with(binding){
            viewPager.adapter = sectionPageAdapter

            TabLayoutMediator(tabLayout, viewPager) {tab, position ->
                tab.text = resources.getString(TAB_TITLES[position])
            }.attach()
            supportActionBar?.elevation = 0f
        }

    }
}