package com.example.mazegame;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    int row;
    int col;

    Button btnLeft, btnRight, btnUp, btnDown;
    TextView txtInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        row = getIntent().getIntExtra("row",0);
        col = getIntent().getIntExtra("col",0);

        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);

        txtInfo = findViewById(R.id.txtInfo);

        updateRoom();

        btnLeft.setOnClickListener(v -> {
            if(canMoveLeft()){
                col--;
                updateRoom();
            }
        });

        btnRight.setOnClickListener(v -> {
            if(canMoveRight()){
                col++;
                updateRoom();
            }
        });

        btnUp.setOnClickListener(v -> {
            if(canMoveUp()){
                row--;
                updateRoom();
            }
        });

        btnDown.setOnClickListener(v -> {
            if(canMoveDown()){
                row++;
                updateRoom();
            }
        });
    }

    private void updateRoom(){

        int room = MazeData.MAZE[row][col];

        if(room == 0){

            Intent intent =
                    new Intent(this,
                            ResultActivity.class);

            startActivity(intent);
            finish();
            return;
        }

        txtInfo.setText(
                "Row: " + row +
                        "\nCol: " + col +
                        "\nValue: " + room
        );

        updateButton(btnLeft, canMoveLeft());
        updateButton(btnRight, canMoveRight());
        updateButton(btnUp, canMoveUp());
        updateButton(btnDown, canMoveDown());
    }

    private void updateButton(Button button, boolean enabled){

        button.setEnabled(enabled);

        if(enabled){
            button.setBackgroundColor(Color.GREEN);
        }else{
            button.setBackgroundColor(Color.GRAY);
        }
    }

    private boolean canMoveLeft(){
        int room = MazeData.MAZE[row][col];
        return (room & 1) != 0 && col > 0;
    }

    private boolean canMoveRight(){
        int room = MazeData.MAZE[row][col];
        return (room & 2) != 0 &&
                col < MazeData.MAZE[0].length - 1;
    }

    private boolean canMoveUp(){
        int room = MazeData.MAZE[row][col];
        return (room & 4) != 0 && row > 0;
    }

    private boolean canMoveDown(){
        int room = MazeData.MAZE[row][col];
        return (room & 8) != 0 &&
                row < MazeData.MAZE.length - 1;
    }
}