package com.example.nhatropro; // Đổi Package

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private TextView tvScreenTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        tvScreenTitle = findViewById(R.id.tvScreenTitle);
        ImageView btnMenu = findViewById(R.id.btnMenu);
        NavigationView navigationView = findViewById(R.id.navigationView);

        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
            navigationView.setCheckedItem(R.id.nav_overview);
            tvScreenTitle.setText("Tổng quan");
        }

        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_overview) {
                    tvScreenTitle.setText("Tổng quan");
                    replaceFragment(new HomeFragment());
                } else if (id == R.id.nav_rooms) {
                    tvScreenTitle.setText("Phòng");
                    replaceFragment(new RoomsFragment());
                } else if (id == R.id.nav_guests) {
                    tvScreenTitle.setText("Khách thuê");
                    replaceFragment(new GuestsFragment());
                } else if (id == R.id.nav_contracts) {
                    tvScreenTitle.setText("Hợp đồng");
                    replaceFragment(new ContractsFragment());
                } else if (id == R.id.nav_invoices) {
                    // MỞ TRANG HÓA ĐƠN
                    tvScreenTitle.setText("Tính điện nước");
                    replaceFragment(new InvoicesFragment());
                }

                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
    }

    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}