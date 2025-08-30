package com.material3.playground;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

/**
 * An activity to showcase Material 3 Input components.
 */
public class InputsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inputs);

        // --- Toolbar Setup ---
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // --- Text Field Error Logic ---
        setupTextFieldError();

        // --- Indeterminate Checkbox Logic ---
        setupIndeterminateCheckbox();

        // --- Pickers Logic ---
        setupPickers();

        // --- Toast for Buttons ---
        findViewById(R.id.button_filled).setOnClickListener(v -> showToast("Filled Button Clicked"));
        findViewById(R.id.button_elevated).setOnClickListener(v -> showToast("Elevated Button Clicked"));
        findViewById(R.id.button_tonal).setOnClickListener(v -> showToast("Tonal Button Clicked"));
        findViewById(R.id.button_outlined).setOnClickListener(v -> showToast("Outlined Button Clicked"));
        findViewById(R.id.button_text).setOnClickListener(v -> showToast("Text Button Clicked"));
        findViewById(R.id.fab_extended).setOnClickListener(v -> showToast("Extended FAB Clicked"));
        findViewById(R.id.fab_normal).setOnClickListener(v -> showToast("FAB Clicked"));
    }

    /**
     * Sets up a TextWatcher to demonstrate the error state on a TextInputLayout.
     * The error is shown if the input text is not a valid email format.
     */
    private void setupTextFieldError() {
        TextInputLayout emailLayout = findViewById(R.id.text_field_error);
        emailLayout.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // A simple validation check for demonstration purposes.
                if (s.length() > 0 && !s.toString().contains("@")) {
                    emailLayout.setError("Please enter a valid email address");
                } else {
                    emailLayout.setError(null); // Clear error
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    /**
     * Demonstrates how to set a CheckBox to an indeterminate state.
     * This is useful for "select all" scenarios in lists.
     */
    private void setupIndeterminateCheckbox() {
        CheckBox indeterminateCheckbox = findViewById(R.id.checkbox_indeterminate);
        // In a real app, you might cycle through states (checked, unchecked, indeterminate).
        // For this showcase, we just set it to be indeterminate initially.
        indeterminateCheckbox.setCycle(new int[]{
            android.R.attr.state_checked,
            android.R.attr.state_checkable
        });
    }

    private void setupPickers() {
        Button datePickerButton = findViewById(R.id.button_date_picker);
        datePickerButton.setOnClickListener(v -> {
            MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select a date")
                    .build();
            datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
        });

        Button timePickerButton = findViewById(R.id.button_time_picker);
        timePickerButton.setOnClickListener(v -> {
            MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                    .setTimeFormat(TimeFormat.CLOCK_12H)
                    .setHour(12)
                    .setMinute(0)
                    .setTitleText("Select a time")
                    .build();
            timePicker.show(getSupportFragmentManager(), "TIME_PICKER");
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
