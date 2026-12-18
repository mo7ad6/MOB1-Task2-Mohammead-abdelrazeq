package com.example.diceroller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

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

        binding.rollButton.setOnClickListener(v -> {
            Random r = new Random();
            int number = r.nextInt(6) + 1;

            switch (number) {
                case 1:
                    binding.diceImage.setImageResource(R.drawable.dice_1);
                    break;

                case 2:
                    binding.diceImage.setImageResource(R.drawable.dice_2);
                    break;

                case 3:
                    binding.diceImage.setImageResource(R.drawable.dice_3);
                    break;

                case 4:
                    binding.diceImage.setImageResource(R.drawable.dice_4);
                    break;

                case 5:
                    binding.diceImage.setImageResource(R.drawable.dice_5);
                    break;

                case 6:
                    binding.diceImage.setImageResource(R.drawable.dice_6);
                    break;
            }

        });
    }
}