package com.example.mypcviewer

import android.os.Bundle
import android.text.InputFilter
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationView
import org.json.JSONObject

// MainActivity is the app's "shell": it holds the toolbar and the side
// menu (Navigation Drawer), and swaps which screen (Fragment) is shown
// in the content area below the toolbar.
class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    // Same SharedPreferences file HomeFragment uses to remember the last
    // scanned QR Code - read here (not written) just to show the PC name
    // in the drawer header.
    private val PREFS_NAME = "MyPCViewerPrefs"
    private val LAST_SCAN_KEY = "lastScanJson"
    private val CUSTOM_PC_NAME_KEY = "customPcName"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView: NavigationView = findViewById(R.id.navigationView)

        // This connects the hamburger icon in the toolbar to the drawer,
        // so tapping it opens/closes the side menu.
        val drawerToggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.drawer_open,
            R.string.drawer_close
        )
        drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()

        // Fill in the drawer header (PC name) with
        // whatever was last scanned, if anything.
        setupDrawerHeader(navigationView)

        // Show the Home screen by default when the app first opens.
        if (savedInstanceState == null) {
            showScreen(HomeFragment())
        }

        // Runs whenever the user taps an item in the side menu.
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> showScreen(HomeFragment())
                R.id.nav_learn -> showScreen(LearnFragment())
                R.id.nav_tips -> showScreen(TipsFragment())
                R.id.nav_basic_problems -> showScreen(BasicProblemsFragment())
                R.id.nav_about -> showScreen(AboutFragment())
                R.id.nav_reset_scan -> showResetScanConfirmationDialog(navigationView)
            }
            drawerLayout.closeDrawers()
            true
        }
    }

    // Shows a confirmation dialog before resetting the scan and nickname.
    private fun showResetScanConfirmationDialog(navigationView: NavigationView) {
        AlertDialog.Builder(this)
            .setTitle("Reset scan")
            .setMessage("This will erase the last scanned hardware data and the custom PC name. Are you sure you want to continue?")
            .setPositiveButton("Reset") { _, _ ->
                performFullReset(navigationView)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // Clears all persisted data and refreshes the UI.
    private fun performFullReset(navigationView: NavigationView) {
        val sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        sharedPreferences.edit()
            .remove(LAST_SCAN_KEY)
            .remove(CUSTOM_PC_NAME_KEY)
            .apply()

        // Refresh the drawer header.
        setupDrawerHeader(navigationView)

        // Refresh HomeFragment if visible.
        val currentFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)
        if (currentFragment is HomeFragment) {
            currentFragment.resetScanData()
        }
    }

    // Refreshes the drawer header with the current PC name or nickname.
    fun refreshNavHeader() {
        val navigationView: NavigationView = findViewById(R.id.navigationView)
        setupDrawerHeader(navigationView)
    }

    // Reads the PC name to show in the drawer header.
    // It looks for a custom name first, then the last scanned QR code,
    // and finally a default text if nothing is found.
    private fun setupDrawerHeader(navigationView: NavigationView) {
        val headerView = navigationView.getHeaderView(0) ?: return

        // Programmatically handle status bar insets for the header.
        // This is necessary because 'android:fitsSystemWindows="true"' is often unreliable 
        // when used on a View inflated as a NavigationView header via app:headerLayout.
        val basePaddingTop = (32 * headerView.resources.displayMetrics.density).toInt()
        ViewCompat.setOnApplyWindowInsetsListener(headerView) { view, insets ->
            val statusBarTop = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(
                view.paddingLeft,
                basePaddingTop + statusBarTop,
                view.paddingRight,
                view.paddingBottom
            )
            insets // Return unconsumed to allow other views to use the insets
        }
        ViewCompat.requestApplyInsets(headerView)

        val pcNameView: TextView = headerView.findViewById(R.id.navHeaderPcName)
        val editIcon: ImageView = headerView.findViewById(R.id.navHeaderEditIcon)

        val sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        // 1. Check if the user set a custom name.
        val customName = sharedPreferences.getString(CUSTOM_PC_NAME_KEY, null)

        // 2. If no custom name, check the last scanned hardware data.
        val savedJson = sharedPreferences.getString(LAST_SCAN_KEY, null)
        val scannedName = if (savedJson != null) {
            try {
                JSONObject(savedJson).optString("pc", "Unknown PC")
            } catch (e: Exception) {
                "Unknown PC"
            }
        } else {
            null
        }

        // Priority: Custom > Scanned > Default
        val displayName = when {
            !customName.isNullOrBlank() -> customName
            scannedName != null -> scannedName
            else -> "No PC scanned yet"
        }

        pcNameView.text = displayName

        // Clicking the pencil icon lets the user type a new name.
        editIcon.setOnClickListener {
            showEditPcNameDialog(displayName, navigationView)
        }
    }

    // Opens a simple popup where the user can type a custom name for their PC.
    private fun showEditPcNameDialog(currentName: String, navigationView: NavigationView) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Edit PC Name")

        // We create a standard text input field.
        val input = EditText(this)
        input.setText(currentName)
        input.setSelection(currentName.length) // Put cursor at the end.
        
        // Limit the PC name to 20 characters to prevent UI overflow.
        input.filters = arrayOf(InputFilter.LengthFilter(20))

        // Add some margin/padding around the EditText so it looks better in the dialog.
        val container = FrameLayout(this)
        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        )
        val margin = (20 * resources.displayMetrics.density).toInt()
        params.setMargins(margin, 0, margin, 0)
        input.layoutParams = params
        container.addView(input)
        builder.setView(container)

        builder.setPositiveButton("Save") { _, _ ->
            val newName = input.text.toString().trim()
            val sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

            // Save the custom name to SharedPreferences.
            sharedPreferences.edit().putString(CUSTOM_PC_NAME_KEY, newName).apply()

            // Refresh the header immediately to show the change.
            setupDrawerHeader(navigationView)
        }

        // The "Reset" button clears the custom name so the header falls back to the original scanned name.
        builder.setNeutralButton(R.string.reset) { _, _ ->
            val sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            
            // Remove the custom name key from SharedPreferences.
            sharedPreferences.edit().remove(CUSTOM_PC_NAME_KEY).apply()
            
            // Refresh the header immediately to show the restored name.
            setupDrawerHeader(navigationView)
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }

    // Replaces whatever screen is currently shown with a new one.
    private fun showScreen(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    // If the side menu is open and the user presses the system "back"
    // button, close the menu first instead of leaving the screen.
    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
