package com.example.myapplication_tabs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        setSupportActionBar(toolbar)

        // Añadimos pestañas
        tabLayout.addTab(tabLayout.newTab().setText("TAB1"))
        tabLayout.addTab(tabLayout.newTab().setText("TAB2"))
        tabLayout.addTab(tabLayout.newTab().setText("TAB3"))

        // Por defecto mostrar primer fragment
        toolbar.title = "Inicio"
        replaceFragment(Fragment1())

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> {
                        toolbar.title = "Tab 1"
                        replaceFragment(Fragment1())
                    }
                    1 -> {
                        toolbar.title = "Tab 2"
                        replaceFragment(Fragment2())
                    }
                    2 -> {
                        toolbar.title = "Tab 3"
                        replaceFragment(Fragment3())
                    }
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun replaceFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
