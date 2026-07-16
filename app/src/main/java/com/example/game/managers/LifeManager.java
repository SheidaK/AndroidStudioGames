package com.example.game.managers;

import androidx.appcompat.app.AppCompatActivity;

public class LifeManager extends AppCompatActivity {
  public static int numLives = 3;

  // decrease number of lives by 1
  public static void loseLife() {
    numLives--;
  }

  // reset number of lives back to default
  public static void resetLives() {
    numLives = 3;
  }
}