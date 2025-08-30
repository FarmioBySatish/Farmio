package com.material3.playground;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.textfield.TextInputLayout;

public class DynamicCardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dynamic_card);

        // --- Toolbar Setup ---
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // --- View References ---
        TextInputLayout numberInputLayout = findViewById(R.id.text_field_number);
        Button updateButton = findViewById(R.id.button_update_card_color);
        MaterialCardView dynamicCard = findViewById(R.id.dynamic_card);
        TextView dynamicCardText = findViewById(R.id.dynamic_card_text);

        // --- Logic ---
        updateButton.setOnClickListener(v -> {
            String inputText = numberInputLayout.getEditText().getText().toString();
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Please enter a number.", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double number = Double.parseDouble(inputText);
                int color;
                String status;

                if (number > 0) {
                    // Use theme's tertiary color for profit (often green-ish)
                    color = MaterialColors.getColor(this, com.google.android.material.R.attr.colorTertiaryContainer, 0);
                    status = "Profit";
                } else if (number < 0) {
                    // Use theme's error color for loss (red)
                    color = MaterialColors.getColor(this, com.google.android.material.R.attr.colorErrorContainer, 0);
                    status = "Loss";
                } else {
                    // Use a neutral color for zero
                    color = MaterialColors.getColor(this, com.google.android.material.R.attr.colorSecondaryContainer, 0);
                    status = "Neutral";
                }

                dynamicCard.setCardBackgroundColor(ColorStateList.valueOf(color));
                dynamicCardText.setText(status);

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number format.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
