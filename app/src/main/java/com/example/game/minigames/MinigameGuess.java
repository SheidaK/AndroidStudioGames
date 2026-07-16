package com.example.game.minigames;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.game.R;
import com.example.game.Settings;
import com.example.game.factories.Congrats;

import java.util.Random;

public class MinigameGuess extends Minigame {
  private int input;
  private int attempts = 0;
  private int bound = 10;
  private int num;
  private int time;
  private CountDownTimer countdown;
  private TextView showText;
  private EditText newInput;
  private TextView guessMessage;
  private Button takeGuess;
  private TextView attemptsView;
  private TextView showTime;
  private ConstraintLayout view;
  private String message;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_guess_the_number);
    view = findViewById(R.id.Guess);
    setAppearance();
    setDifficulty();
    updateLives();
    setupLevel();

    showText = findViewById(R.id.textViewGuess);
    showText.setText(getString(R.string.text_guess_a_number_from, bound - 1));

    showTime = findViewById(R.id.showTimer);
    attemptsView = findViewById(R.id.numAttempts);
    guessMessage = findViewById(R.id.messageInfo);
    newInput = findViewById(R.id.numInput);
    takeGuess = findViewById(R.id.buttonUserGuess);
  }

  protected void setupLevel() {
    switch (getIntent().getIntExtra("level", 1)) {
      case 1:
        bound = 10;
        break;
      case 2:
        bound = 20;
        break;
      case 3:
        bound = 30;
        break;
      case 4:
        bound = 40;
        break;
      case 5:
        bound = 50;
        break;
    }
  }

  public void onClickPlay(View v) {
    findViewById(R.id.play).setVisibility(View.INVISIBLE);
    countdown =
            new CountDownTimer(time, 1000) {
              public void onTick(long millisUntilFinished) {
                showTime.setText(getString(R.string.seconds_remaining) + millisUntilFinished / 1000);
              }

              public void onFinish() {
                endGame("tiles");
              }
            }.start();
    setupGame();
  }

  @Override
  void setupGame() {
    showText.setText(getString(R.string.start));
    Random random = new Random();
    num = random.nextInt(bound);

    attemptsView.setVisibility(View.VISIBLE);
    guessMessage.setVisibility(View.VISIBLE);
    newInput.setVisibility(View.VISIBLE);
    takeGuess.setVisibility(View.VISIBLE);

    TextView.OnEditorActionListener editorListener =
            new TextView.OnEditorActionListener() {
              @Override
              public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEND) {
                  Toast.makeText(MinigameGuess.this, "Send", Toast.LENGTH_SHORT);
                }
                return false;
              }
            };
    newInput.setOnEditorActionListener(editorListener);

    takeGuess.setOnClickListener(
            new View.OnClickListener() {
              @Override
              public void onClick(View v) {
                input = Integer.parseInt(newInput.getText().toString());
                checkWin();
                guessMessage.setText(message);
                attemptsView.setText(getString(R.string.text_attempts, attempts));
              }
            });
  }

  @Override
  void checkWin() {
    if (input < 0 || input >= bound) {
      message = getString(R.string.out_of_bounds);
    } else {
      if (num == input) {
        message = getString(R.string.correct);
        countdown.cancel();
        Intent intent = new Intent(this, Congrats.class);
        intent.putExtra("current game", "guess");
        startActivity(intent);
      } else if (num < input) {
        message = getString(R.string.high);
      } else {
        message = getString(R.string.low);
      }
    }
    attempts++;

    // restart game and lose a life if guesses >= 10
    if (attempts > 10) {
      takeGuess.setVisibility(View.INVISIBLE);
      endGame("class");
    }
  }

  @Override
  void setAppearance() {
    if (Settings.appearance == 1) {
      view.setBackgroundResource(R.drawable.d_bg);
    }
  }

  @Override
  void setDifficulty() {
    if (Settings.difficulty == 0) {
      time = 60000;
    } else if (Settings.difficulty == 1) {
      time = 45000;
    } else if (Settings.difficulty == 2) {
      time = 30000;
    }
  }

  @Override
  protected void onStop() {
    super.onStop();
    userManager.saveCurrentGame(1);
  }
}