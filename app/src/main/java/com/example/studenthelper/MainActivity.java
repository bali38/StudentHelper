package com.example.studenthelper;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.studenthelper.databinding.ActivityMainBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            return insets;
        });

        // Setup Navigation Drawer Toggle
        toggle = new ActionBarDrawerToggle(
                this, binding.drawerLayout, binding.toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close
        );
        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
        }

        // Populate Drawer Header
        View headerView = binding.navigationView.getHeaderView(0);
        TextView nameTextView = headerView.findViewById(R.id.text_drawer_name);
        TextView emailTextView = headerView.findViewById(R.id.text_drawer_email);
        AuthManager authManager = new AuthManager(this);
        nameTextView.setText(authManager.getUserName());
        emailTextView.setText(authManager.getUserEmail());

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, new HomeFragment())
                    .commit();
            binding.navigationView.setCheckedItem(R.id.nav_home);
            binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
        }

        // NavigationView Item Selection
        binding.navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                navigateToTab(R.id.nav_home);
            } else if (id == R.id.nav_notes) {
                navigateToTab(R.id.nav_notes);
            } else if (id == R.id.nav_subjects) {
                navigateToTab(R.id.nav_subjects);
            } else if (id == R.id.nav_study_helper) {
                navigateToTab(R.id.nav_study_helper);
            } else if (id == R.id.action_about) {
                new MaterialAlertDialogBuilder(this)
                        .setTitle("About Student Helper")
                        .setMessage("Student Helper v1.0\nYour ultimate student study companion and task manager.")
                        .setPositiveButton("OK", null)
                        .show();
            } else if (id == R.id.action_logout) {
                performLogout();
            }
            binding.drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // BottomNavigationView Item Selection
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                binding.navigationView.setCheckedItem(R.id.nav_home);
            } else if (itemId == R.id.nav_notes) {
                selectedFragment = new NotesFragment();
                binding.navigationView.setCheckedItem(R.id.nav_notes);
            } else if (itemId == R.id.nav_subjects) {
                selectedFragment = new SubjectsFragment();
                binding.navigationView.setCheckedItem(R.id.nav_subjects);
            } else if (itemId == R.id.nav_study_helper) {
                selectedFragment = new StudyHelperFragment();
                binding.navigationView.setCheckedItem(R.id.nav_study_helper);
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.nav_host_fragment, selectedFragment)
                        .commit();
                return true;
            }
            return false;
        });
    }

    public void navigateToTab(int itemId) {
        binding.bottomNavigation.setSelectedItemId(itemId);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (toggle.onOptionsItemSelected(item)) {
            return true;
        }

        int id = item.getItemId();
        AuthManager authManager = new AuthManager(this);

        if (id == R.id.action_profile) {
            new MaterialAlertDialogBuilder(this)
                    .setTitle("User Profile")
                    .setMessage("Name: " + authManager.getUserName() + "\nEmail: " + authManager.getUserEmail())
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            new MaterialAlertDialogBuilder(this)
                    .setTitle("About Student Helper")
                    .setMessage("Student Helper v1.0\nYour personal study companion and task manager.")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.action_logout) {
            performLogout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void performLogout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
