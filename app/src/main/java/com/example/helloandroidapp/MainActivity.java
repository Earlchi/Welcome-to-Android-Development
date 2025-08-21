package com.example.helloandroidapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView textMessage;
    private Button btnClick, btnReset;
    private int clickCount = 0;   // 🔹 counter variable
    private static final String KEY_TEXT = "key_text";
    private static final String KEY_COUNT = "key_count";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textMessage = findViewById(R.id.textMessage);
        btnClick = findViewById(R.id.btnClick);
        btnReset = findViewById(R.id.btnReset);

        // Restore saved state (for screen rotations, etc.)
        if (savedInstanceState != null) {
            textMessage.setText(savedInstanceState.getString(KEY_TEXT));
            clickCount = savedInstanceState.getInt(KEY_COUNT, 0);
        }

        // 🔹 "Click Me!" button logic
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickCount++;
                textMessage.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
                textMessage.setText("Clicked " + clickCount + " time(s)!");
            }
        });

        // 🔹 "Reset" button logic
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                clickCount = 0; // reset counter
                textMessage.setTextColor(getResources().getColor(android.R.color.black));
                textMessage.setText(getString(R.string.welcome_message));
            }
        });
    }

    // 🔹 Save state on rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_TEXT, textMessage.getText().toString());
        outState.putInt(KEY_COUNT, clickCount);
    }
}