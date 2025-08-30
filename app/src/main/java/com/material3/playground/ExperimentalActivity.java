package com.material3.playground;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.List;

public class ExperimentalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_experimental);

        // Set up the toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Set up the RecyclerView
        RecyclerView recyclerView = findViewById(R.id.experimental_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create the list of experimental showcases
        List<ShowcaseItem> showcaseItems = new ArrayList<>();
        showcaseItems.add(new ShowcaseItem("Dynamic Color Card", DynamicCardActivity.class));
        showcaseItems.add(new ShowcaseItem("Animated Calculator", null)); // CalculatorActivity.class
        showcaseItems.add(new ShowcaseItem("AI Chat Interface", null)); // ChatActivity.class
        showcaseItems.add(new ShowcaseItem("Community Feed", null)); // FeedActivity.class
        showcaseItems.add(new ShowcaseItem("Bottom Sheet Wizard", null)); // WizardActivity.class
        showcaseItems.add(new ShowcaseItem("Interactive Dashboard", null)); // DashboardActivity.class

        // We can reuse the ShowcaseAdapter from MainActivity
        ShowcaseAdapter adapter = new ShowcaseAdapter(this, showcaseItems);
        recyclerView.setAdapter(adapter);
    }
}
