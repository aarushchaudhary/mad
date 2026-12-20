package com.captainrex.googlemapimplementation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity
        implements OnMapReadyCallback {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        // Latitude and longitude of the Taj Mahal
        LatLng tajMahal = new LatLng(27.1751, 78.0421);

        // Place marker
        googleMap.addMarker(
                new MarkerOptions()
                        .position(tajMahal)
                        .title("Taj Mahal")
        );

        // Move camera to the location
        googleMap.moveCamera(
                CameraUpdateFactory.newLatLngZoom(tajMahal, 15f)
        );
    }
}
