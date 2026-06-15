package com.example.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/*
Student name - Maksatbek Adylov
Student id - 56422
Set 5
 */

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            GameActivity.class);

            intent.putExtra("row", MazeData.START_ROW);
            intent.putExtra("col", MazeData.START_COL);

            startActivity(intent);
        });
    }
}