package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainMenu extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_menu);
  }

  public void onClickPlay(View v) {
    Intent intent = new Intent(v.getContext(), LevelSelect.class);
    switch (v.getId()) {
      case R.id.sel_guess:
        intent.putExtra("game", "guess");
        break;
      case R.id.sel_tiles:
        intent.putExtra("game", "tiles");
        break;
      case R.id.sel_mole:
        intent.putExtra("game", "mole");
        break;
    }
    startActivity(intent);
  }

  public void onClickSettings(View v) {
    Intent intent = new Intent(v.getContext(), Settings.class);
    startActivity(intent);
  }
}
