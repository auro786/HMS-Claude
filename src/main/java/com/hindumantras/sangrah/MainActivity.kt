package com.hindumantras.sangrah

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val browseOptions = listOf(
        BrowseOption("deity", "Browse by Deity", "Deity", R.drawable.ic_browse_deity, "Find mantras by Hindu deities"),
        BrowseOption("occasion", "Browse by Occasion", "Occasion", R.drawable.ic_browse_occasion, "Mantras for special occasions"),
        BrowseOption("purpose", "Browse by Purpose", "Purpose", R.drawable.ic_browse_purpose, "Find by specific purpose"),
        BrowseOption("type", "Browse by Type", "Type", R.drawable.ic_browse_type, "Different types of mantras")
    )

    private lateinit var adView: AdView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.elevation = 0f
        title = "Hindu Mantras Sangrah"

        // Initialize AdMob (unchanged)
        initializeAds()

        setupGreeting()
        setupMantraOfTheDay()
        setupBrowseCards()
        setupBottomNavigation()
    }

//    private fun initializeAds() {
//        // This is all you need for emulator
//        val testDeviceIds = listOf(
//            AdRequest.DEVICE_ID_EMULATOR
//        )
//
//        val configuration = RequestConfiguration.Builder()
//            .setTestDeviceIds(testDeviceIds)
//            .build()
//        MobileAds.setRequestConfiguration(configuration)
//        ...
//    }

    private fun initializeAds() {
        // Initialize Mobile Ads SDK
        MobileAds.initialize(this) { initializationStatus ->
            Log.d("MainActivity", "✅ AdMob SDK initialized")
        }

        // Initialize AdManager
        AdManager.initialize(this)

        // Load banner ad
        adView = findViewById(R.id.adView)
        val adRequest = AdRequest.Builder().build()

        adView.adListener = object : com.google.android.gms.ads.AdListener() {
            override fun onAdLoaded() {
                Log.d("MainActivity", "✅ Banner ad loaded")
            }

            override fun onAdFailedToLoad(error: com.google.android.gms.ads.LoadAdError) {
                Log.e("MainActivity", "❌ Banner failed: ${error.code} - ${error.message}")
            }
        }

        adView.loadAd(adRequest)
    }

    private fun setupGreeting() {
        val format = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault())
        findViewById<TextView>(R.id.tvDate).text = format.format(Date())
    }

    private fun setupMantraOfTheDay() {
        val card = findViewById<MaterialCardView>(R.id.cardMantraOfDay)
        val mantra = DailyMantra.today()

        if (mantra == null) {
            card.visibility = View.GONE
            return
        }

        findViewById<TextView>(R.id.tvMotdTitle).text = mantra.title
        findViewById<TextView>(R.id.tvMotdSanskrit).text = mantra.sanskritText
        findViewById<TextView>(R.id.tvMotdDeity).text = mantra.deity

        card.setOnClickListener {
            val intent = Intent(this, MantraDetailActivity::class.java)
            intent.putExtra("MANTRA_ID", mantra.id)
            startActivity(intent)
        }

        UiAnimations.attachPressEffect(card)
        UiAnimations.fadeSlideIn(card, delayMs = 100L)
    }

    private fun setupBrowseCards() {
        val gridLayout = findViewById<GridLayout>(R.id.gridBrowseOptions)
        gridLayout.removeAllViews()

        browseOptions.forEachIndexed { index, option ->
            val card = layoutInflater.inflate(R.layout.item_browse_option, gridLayout, false) as MaterialCardView

            card.findViewById<ImageView>(R.id.ivOptionIcon).setImageResource(option.iconRes)
            card.findViewById<TextView>(R.id.tvOptionName).text = option.label
            card.findViewById<TextView>(R.id.tvOptionDescription).text = option.description

            card.setOnClickListener {
                val intent = Intent(this, BrowseCategoryActivity::class.java)
                intent.putExtra("BROWSE_TYPE", option.id)
                intent.putExtra("BROWSE_TITLE", option.name)
                startActivity(intent)
            }

            UiAnimations.attachPressEffect(card)
            gridLayout.addView(card)
            UiAnimations.fadeSlideIn(card, delayMs = 250L + index * 80L)
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    false
                }
                R.id.nav_favorites -> {
                    startActivity(Intent(this, FavoritesActivity::class.java))
                    false
                }
                R.id.nav_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    false
                }
                else -> false
            }
        }
    }

    override fun onResume() {
        super.onResume()
        adView.resume()
    }

    override fun onPause() {
        super.onPause()
        adView.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        adView.destroy()
    }
}
