
package com.example.campustaxiapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DestinationActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PICKUP = "pickup_location"
        const val EXTRA_DESTINATION = "destination"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_destination)

        val txtPickupLocation =
            findViewById<TextView>(R.id.txtPickupLocation)

        val etDestination =
            findViewById<EditText>(R.id.etDestination)

        val btnBack =
            findViewById<TextView>(R.id.btnBack)

        val btnConfirmDestination =
            findViewById<Button>(R.id.btnConfirmDestination)

        txtPickupLocation.text =
            intent.getStringExtra(EXTRA_PICKUP) ?: "Keimyung University"

        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        // Suggested destinations
        findViewById<TextView>(R.id.txtKeimyungStation)
            .setOnClickListener {
                etDestination.setText("Keimyung University Station")
            }

        findViewById<TextView>(R.id.txtGangchangStation)
            .setOnClickListener {
                etDestination.setText("Gangchang Station")
            }

        findViewById<TextView>(R.id.txtDongsanHospital)
            .setOnClickListener {
                etDestination.setText("Dongsan Hospital")
            }

        // Confirm destination
        btnConfirmDestination.setOnClickListener {
            val destination = etDestination.text.toString().trim()

            if (destination.isEmpty()) {
                etDestination.error = "Please select a destination"
                return@setOnClickListener
            }

            val result = intent.apply {
                putExtra(EXTRA_DESTINATION, destination)
            }

            setResult(Activity.RESULT_OK, result)
            finish()
        }
    }
}
