package com.example.game.factories;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.game.managers.LifeManager;
import com.example.game.R;
import com.example.game.tools.UIColors;

public abstract class Transition extends AppCompatActivity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_congrats);
    updateLivesView();
  }

  /*
  Set button to go to another screen on click
   */
  abstract void setOnClickNext();

  /*
  Update UI assets to light or dark mode
   */
  abstract void updateUIColors();

  /*
  Update number of hearts on the screen with player's lives
   */
  public void updateLivesView() {
    UIColors ui = new UIColors(this);
    ImageView heart1 = findViewById(R.id.heart1);
    ImageView heart2 = findViewById(R.id.heart2);
    ImageView heart3 = findViewById(R.id.heart3);
    if (LifeManager.numLives == 2) {
      heart1.setImageResource(ui.getImage("heart_empty"));
    } else if (LifeManager.numLives == 1) {
      heart1.setImageResource(ui.getImage("heart_empty"));
      heart2.setImageResource(ui.getImage("heart_empty"));
    } else {
      heart1.setImageResource(ui.getImage("heart_empty"));
      heart2.setImageResource(ui.getImage("heart_empty"));
      heart3.setImageResource(ui.getImage("heart_empty"));
    }
  }
}
