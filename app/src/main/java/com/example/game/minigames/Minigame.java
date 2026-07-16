package com.example.game.minigames;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.game.GameOver;
import com.example.game.managers.LifeManager;
import com.example.game.Presenter.UserManager;
import com.example.game.R;
import com.example.game.Settings;
import com.example.game.factories.TransitionFactory;

public abstract class Minigame extends AppCompatActivity {
  protected UserManager userManager;

  public Minigame() {}

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    userManager = new UserManager(this);
  }

  @Override
  protected void onStop() {
    super.onStop();
  }

  abstract void setupGame();

  // restart the level or go to game over screen
  protected void endGame(String currentGame) {
    if (LifeManager.numLives == 0) {
      LifeManager.resetLives();
      Intent intent = new Intent(this, GameOver.class);
      startActivity(intent);
    } else {
      LifeManager.loseLife();
      TransitionFactory factory = new TransitionFactory();
      Intent intent = new Intent(this, factory.createTransition("congrats"));
      intent.putExtra("current game", currentGame);
      startActivity(intent);
    }
  }

  // update the number of hearts on the screen
  protected void updateLives() {
    ImageView heart1 = findViewById(R.id.heart1);
    ImageView heart2 = findViewById(R.id.heart2);
    ImageView heart3 = findViewById(R.id.heart3);
    if (Settings.appearance == 0) {
      heart1.setImageResource(R.drawable.l_heart_full);
      heart2.setImageResource(R.drawable.l_heart_full);
      heart3.setImageResource(R.drawable.l_heart_full);
      if (LifeManager.numLives == 2) {
        heart1.setImageResource(R.drawable.l_heart_empty);
      } else if (LifeManager.numLives == 1) {
        heart1.setImageResource(R.drawable.l_heart_empty);
        heart2.setImageResource(R.drawable.l_heart_empty);
      } else if (LifeManager.numLives == 0) {
        heart1.setImageResource(R.drawable.l_heart_empty);
        heart2.setImageResource(R.drawable.l_heart_empty);
        heart3.setImageResource(R.drawable.l_heart_empty);
      }
    } else {
      if (LifeManager.numLives == 2) {
        heart1.setImageResource(R.drawable.d_heart_empty);
      } else if (LifeManager.numLives == 1) {
        heart1.setImageResource(R.drawable.d_heart_empty);
        heart2.setImageResource(R.drawable.d_heart_empty);
      } else if (LifeManager.numLives == 0) {
        heart1.setImageResource(R.drawable.d_heart_empty);
        heart2.setImageResource(R.drawable.d_heart_empty);
        heart3.setImageResource(R.drawable.d_heart_empty);
      }
    }
  }

  abstract void checkWin();

  abstract void setAppearance();

  abstract void setDifficulty();
}
