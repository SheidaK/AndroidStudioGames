package com.example.game.factories;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.game.R;
import com.example.game.ScoreBoard;
import com.example.game.tools.UIColors;

public class Congrats extends Transition {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_congrats);
    MediaPlayer win = MediaPlayer.create(Congrats.this, R.raw.win);
    win.start();
    updateUIColors();
    setOnClickNext();
  }

  @Override
  void updateUIColors() {
    UIColors ui = new UIColors(this);
    ConstraintLayout view = findViewById(R.id.congrats_view);
    view.setBackgroundResource(ui.getImage("bg_congrats"));
    ImageView heart1 = findViewById(R.id.heart1);
    heart1.setImageResource(ui.getImage("heart_full"));
    ImageView heart2 = findViewById(R.id.heart2);
    heart2.setImageResource(ui.getImage("heart_full"));
    ImageView heart3 = findViewById(R.id.heart3);
    heart3.setImageResource(ui.getImage("heart_full"));
    ImageView next = findViewById(R.id.next);
    next.setBackgroundResource(ui.getImage("next"));
    ImageView bubble = findViewById(R.id.bubble);
    bubble.setImageResource(ui.getImage("bubble"));
    ImageView youwin = findViewById(R.id.youwin);
    youwin.setImageResource(ui.getImage("youwin"));
    ImageView cat = findViewById(R.id.cat);
    cat.setImageResource(ui.getImage("cat_yay"));
  }

  @Override
  void setOnClickNext() {
    ImageView ico = findViewById(R.id.ico_game);
    ImageButton cont = findViewById(R.id.next);
    String currentGame = getIntent().getStringExtra("current game");

    if (currentGame == null) {
      currentGame = "guess";
    }

    if (currentGame.equals("guess")) {
      ico.setImageResource(R.drawable.ico_guess);
      cont.setOnClickListener(
              new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  Intent intent = new Intent(v.getContext(), ScoreBoard.class);
                  intent.putExtra("current game", "GuessNumberBestScore");
                  startActivity(intent);
                }
              });
    } else if (currentGame.equals("tiles")) {
      ico.setImageResource(R.drawable.ico_tiles);
      cont.setOnClickListener(
              new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  Intent intent = new Intent(v.getContext(), ScoreBoard.class);
                  intent.putExtra("current game", "TilesBestScore");
                  startActivity(intent);
                }
              });
    } else {
      ico.setImageResource(R.drawable.ico_mole);
      cont.setOnClickListener(
              new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  Intent intent = new Intent(v.getContext(), ScoreBoard.class);
                  intent.putExtra("current game", "MoleBestScore");
                  startActivity(intent);
                }
              });
    }
  }
}