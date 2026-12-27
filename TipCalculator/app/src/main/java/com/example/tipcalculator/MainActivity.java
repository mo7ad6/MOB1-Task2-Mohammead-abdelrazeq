
package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tipcalculator.databinding.ActivityMainBinding;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private double bill = 0;
    private double tip = 0;
    private double total = 0;
    private double percentage = 18;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.billAmount.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                if (s.toString().isEmpty()) {
                    bill = 0;
                } else {
                    try {
                        bill = Double.parseDouble(s.toString());
                    } catch (NumberFormatException e) {
                        bill = 0;
                    }
                }

                calculateTip();
            }
        });

        binding.tipOptions.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.tip15) {
                percentage = 15;
            } else if (checkedId == R.id.tip18) {
                percentage = 18;
            } else if (checkedId == R.id.tip20) {
                percentage = 20;
            }

            calculateTip();
        });

        binding.roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            calculateTip();
        });

        calculateTip();
    }

    private void calculateTip() {

        tip = bill * percentage / 100;

        if (binding.roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        total = bill + tip;

        binding.tipResult.setText(
                String.format(Locale.US, "$%.2f", tip)
        );

        binding.totalResult.setText(
                String.format(Locale.US, "$%.2f", total)
        );
    }
}
