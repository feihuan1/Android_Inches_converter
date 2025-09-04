package com.example.inchesconverter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    private EditText inchesText;
    private Button calculateButton;
    private TextView metersText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findView();
        setupButtonClickListener();
    }

    private void setupButtonClickListener() {
        calculateButton.setOnClickListener(view -> {
            String inches = inchesText.getText().toString();
            if (inches.isEmpty()) {
                return;
            }
            try{
                double meters = Double.parseDouble(inches) * 0.0254;
                metersText.setText(String.format(Locale.CANADA,"%.2f meters", meters));
            }catch (NumberFormatException e){
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            } finally {
                inchesText.setText("");
            }

        });
    }

    private void findView() {
        inchesText = findViewById(R.id.inches_edit_text);
        calculateButton = findViewById(R.id.calculate_button);
        metersText = findViewById(R.id.meters_text_view);
    }
}