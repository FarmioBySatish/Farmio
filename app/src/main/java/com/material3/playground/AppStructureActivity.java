package com.material3.playground;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * An activity to showcase Material 3 App Structure components like
 * Top App Bars, Navigation, and Tabs, using a tabbed layout.
 */
public class AppStructureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_structure);

        // --- Toolbar Setup ---
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Enable and handle the back button
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // --- ViewPager and Adapter Setup ---
        ViewPager2 viewPager = findViewById(R.id.view_pager);
        AppStructurePagerAdapter pagerAdapter = new AppStructurePagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // --- TabLayout Setup ---
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        // Connect the TabLayout to the ViewPager2
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            // Set the title for each tab
            switch (position) {
                case 0:
                    tab.setText("App Bars");
                    break;
                case 1:
                    tab.setText("Navigation");
                    break;
                case 2:
                    tab.setText("Tabs");
                    break;
            }
        }).attach();
    }
}
