package com.example.myapplication2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    private TextView tvGreeting, tvMotivationalQuote;
    private CardView cardAssessment, cardExploreCareers, cardMyProgress, cardConnectCounselor;
    private Button btnStartAssessment, btnExploreCareers, btnViewReport, btnBookSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setupClickListeners();
        setupContent();
    }

    private void initViews() {
        tvGreeting = findViewById(R.id.tvGreeting);
        tvMotivationalQuote = findViewById(R.id.tvMotivationalQuote);
        
        cardAssessment = findViewById(R.id.cardAssessment);
        cardExploreCareers = findViewById(R.id.cardExploreCareers);
        cardMyProgress = findViewById(R.id.cardMyProgress);
        cardConnectCounselor = findViewById(R.id.cardConnectCounselor);
        
        btnStartAssessment = findViewById(R.id.btnStartAssessment);
        btnExploreCareers = findViewById(R.id.btnExploreCareers);
        btnViewReport = findViewById(R.id.btnViewReport);
        btnBookSession = findViewById(R.id.btnBookSession);
    }

    private void setupClickListeners() {
        btnStartAssessment.setOnClickListener(v -> {
            Toast.makeText(this, "Career Assessment feature coming soon!", Toast.LENGTH_SHORT).show();
        });

        btnExploreCareers.setOnClickListener(v -> {
            Toast.makeText(this, "Career Library feature coming soon!", Toast.LENGTH_SHORT).show();
        });

        btnViewReport.setOnClickListener(v -> {
            Toast.makeText(this, "Progress Report feature coming soon!", Toast.LENGTH_SHORT).show();
        });

        btnBookSession.setOnClickListener(v -> {
            Toast.makeText(this, "Counselor Booking feature coming soon!", Toast.LENGTH_SHORT).show();
        });

        // Card click listeners for better UX
        cardAssessment.setOnClickListener(v -> btnStartAssessment.performClick());
        cardExploreCareers.setOnClickListener(v -> btnExploreCareers.performClick());
        cardMyProgress.setOnClickListener(v -> btnViewReport.performClick());
        cardConnectCounselor.setOnClickListener(v -> btnBookSession.performClick());
    }

    private void setupContent() {
        // Set personalized greeting
        tvGreeting.setText("Hello, Student!");
        
        // Set motivational quote
        tvMotivationalQuote.setText("\"The future belongs to those who believe in the beauty of their dreams.\" - Eleanor Roosevelt");
    }
}
