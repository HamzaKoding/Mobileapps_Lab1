package com.student.mobiledevlab;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    //Code for revert
    // UI Components
    private TextView displayText;
    private Button updateTextBtn;
    private Button colorChangeBtn;
    private Button backgroundBtn;

    // State variables
    private boolean isTextChanged = false;
    private boolean isColorChanged = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeComponents();
        configureEventHandlers();
        showWelcomeMessage();
    }

    /**
     * Initialize all UI components
     */
    private void initializeComponents() {
        displayText = findViewById(R.id.displayText);
        updateTextBtn = findViewById(R.id.updateTextBtn);
        colorChangeBtn = findViewById(R.id.colorChangeBtn);
        backgroundBtn = findViewById(R.id.backgroundBtn);
    }

    /**
     * Configure event handlers for all buttons
     */
    private void configureEventHandlers() {
        updateTextBtn.setOnClickListener(view -> handleTextUpdate());
        colorChangeBtn.setOnClickListener(view -> handleColorChange());
        backgroundBtn.setOnClickListener(view -> handleBackgroundChange());
    }

    /**
     * Handle text content update
     */
    private void handleTextUpdate() {
        if (!isTextChanged) {
            displayText.setText("Great! The message has been successfully updated!");
            isTextChanged = true;
            showToast("Text updated successfully!");
        } else {
            displayText.setText("Welcome to Mobile Development!");
            isTextChanged = false;
            showToast("Text reset to original!");
        }
    }

    /**
     * Handle text color modification
     */
    private void handleColorChange() {
        if (!isColorChanged) {
            displayText.setTextColor(Color.parseColor("#E91E63")); // Pink color
            isColorChanged = true;
            showToast("Text color changed to pink!");
        } else {
            displayText.setTextColor(Color.parseColor("#333333")); // Dark gray
            isColorChanged = false;
            showToast("Text color reset to default!");
        }
    }

    /**
     * Handle background color change
     */
    private void handleBackgroundChange() {
        displayText.setBackgroundColor(Color.parseColor("#FFE0B2")); // Light orange
        showToast("Background color modified!");
    }

    /**
     * Display welcome message
     */
    private void showWelcomeMessage() {
        Toast.makeText(this, "App loaded successfully!", Toast.LENGTH_SHORT).show();
    }

    /**
     * Utility method to show toast messages
     */
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}