package com.inforcap.exampledrawerapp

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.navigation.NavigationView
import com.inforcap.exampledrawerapp.games.GamesFragment
import com.inforcap.exampledrawerapp.CarsFragment
import com.inforcap.exampledrawerapp.HomeFragment
import com.inforcap.exampledrawerapp.ProfileFragment
import com.inforcap.exampledrawerapp.SettingFragment
import com.inforcap.exampledrawerapp.RegistroFragment
import com.inforcap.exampledrawerapp.LugaresFragment
import com.inforcap.exampledrawerapp.LibraryActivity

class MainActivity : AppCompatActivity(),
    NavigationView.OnNavigationItemSelectedListener {

    private lateinit var toolbar: Toolbar
    private lateinit var bottomNavigationView: BottomNavigationView
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var fragmentManager: FragmentManager
    private lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Toolbar
        toolbar = findViewById(R.id.toolbar)
        toolbar.title = "Drawer App"
        setSupportActionBar(toolbar)

        // Drawer + toggle
        drawerLayout = findViewById(R.id.drawer_layout)
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.open_nav,
            R.string.close_nav
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // NavigationView (menú lateral)
        navigationView = findViewById(R.id.navigation_drawer)
        navigationView.setNavigationItemSelectedListener(this)

        // Bottom navigation
        bottomNavigationView = findViewById(R.id.bottomNavigationView)
        bottomNavigationView.setOnItemSelectedListener(object :
            NavigationBarView.OnItemSelectedListener {
            override fun onNavigationItemSelected(item: MenuItem): Boolean {
                return when (item.itemId) {
                    // Home: pantalla principal con saludo
                    R.id.bottom_home -> {
                        openFragment(HomeFragment())
                        true
                    }
                    R.id.bottom_profile -> {
                        openFragment(ProfileFragment())
                        true
                    }
                    R.id.bottom_settings -> {
                        openFragment(SettingFragment())
                        true
                    }
                    else -> false
                }
            }
        })

        // Fragment por defecto al iniciar la app: HOME
        fragmentManager = supportFragmentManager
        openFragment(HomeFragment())
    }

    private fun openFragment(fragment: Fragment) {
        val fragmentTransaction: FragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frame_container, fragment)
        fragmentTransaction.commit()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            // Home del menú lateral
            R.id.nav_home -> openFragment(HomeFragment())

            R.id.nav_profile -> openFragment(ProfileFragment())
            R.id.nav_settings -> openFragment(SettingFragment())

            R.id.nav_cars -> openFragment(CarsFragment())
            R.id.nav_registro -> openFragment(RegistroFragment())
            R.id.nav_games -> openFragment(GamesFragment())
            R.id.nav_lugares -> openFragment(LugaresFragment())

            R.id.nav_library -> {
                val intent = Intent(applicationContext, LibraryActivity::class.java)
                startActivity(intent)
                finish()
            }

            R.id.nav_logout -> {
                Toast.makeText(this, "Sesión finalizada", Toast.LENGTH_SHORT).show()
                finishAndRemoveTask()
                onDestroy()
            }
        }

        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}
