package com.hastashilpa.artisan;

import android.os.Bundle;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_admin_settings) {
                startActivity(new Intent(this, AdminSettingsActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.action_ai_bot) {
                startActivity(new Intent(this, AiAssistantActivity.class));
                return true;
            }
            return true;
        });
        NavHostFragment host = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        if (host != null) {
            NavController controller = host.getNavController();
            BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
            NavigationUI.setupWithNavController(bottomNavigation, controller);
        }
    }
}
