package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import com.example.game.managers.LifeManager;

public class GameOver extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gameover);

        MediaPlayer gameOver = MediaPlayer.create(GameOver.this, R.raw.game_over);
        gameOver.start();
    }

    public void onClick(View v) {
        LifeManager.resetLives();
        Intent intent = new Intent(this, MainMenu.class);
        startActivity(intent);
    }
}