package com.example.navigationlab

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var navControler : NavController
    private lateinit var drawer : DrawerLayout

    private lateinit var toggle : ActionBarDrawerToggle

    private lateinit var navigationView : NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        navigationView = findViewById(R.id.navigation_view)
        drawer = findViewById(R.id.drawer_layout)


        val navHost = supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
        navControler = navHost.navController
        NavigationUI.setupActionBarWithNavController(this,navControler)
        NavigationUI.setupWithNavController(navigationView,navControler)

         toggle = ActionBarDrawerToggle(
            this@MainActivity,
            drawer,
            R.string.compain,
            R.string.compain
        )

        drawer.addDrawerListener(  toggle)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toggle.syncState()

    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        if (drawer.isDrawerOpen(GravityCompat.START))
            drawer.closeDrawer(GravityCompat.START)
        else
            drawer.openDrawer(GravityCompat.START)


        return super.onOptionsItemSelected(item)
    }

    override fun onBackPressed() {
        if(drawer.isDrawerOpen(  GravityCompat.START)){
            drawer.closeDrawer(GravityCompat.START)
        }else{
            super.onBackPressed()
        }
    }


}