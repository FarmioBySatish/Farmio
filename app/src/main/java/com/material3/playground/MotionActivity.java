package com.material3.playground;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MotionActivity extends AppCompatActivity {

    private boolean isFabMenuOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_motion);

        setupToolbar();
        setupSharedElementTransition();
        setupCollapsingAppBarButton();
        setupAnimatedFab();
    }

    private void setupToolbar() {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupSharedElementTransition() {
        ImageView sharedImage = findViewById(R.id.image_shared);
        findViewById(R.id.card_shared_element).setOnClickListener(v -> {
            Intent intent = new Intent(this, MotionDetailActivity.class);
            ActivityOptions options = ActivityOptions.makeSceneTransitionAnimation(
                    this,
                    sharedImage,
                    "shared_image_transition"
            );
            startActivity(intent, options.toBundle());
        });
    }

    private void setupCollapsingAppBarButton() {
        findViewById(R.id.button_collapsing_toolbar).setOnClickListener(v -> {
            startActivity(new Intent(this, CollapsingToolbarActivity.class));
        });
    }

    private void setupAnimatedFab() {
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        FloatingActionButton fabEdit = findViewById(R.id.fab_edit);
        FloatingActionButton fabShare = findViewById(R.id.fab_share);

        fabAdd.setOnClickListener(v -> {
            if (isFabMenuOpen) {
                closeFabMenu(fabAdd, fabEdit, fabShare);
            } else {
                openFabMenu(fabAdd, fabEdit, fabShare);
            }
        });
    }

    private void openFabMenu(FloatingActionButton add, FloatingActionButton edit, FloatingActionButton share) {
        isFabMenuOpen = true;
        add.animate().rotation(45f);
        edit.animate().translationY(-getResources().getDimension(R.dimen.fab_margin_1)).alpha(1f).withStartAction(() -> edit.setVisibility(View.VISIBLE));
        share.animate().translationY(-getResources().getDimension(R.dimen.fab_margin_2)).alpha(1f).withStartAction(() -> share.setVisibility(View.VISIBLE));
    }

    private void closeFabMenu(FloatingActionButton add, FloatingActionButton edit, FloatingActionButton share) {
        isFabMenuOpen = false;
        add.animate().rotation(0f);
        edit.animate().translationY(0).alpha(0f).withEndAction(() -> edit.setVisibility(View.INVISIBLE));
        share.animate().translationY(0).alpha(0f).withEndAction(() -> share.setVisibility(View.INVISIBLE));
    }
}
