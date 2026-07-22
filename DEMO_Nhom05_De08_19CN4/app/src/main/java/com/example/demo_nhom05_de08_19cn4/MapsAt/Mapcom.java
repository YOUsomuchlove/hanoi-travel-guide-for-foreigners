package com.example.demo_nhom05_de08_19cn4.MapsAt;

import androidx.fragment.app.FragmentActivity;

import android.os.Bundle;

import com.example.demo_nhom05_de08_19cn4.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.demo_nhom05_de08_19cn4.databinding.ActivityMapcomBinding;

public class Mapcom extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMapcomBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMapcomBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.setMaxZoomPreference(30.0f);
        mMap.setMinZoomPreference(15.0f);
        // Add a marker in Sydney and move the camera
        LatLng sydney = new LatLng(21.04311510623039, 105.84719431136871);
        mMap.addMarker(new MarkerOptions().position(sydney).title("Nguyen Ninh Com cake - 11 Hang Than"));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));
    }
}