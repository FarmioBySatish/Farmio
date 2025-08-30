package com.material3.playground;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.navigationrail.NavigationRailView;

/**
 * A fragment to showcase Material 3 Navigation components like Bottom Navigation,
 * Navigation Rail, and Navigation Drawer.
 */
public class NavigationShowcaseFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_navigation_showcase, container, false);

        // Find the navigation components
        BottomNavigationView bottomNav = view.findViewById(R.id.bottom_navigation);
        NavigationRailView navRail = view.findViewById(R.id.navigation_rail);
        NavigationView navDrawer = view.findViewById(R.id.navigation_view);
        TextView contentText = view.findViewById(R.id.navigation_content_text);

        // Set up listeners to show which item is clicked
        bottomNav.setOnItemSelectedListener(item -> {
            String title = item.getTitle().toString();
            contentText.setText("Bottom Nav: " + title);
            return true;
        });

        navRail.setOnItemSelectedListener(item -> {
            String title = item.getTitle().toString();
            contentText.setText("Nav Rail: " + title);
            return true;
        });

        navDrawer.setNavigationItemSelectedListener(item -> {
            String title = item.getTitle().toString();
            contentText.setText("Nav Drawer: " + title);
            // You would typically close the drawer here
            return true;
        });

        // FAB in the rail header
        View header = navRail.getHeaderView();
        if (header != null) {
            header.findViewById(R.id.fab).setOnClickListener(v -> {
                Toast.makeText(getContext(), "Compose FAB Clicked", Toast.LENGTH_SHORT).show();
            });
        }

        return view;
    }
}
