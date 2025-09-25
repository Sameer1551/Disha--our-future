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

public class OnboardingFragment3 extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding_3, container, false);
        
        TextView title = view.findViewById(R.id.title);
        TextView description = view.findViewById(R.id.description);
        ImageView illustration = view.findViewById(R.id.illustration);
        
        title.setText("Talk About Your Future. Confidently.");
        description.setText("We know parents want the best for you. Our reports give you a clear, data-driven way to share your strengths and show them your potential in new-age careers.");
        
        // Set illustration (you can replace with actual drawable)
        illustration.setImageResource(R.drawable.ic_launcher_foreground);
        
        return view;
    }
}
