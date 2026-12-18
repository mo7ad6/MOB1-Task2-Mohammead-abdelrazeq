package com.example.lemonade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonade.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private int currentStage = 1;
    private int squeezeCount = 0;
    private int requiredSqueezes = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        binding.lemonImage.setOnClickListener(v -> {

            switch (currentStage) {

                case 1:
                    // Pick Lemon
                    currentStage = 2;

                    binding.lemonImage.setImageResource(R.drawable.lemon);
                    binding.Text.setText("Tap the lemon to squeeze it");
                    break;

                case 2:
                    currentStage = 3;

                    Random random = new Random();
                    requiredSqueezes = random.nextInt(4) + 2;
                    squeezeCount = 0;

                    binding.lemonImage.setImageResource(R.drawable.lemon_squeeze);
                    binding.Text.setText(
                            "Squeeze the lemon: 0 / " + requiredSqueezes
                    );
                    break;

                case 3:
                    squeezeCount++;

                    if (squeezeCount >= requiredSqueezes) {
                        currentStage = 4;

                        binding.lemonImage.setImageResource(R.drawable.lemon_drink);
                        binding.Text.setText("Tap the lemonade to drink it");

                    } else {
                        binding.Text.setText(
                                "Squeeze the lemon: " + squeezeCount +
                                        " / " + requiredSqueezes
                        );
                    }
                    break;

                case 4:
                    currentStage = 1;
                    squeezeCount = 0;
                    requiredSqueezes = 0;

                    binding.lemonImage.setImageResource(R.drawable.lemon_tree);
                    binding.Text.setText("Tap the lemon tree to pick a lemon");
                    break;
            }

    });

    }
}