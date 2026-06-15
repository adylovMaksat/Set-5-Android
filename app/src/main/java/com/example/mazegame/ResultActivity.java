package com.example.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Button restart =
                findViewById(R.id.btnRestart);

        Button menu =
                findViewById(R.id.btnMenu);

        restart.setOnClickListener(v -> {

            Intent intent =
                    new Intent(this,
                            GameActivity.class);

            intent.putExtra("row",
                    MazeData.START_ROW);

            intent.putExtra("col",
                    MazeData.START_COL);

            startActivity(intent);
            finish();
        });

        menu.setOnClickListener(v -> {

            Intent intent =
                    new Intent(this,
                            MainActivity.class);

            startActivity(intent);
            finish();
        });
    }
}
