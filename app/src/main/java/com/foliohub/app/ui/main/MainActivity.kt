package com.foliohub.app.ui.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.foliohub.app.R
import com.foliohub.app.databinding.ActivityMainBinding
import com.foliohub.app.ui.explore.ExploreFragment
import com.foliohub.app.ui.home.HomeFragment
import com.foliohub.app.ui.library.LibraryFragment
import com.foliohub.app.ui.profile.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_explore -> loadFragment(ExploreFragment())
                R.id.nav_library -> loadFragment(LibraryFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
            }
            true
        }
    }

    fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    fun loadFragmentFromHome(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragmentContainer, fragment)
            .commit()
        binding.bottomNavigation.selectedItemId = when (fragment) {
            is ExploreFragment -> R.id.nav_explore
            is LibraryFragment -> R.id.nav_library
            else -> R.id.nav_home
        }
    }
}