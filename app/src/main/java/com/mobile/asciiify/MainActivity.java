package com.mobile.asciiify;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.core.graphics.Insets;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Edge-to-Edge padding handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Status bar appearance (white icons on dark background)
        WindowInsetsControllerCompat insetsController = new WindowInsetsControllerCompat(
                getWindow(), getWindow().getDecorView());
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.background_dark));
        insetsController.setAppearanceLightStatusBars(false);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);

        // Show icons in their original colors
        bottomNavigation.setItemIconTintList(null);

        // Load default fragment on app start
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new TextToAsciiFragment())
                    .commit();
        }

        // Bottom navigation listener using if-else
        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_text_to_ascii) {
                selectedFragment = new TextToAsciiFragment();
            } else if (id == R.id.nav_ascii_to_text) {
                selectedFragment = new AsciiToTextFragment();
            } else if (id == R.id.nav_text_to_unicode) {
                selectedFragment = new TextToUnicodeFragment();
            } else if (id == R.id.nav_unicode_to_text) {
                selectedFragment = new UnicodeToTextFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                return true;
            }
            return false;
        });
    }
}
