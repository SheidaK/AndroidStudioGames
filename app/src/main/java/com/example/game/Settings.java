package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;

import com.yariksoffice.lingver.Lingver;
import com.example.game.Presenter.UserManager;

public class Settings extends AppCompatActivity {
  UserManager userManager;
  public static int difficulty; // 0: easy, 1: medium, 2: hard
  public static int appearance; // 0: light, 1: dark
  private String language; // en - english, fr - french

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_settings);
    userManager = new UserManager(this);
    getConfig();
    updateConfigView();
  }

  /*
  Get user settings from database
   */
  private void getConfig() {
    difficulty = userManager.getCurrentDifficulty();
    language = userManager.getCurrentLanguage();
    appearance = userManager.getCurrentAppearance();
  }

  /*
  Show saved game settings as checked radio buttons
   */
  public void updateConfigView() {
    switch (difficulty) {
      case 1:
        RadioButton medium = findViewById(R.id.medium);
        medium.setChecked(true);
        break;
      case 2:
        RadioButton hard = findViewById(R.id.hard);
        hard.setChecked(true);
        break;
      default:
        RadioButton easy = findViewById(R.id.easy);
        easy.setChecked(true);
    }

    if (language.equals("fr")) {
      RadioButton fr = findViewById(R.id.french);
      fr.setChecked(true);
    } else {
      RadioButton en = findViewById(R.id.english);
      en.setChecked(true);
    }

    if (appearance == 1) {
      RadioButton dark = findViewById(R.id.dark);
      dark.setChecked(true);
    } else {
      RadioButton light = findViewById(R.id.light);
      light.setChecked(true);
    }
  }

  /*
  Set in-game text to language selected by radio button <view>
   */
  public void changeLanguage(View view) {
    if (view.getId() == R.id.french) {
      language = "fr";
      Lingver.getInstance().setLocale(this, "fr");
    } else {
      language = "en";
      Lingver.getInstance().setLocale(this, "en");
    }
  }

  /*
  Set UI colors to light/dark selected by radio button <view>
   */
  public void changeAppearance(View view) {
    if (view.getId() == R.id.dark) {
      appearance = 1;
    } else {
      appearance = 0;
    }
  }

  /*
  Set mini game difficulty to difficulty selected by radio button <view>
   */
  public void changeDifficulty(View view) {
    switch (view.getId()) {
      case R.id.medium:
        difficulty = 1;
        break;
      case R.id.hard:
        difficulty = 2;
        break;
      default:
        difficulty = 0;
    }
  }

  /*
  Apply checked settings and save choices to the database
   */
  public void applyCustomizations(View view) {
    userManager.saveCustomization(appearance, difficulty, language);
    Intent intent = new Intent(this, MainMenu.class);
    startActivity(intent);
  }
}
