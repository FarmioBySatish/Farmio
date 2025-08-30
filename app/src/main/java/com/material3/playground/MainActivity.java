package com.material3.playground;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.List;

/**
 * The main entry point of the application.
 * This activity displays a list of showcases that demonstrate different
 * Material 3 components and features. It acts as the central navigation hub.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up the toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Set up the RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create the list of showcases
        List<ShowcaseItem> showcaseItems = new ArrayList<>();
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_app_structure), AppStructureActivity.class));
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_inputs), InputsActivity.class));
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_surfaces), SurfacesActivity.class));
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_data_viz), DataVizActivity.class));
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_motion), MotionActivity.class));
        showcaseItems.add(new ShowcaseItem(getString(R.string.title_experimental), ExperimentalActivity.class));

        // Set the adapter
        ShowcaseAdapter adapter = new ShowcaseAdapter(this, showcaseItems);
        recyclerView.setAdapter(adapter);
    }
}
