package com.example.game;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.game.Model.UserDatabase;
import com.example.game.Presenter.ScoreboardManager;

public class ScoreBoard extends AppCompatActivity {

    private TextView firstBest;
    private TextView secondBest;
    private TextView thirdBest;
    private TextView firstBestScore;
    private TextView secondBestScore;
    private TextView thirdBestScore;
    private ScoreboardManager boardManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boardManager = new ScoreboardManager(new UserDatabase(this));
        setContentView(R.layout.activity_score_board);
        firstBest = findViewById(R.id.firstBest);
        firstBestScore = findViewById(R.id.firstBestScore);
        secondBest = findViewById(R.id.secondBest);
        secondBestScore = findViewById(R.id.secondBestScore);
        thirdBest = findViewById(R.id.thirdBest);
        thirdBestScore = findViewById(R.id.thirdBestScore);


        String currentGame = getIntent().getStringExtra("current game");
        String[][] scores = boardManager.get_score(currentGame, 3);
        firstBest.setText(scores[0][0]);
        secondBest.setText(scores[1][0]);
        thirdBest.setText(scores[2][0]);
        firstBestScore.setText(scores[0][1]);
        secondBestScore.setText(scores[1][1]);
        thirdBestScore.setText(scores[2][1]);
    }

    public void onClickExit(View v) {
        Intent intent = new Intent(this, MainMenu.class);
        startActivity(intent);
    }
}
