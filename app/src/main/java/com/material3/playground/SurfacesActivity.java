package com.material3.playground;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tooltip.TooltipDrawable;

import java.util.ArrayList;
import java.util.List;

public class SurfacesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_surfaces);

        setupToolbar();
        setupExpandableCard();
        setupRecyclerViews();
        setupInteractionTriggers();
        setupPersistentBottomSheet();
    }

    private void setupToolbar() {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupExpandableCard() {
        MaterialCardView card = findViewById(R.id.card_expandable);
        TextView expandableContent = findViewById(R.id.expandable_content);
        Button expandButton = findViewById(R.id.button_expand);

        expandButton.setOnClickListener(v -> {
            if (expandableContent.getVisibility() == View.VISIBLE) {
                expandableContent.setVisibility(View.GONE);
                expandButton.setText("Expand");
                expandButton.setIconResource(R.drawable.ic_expand_more);
            } else {
                expandableContent.setVisibility(View.VISIBLE);
                expandButton.setText("Collapse");
                expandButton.setIconResource(R.drawable.ic_expand_less);
            }
        });
    }

    private void setupRecyclerViews() {
        // List RecyclerView
        RecyclerView listRecyclerView = findViewById(R.id.recycler_view_list);
        listRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<SurfaceItem> listItems = new ArrayList<>();
        listItems.add(new SurfaceItem("Alice", "Online", R.drawable.ic_person));
        listItems.add(new SurfaceItem("Bob", "Offline", R.drawable.ic_person));
        listItems.add(new SurfaceItem("Charlie", "Away", R.drawable.ic_person));
        listRecyclerView.setAdapter(new SurfacesAdapter(listItems, R.layout.item_list_two_line_avatar));

        // Grid RecyclerView
        RecyclerView gridRecyclerView = findViewById(R.id.recycler_view_grid);
        gridRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        List<SurfaceItem> gridItems = new ArrayList<>();
        gridItems.add(new SurfaceItem("Mountain View", "Photo", R.drawable.placeholder_image));
        gridItems.add(new SurfaceItem("Beach Sunset", "Photo", R.drawable.placeholder_image));
        gridItems.add(new SurfaceItem("Cityscape", "Photo", R.drawable.placeholder_image));
        gridItems.add(new SurfaceItem("Forest Trail", "Photo", R.drawable.placeholder_image));
        gridRecyclerView.setAdapter(new SurfacesAdapter(gridItems, R.layout.item_grid_card));
    }

    private void setupInteractionTriggers() {
        // Alert Dialog
        findViewById(R.id.button_alert_dialog).setOnClickListener(v -> new MaterialAlertDialogBuilder(this)
                .setTitle("Alert Dialog")
                .setMessage(R.string.lorem_ipsum_medium)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show());

        // Confirmation Dialog
        findViewById(R.id.button_confirmation_dialog).setOnClickListener(v -> new MaterialAlertDialogBuilder(this)
                .setTitle("Confirmation Dialog")
                .setMessage("Are you sure you want to perform this action?")
                .setNegativeButton("Cancel", (dialog, which) -> showToast("Cancelled"))
                .setPositiveButton("Confirm", (dialog, which) -> showToast("Confirmed"))
                .show());

        // Modal Bottom Sheet
        findViewById(R.id.button_modal_bottom_sheet).setOnClickListener(v -> {
            BottomSheetDialog bottomSheet = new BottomSheetDialog(this);
            bottomSheet.setContentView(R.layout.bottom_sheet_persistent); // Reuse the same layout
            bottomSheet.show();
        });

        // Snackbar
        findViewById(R.id.button_snackbar).setOnClickListener(v -> Snackbar.make(findViewById(R.id.coordinator_layout_surfaces), "This is a Snackbar", Snackbar.LENGTH_LONG)
                .setAction("Action", (btn) -> showToast("Snackbar Action Clicked"))
                .show());

        // Tooltip
        Button tooltipButton = findViewById(R.id.button_tooltip);
        TooltipDrawable tooltip = TooltipDrawable.create(this, "This is a tooltip.");
        tooltipButton.setTooltipDrawable(tooltip);
    }

    private void setupPersistentBottomSheet() {
        LinearLayout bottomSheetLayout = findViewById(R.id.persistent_bottom_sheet);
        BottomSheetBehavior<LinearLayout> bottomSheetBehavior = BottomSheetBehavior.from(bottomSheetLayout);
        bottomSheetBehavior.setState(BottomSheetBehavior.STATE_HIDDEN);

        FloatingActionButton fab = findViewById(R.id.fab_surfaces);
        fab.setOnClickListener(v -> {
            if (bottomSheetBehavior.getState() == BottomSheetBehavior.STATE_EXPANDED) {
                bottomSheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
            } else {
                bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
