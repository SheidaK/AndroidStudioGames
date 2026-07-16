package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.game.minigames.MinigameGuess;
import com.example.game.minigames.MinigameMole;
import com.example.game.minigames.MinigameTiles;

public class LevelSelect extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_level_select);
  }

  public void onClickSelectLevel(View v) {
    String game = getIntent().getStringExtra("game");

    if (game == null) {
      game = "guess";
    }

    Intent intent;

    if (game.equals("guess")) {
      intent = new Intent(v.getContext(), MinigameGuess.class);
    } else if (game.equals("tiles")) {
      intent = new Intent(v.getContext(), MinigameTiles.class);
    } else {
      intent = new Intent(v.getContext(), MinigameMole.class);
    }

    switch (v.getId()) {
      case R.id.lv2:
        intent.putExtra("level", 2);
        break;
      case R.id.lv3:
        intent.putExtra("level", 3);
        break;
      case R.id.lv4:
        intent.putExtra("level", 4);
        break;
      case R.id.lv5:
        intent.putExtra("level", 5);
        break;
      default:
        intent.putExtra("level", 1);
    }
    startActivity(intent);
  }

  public void onClickSettings(View v) {
    Intent intent = new Intent(v.getContext(), Settings.class);
    startActivity(intent);
  }
}
