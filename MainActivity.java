package com.project.progressbar;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    // Widget references
    private TextView progressText;
    private ProgressBar progressBar;
    private Button controlButton;
    
    // Progress tracking
    private Handler progressHandler;
    private Runnable progressUpdater;
    private int currentProgress = 0;
    private boolean isProgressRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize widgets
        initializeWidgets();
        
        // Setup progress handler
        setupProgressHandler();
        
        // Setup button click listener
        setupButtonListener();
    }
    
    private void initializeWidgets() {
        progressText = findViewById(R.id.progressText);
        progressBar = findViewById(R.id.progressBar);
        controlButton = findViewById(R.id.controlButton);
    }
    
    private void setupProgressHandler() {
        progressHandler = new Handler();
        progressUpdater = new Runnable() {
            @Override
            public void run() {
                if (currentProgress < 100) {
                    currentProgress++;
                    updateProgressDisplay();
                    progressHandler.postDelayed(this, 1000); // Update every second
                } else {
                    stopProgress();
                }
            }
        };
    }
    
    private void setupButtonListener() {
        controlButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isProgressRunning) {
                    pauseProgress();
                } else {
                    startProgress();
                }
            }
        });
    }
    
    private void updateProgressDisplay() {
        progressBar.setProgress(currentProgress);
        progressText.setText("Progress: " + currentProgress + "%");
    }
    
    private void startProgress() {
        if (currentProgress >= 100) {
            currentProgress = 0; // Reset if completed
        }
        
        isProgressRunning = true;
        controlButton.setText("Pause");
        progressHandler.postDelayed(progressUpdater, 1000);
    }
    
    private void pauseProgress() {
        isProgressRunning = false;
        controlButton.setText("Resume");
        progressHandler.removeCallbacks(progressUpdater);
    }
    
    private void stopProgress() {
        isProgressRunning = false;
        controlButton.setText("Restart");
        progressHandler.removeCallbacks(progressUpdater);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Resume progress if it was running when paused
        if (isProgressRunning && currentProgress < 100) {
            progressHandler.postDelayed(progressUpdater, 1000);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pause progress when leaving the interface
        progressHandler.removeCallbacks(progressUpdater);
    }
}