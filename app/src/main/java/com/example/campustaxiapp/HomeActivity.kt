
package com.example.campustaxiapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView

class HomeActivity : AppCompatActivity() {

    private lateinit var mapView: MapView

    companion object {
        private const val MAP_STYLE =
            "https://tiles.openfreemap.org/styles/liberty"

        private const val CAMPUS_LAT = 35.853
        private const val CAMPUS_LNG = 128.490
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MapLibre.getInstance(this)

        setContentView(R.layout.activity_home)

        // Initialize map
        mapView = findViewById(R.id.mapView)
        mapView.onCreate(savedInstanceState)

        mapView.getMapAsync { map ->

            map.setStyle(MAP_STYLE) {

                map.cameraPosition = CameraPosition.Builder()
                    .target(LatLng(CAMPUS_LAT, CAMPUS_LNG))
                    .zoom(14.5)
                    .build()
            }
        }

        // Find UI elements
        val etDestination =
            findViewById<EditText>(R.id.etDestination)

        val btnFindRide =
            findViewById<Button>(R.id.btnFindRide)

        val txtChangePickup =
            findViewById<TextView>(R.id.txtChangePickup)

        val navRide =
            findViewById<TextView>(R.id.navRide)

        val navActivity =
            findViewById<TextView>(R.id.navActivity)

        val navAccount =
            findViewById<TextView>(R.id.navAccount)

        // Find a ride
        btnFindRide.setOnClickListener {

            val destination = etDestination.text.toString().trim()

            if (destination.isEmpty()) {
                etDestination.error = "Please enter a destination"
            } else {
                Toast.makeText(
                    this,
                    "Destination: $destination",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Change pickup
        txtChangePickup.setOnClickListener {
            Toast.makeText(
                this,
                "Pickup selection coming next.",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Bottom navigation
        navRide.setOnClickListener {
            Toast.makeText(this, "Ride", Toast.LENGTH_SHORT).show()
        }

        navActivity.setOnClickListener {
            Toast.makeText(
                this,
                "Trip history coming next.",
                Toast.LENGTH_SHORT
            ).show()
        }

        navAccount.setOnClickListener {
            Toast.makeText(
                this,
                "Account coming next.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onStart() {
        super.onStart()
        mapView.onStart()
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        mapView.onPause()
        super.onPause()
    }

    override fun onStop() {
        mapView.onStop()
        super.onStop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        mapView.onSaveInstanceState(outState)
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }

    override fun onDestroy() {
        mapView.onDestroy()
        super.onDestroy()
    }
}
