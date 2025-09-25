package com.example.myapplication2.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication2.R;

public class OnboardingFragment1 extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding_1, container, false);
        
        TextView title = view.findViewById(R.id.title);
        TextView description = view.findViewById(R.id.description);
        ImageView illustration = view.findViewById(R.id.illustration);
        
        title.setText("What Do You Love to Do?");
        description.setText("Before you choose a path, let's explore your world. What makes you curious? What problems do you love to solve? What sparks your imagination?");
        
        // Set illustration (you can replace with actual drawable)
        illustration.setImageResource(R.drawable.ic_launcher_foreground);
        
        return view;
    }
}
