package com.example.game.minigames;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.example.game.managers.LifeManager;
import com.example.game.R;
import com.example.game.Settings;
import com.example.game.factories.TransitionFactory;
import com.example.game.factories.MoleFactory;
import com.example.game.mole.MoleUnit;
/**
 * A MinigameMole.
 * Represents a whack a mole game.
 */
public class MinigameMole extends Minigame {

  /**
   *The variable holes represents a list of holes on the game board.
   */
  private List<View> holes;
  /**
   *
   */
  private List<MoleUnit> moleUnits;
  /**
   *The variable hole represents a hole on the game board in which a mole would appear.
   */
  private View hole;
  /**
   *The variable showTime represents a TextView that will displaythe time remaining to the user.
   */
  private TextView showTime;
  /**
   *The variable time represents the time limit of the game which in this case is one minute..
   */
  private long time = 60000;
  /**
   *The variable moleTime represents the time between each appearance of the mole.
   */
  private int moleTime; // how often a mole appears
  /**
   *The variable scoreOfGame the total score earned.
   */
  private int scoreOfGame = 0;
  /**
   *The variable moleScore represents the score earned in this game.
   */
  private int moleScore;
  /**
   *The boolean hit is true when the user has clicked on the mole and false if it hasn't.
   */
  private boolean hit;
  /**
   * Creates a new whack a mole game.
   * @param savedInstanceState is a Bundle object that is passed into the onCreate to create the
   * whack a mole activity.
   */
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_mole);
    TableLayout board = findViewById(R.id.board);
    holes = board.getTouchables();
    moleUnits = new ArrayList<>();
    setAppearance();
    setDifficulty();
    updateLives();
    setupLevel();
  }

  /**
   * This will set up the game to its corresponding level. Each level will have 'level' kinds of
   * moles.
   */
  protected void setupLevel() {
    int numMoles = getIntent().getIntExtra("level", 1);
    MoleFactory factory = new MoleFactory();
    moleUnits = factory.createMoles(numMoles);
  }
  /**
   * onClickPlay is called when the v is clicked by the user.
   * @param v is the View Play.
   */

  public void onClickPlay(View v) {
    findViewById(R.id.play).setVisibility(View.INVISIBLE);
    showTime = findViewById(R.id.timeView);
    new CountDownTimer(60000, 1000) {
      public void onTick(long millisUntilFinished) {
        showTime.setText(getString(R.string.seconds_remaining) + millisUntilFinished / 1000);
        time -= 1000;
      }

      public void onFinish() {
        showTime.setText(getString(R.string.congrats));
      }
    }.start();
    setupGame();
  }
  /**
   * setUpGame will set up the whack a mole game .
   * @param v is the View Play.
   */

  @Override
  void setupGame() {
    if (time > 0) {
      Random random = new Random();
      int currentMole = random.nextInt(9);
      hole = holes.get(currentMole);
      moleScore = random.nextInt(moleUnits.size()); // pick the type of mole
      hole.setBackgroundResource(moleUnits.get(moleScore).getDrawable());
      hitCountdown();
      checkButton();
    } else {
      new CountDownTimer(3000, 1000) {
        public void onTick(long millisUntilFinished) {
          TextView dead1 = findViewById(R.id.dead);
          dead1.setText(getString(R.string.overGame));
        }

        public void onFinish() {
          checkWin();
        }
      }.start();
    }
  }

  /**
   * Helper function for setupGame() Creates a CountDownTimer that will countdown the time left to
   * hit the mole
   */
  protected void hitCountdown() {
    new CountDownTimer(moleTime, 1000) {
      public void onTick(long millisUntilFinished) {}

      public void onFinish() {
        if (!hit && time > 0) {
          LifeManager.loseLife();
          updateLives();
          hole.setBackgroundResource(R.drawable.hole);
        }
        if (LifeManager.numLives == 0) {
          checkWin();
        } else {
          setupGame();
        }
      }
    }.start();
    hit = false;
  }

  /** Helper function for setupGame() This will check if the player clicked on the mole */
  protected void checkButton() {
    View button = findViewById(hole.getId());
    button.setOnClickListener(
            new View.OnClickListener() {
              @Override
              public void onClick(View v) {
                // code here executes on main thread after user presses the specific hole
                if (!hit) {
                  scoreOfGame += moleScore + 1;
                  TextView textView = findViewById(R.id.Score);
                  textView.setText(getString(R.string.score) + scoreOfGame);
                  hole.setBackgroundResource(R.drawable.hole);
                  hit = true;
                }
              }
            });
  }

  @Override
  void checkWin() {
    LifeManager.resetLives();
    TransitionFactory factory = new TransitionFactory();
    Intent intent = new Intent(this, factory.createTransition("congrats"));
    intent.putExtra("current game", "mole");
    startActivity(intent);
  }

  @Override
  void setAppearance() {
    if (Settings.appearance == 1) {
      View grass = findViewById(R.id.grass);
      grass.setBackgroundResource(R.drawable.d_bg_mole);
    }
  }

  @Override
  void setDifficulty() {
    if (Settings.difficulty == 0) {
      moleTime = 5000;
    } else if (Settings.difficulty == 1) {
      moleTime = 3000;
    } else if (Settings.difficulty == 2) {
      moleTime = 1000;
    }
  }

  @Override
  protected void onStop() {
    super.onStop();
    userManager.saveCurrentGame(3);
  }
}