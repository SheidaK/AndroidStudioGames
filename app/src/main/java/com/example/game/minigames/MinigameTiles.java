package com.example.game.minigames;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.example.game.R;
import com.example.game.Settings;
import com.example.game.factories.Congrats;

import java.util.ArrayList;
import java.util.Random;

public class MinigameTiles extends Minigame {

  private TableLayout board; // empty table layout to be populated with cards
  private int flipped; // number of cards user has flipped in the current round
  private int unmatched; // number of pairs left to match
  private View card1; // first flipped card
  private View card2; // second flipped card
  private int timeCounter = 30;
  private int movesCounter;
  private TextView moves;
  private TextView timer;
  private CountDownTimer countdown;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_tiles);
    board = findViewById(R.id.board);
    setAppearance();
    setDifficulty();
    updateLives();
    setupLevel();

    moves = findViewById(R.id.moves);
    timer = findViewById(R.id.timer);
  }

  protected void setupLevel() {
    switch (getIntent().getIntExtra("level", 1)) {
      case 1:
        unmatched = 2;
        setupBoard(2, 2);
        break;
      case 2:
        unmatched = 3;
        setupBoard(3, 2);
        break;
      case 3:
        unmatched = 4;
        setupBoard(4, 2);
        break;
      case 4:
        unmatched = 6;
        setupBoard(4, 3);
        break;
      case 5:
        unmatched = 8;
        setupBoard(4, 4);
        break;
    }
  }

  public void setupBoard(int numCols, int numRows) {
    board.removeAllViews();
    ArrayList<ImageButton> cards = new ArrayList<>();
    // create empty cards, going through each column and row
    for (int i = 0; i < numRows; i++) {
      TableRow row = new android.widget.TableRow(this);
      row.setId(View.generateViewId());
      row.setGravity(android.view.Gravity.CENTER);
      board.addView(row);
      for (int j = 0; j < numCols; j++) {
        ImageButton card = new ImageButton(this);
        card.setId(View.generateViewId());
        card.setPadding(0, 0, 0, 0);
        card.setScaleType(ImageView.ScaleType.FIT_CENTER);
        cards.add(card);
        row.addView(card);
      }
    }

    shuffleBoard(cards, numCols, numRows);
  }

  public void onClickPlay(View v) {
    findViewById(R.id.play).setVisibility(View.INVISIBLE);
    // create countdown when click on play button
    countdown =
            new CountDownTimer(timeCounter * 1000, 1000) {
              public void onTick(long millisUntilFinished) {
                timer.setText(String.valueOf(timeCounter));
                timeCounter--;
              }

              public void onFinish() {
                timer.setText(getString(R.string.overGame));

                new CountDownTimer(3000, 1000) {
                  public void onTick(long millisUntilFinished) {
                  }

                  public void onFinish() {
                    endGame("tiles");
                  }
                }.start();
              }
            }.start();
    moves.setText(String.valueOf(0));
    setupGame();
  }

  @Override
  void setAppearance() {
    View tile = findViewById(R.id.Tiles);
    if (Settings.appearance == 1) {
      board.setBackgroundResource(R.drawable.gray);
      tile.setBackgroundResource(R.drawable.gray);
    }
  }

  @Override
  void setDifficulty() {}

  @Override
  void setupGame() {
    // create listener to define what happens when a card is chosen
    View.OnClickListener cardListener =
            new View.OnClickListener() {

              @Override
              public void onClick(android.view.View v) {
                if (flipped >= 2 | timeCounter == 0) // do nothing if flipped tiles are 2 or more
                  return;
                ImageButton card = (ImageButton) v;
                card.setImageResource(android.R.color.transparent); // flip card over to the front
                if (flipped == 0) {
                  card1 = v;
                  flipped++;
                  movesCounter++;
                } else if (flipped == 1) {
                  card2 = v;
                  if (card1.getId() == card2.getId()) // if a card is flipped twice
                    return;
                  flipped++;
                  movesCounter++;

                  if (checkMatch()) {
                    // remove cards from the board if they match
                    final Handler handler = new Handler();

                    handler.postDelayed(
                            new Runnable() {
                              @Override
                              public void run() {
                                card1.setVisibility(View.INVISIBLE);
                                card2.setVisibility(View.INVISIBLE);
                                flipped = 0;
                              }
                            },
                            500);
                    checkWin();
                  } else {
                    // not a match; flip cards back to retry
                    final Handler handler = new Handler();

                    handler.postDelayed(
                            new Runnable() {
                              @Override
                              public void run() {
                                flipOver(card1);
                                flipOver(card2);
                                flipped = 0;
                              }
                            },
                            500);
                  }
                }
                moves.setText(String.valueOf(movesCounter));
              }
            };

    // assign custom listener to all cards on the board
    ArrayList<View> cards = board.getTouchables();
    for (View card : cards) {
      card.setOnClickListener(cardListener);
      flipOver(card);
    }
  }

  @Override
  void checkWin() {
    if (unmatched == 0) {
      countdown.cancel();
      Intent intent = new Intent(this, Congrats.class);
      intent.putExtra("current game", "tiles");
      startActivity(intent);
    }
  }

  // flip card over to its back
  private void flipOver(View v) {
    ImageButton card = (ImageButton) v;
    card.setImageResource(R.drawable.card_back);
  }

  // check if the two selected cards match
  private boolean checkMatch() {
    boolean t =
            card1.getBackground().getConstantState().equals(card2.getBackground().getConstantState());
    if (t) {
      unmatched--;
    }
    return t;
  }

  private void shuffleBoard(ArrayList<ImageButton> cards, int numRows, int numCols) {
    ArrayList<Integer> item_ids = new ArrayList<>();
    for (int i = 0; i < numRows * numCols / 2; i++) {
      item_ids.add(i + 1);
      item_ids.add(i + 1);
    }

    int i = numRows * numCols;

    for (View card : cards) {
      Random rand = new Random();
      int r = rand.nextInt(i); // pick a random number in [0, 16)
      i--;
      int id = item_ids.get(r);
      item_ids.remove(r);
      switch (id) {
        case 1:
          card.setBackgroundResource(R.drawable.card_front1);
          break;
        case 2:
          card.setBackgroundResource(R.drawable.card_front2);
          break;
        case 3:
          card.setBackgroundResource(R.drawable.card_front3);
          break;
        case 4:
          card.setBackgroundResource(R.drawable.card_front4);
          break;
        case 5:
          card.setBackgroundResource(R.drawable.card_front5);
          break;
        case 6:
          card.setBackgroundResource(R.drawable.card_front6);
          break;
        case 7:
          card.setBackgroundResource(R.drawable.card_front7);
          break;
        case 8:
          card.setBackgroundResource(R.drawable.card_front8);
          break;
      }
    }
  }

  @Override
  protected void onStop() {
    super.onStop();
    userManager.saveCurrentGame(2);
  }
}