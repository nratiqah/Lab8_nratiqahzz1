package com.example.lab8_nratiqahzz1;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;

public class MapsActivity extends FragmentActivity
        implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        LatLng shahAlam = new LatLng(3.0738, 101.5183);

        mMap.addMarker(
                new MarkerOptions()
                        .position(shahAlam)
                        .title("Shah Alam"));

        mMap.animateCamera(
                CameraUpdateFactory.newLatLngZoom(
                        shahAlam,
                        12));

        mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
    }

    public void onMapSearch(View view) {

        EditText locationSearch =
                findViewById(R.id.editText);

        String location =
                locationSearch.getText()
                        .toString()
                        .trim();

        if (location.isEmpty()) {
            Toast.makeText(this,
                    "Please enter a location",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Geocoder geocoder = new Geocoder(this);

        try {

            List<Address> addressList =
                    geocoder.getFromLocationName(location, 1);

            if (addressList != null &&
                    !addressList.isEmpty()) {

                Address address = addressList.get(0);

                LatLng latLng =
                        new LatLng(
                                address.getLatitude(),
                                address.getLongitude());

                mMap.clear();

                mMap.addMarker(
                        new MarkerOptions()
                                .position(latLng)
                                .title(location));

                mMap.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(
                                latLng,
                                15));

            } else {

                Toast.makeText(this,
                        "Location not found",
                        Toast.LENGTH_SHORT).show();
            }

        } catch (IOException e) {

            Toast.makeText(this,
                    "Search failed",
                    Toast.LENGTH_SHORT).show();

            e.printStackTrace();
        }
    }
}