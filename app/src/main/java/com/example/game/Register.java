package com.example.game;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.game.Presenter.UserManager;


public class Register extends AppCompatActivity implements View.OnClickListener {

  private Button loginButton;
  private Button registerButton;

  private TextView loginMessage;

  private EditText passwordRegister;
  private TextView passwordText;

  private EditText usernameRegister;
  private TextView usernameText;

  static String currentUser;

  UserManager userManager;


  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_register);
    userManager = new UserManager(this);

    loginButton = findViewById(R.id.loginButton);
    registerButton = findViewById(R.id.registerButton);

    loginMessage = findViewById(R.id.loginMessage);


    passwordRegister = findViewById(R.id.passwordRegister);
    passwordText = findViewById(R.id.passwordText);
    usernameRegister = findViewById(R.id.usernameRegister);
    usernameText = findViewById(R.id.userText);

    registerButton.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View v) {
        String name = usernameRegister.getText().toString();
        String password = passwordRegister.getText().toString();
        if (name.equals("")) {
          Toast.makeText(getApplicationContext(), "Please enter a username", Toast.LENGTH_SHORT).show();
        } else if (password.equals("")) {
          Toast.makeText(getApplicationContext(), "Please enter a password", Toast.LENGTH_SHORT).show();
        } else {
          boolean checkName = userManager.checkUsername(name);
          if (!checkName) {
            boolean insert = userManager.insert(name, password);
            if (insert) {
              Toast.makeText(getApplicationContext(), "Registered Successfully, please login", Toast.LENGTH_SHORT).show();
            }
          } else {
            Toast.makeText(getApplicationContext(), "Username already exists", Toast.LENGTH_SHORT).show();
          }

        }
      }
    });

    loginButton.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        String name = usernameRegister.getText().toString();
        String password = passwordRegister.getText().toString();
        Boolean checkLogin = userManager.userPassword(name, password);
        if (checkLogin ) {
          Toast.makeText(getApplicationContext(), "Login successful", Toast.LENGTH_SHORT).show();
          currentUser = name;
                    userManager.updateCurrentUser(name);
          Intent intent = new Intent(view.getContext(), MainMenu.class);
          startActivity(intent);
//          int currLevel = userManager.getCurrentGame();
//          if (currLevel != 0) {
//            Settings.difficulty = userManager.getCurrentDifficulty();
//            Settings.appearance = userManager.getCurrentAppearance();
//            Settings.language = userManager.getCurrentLanguage();
//            Intent intent;
//            switch (currLevel) {
//              case 2:
//                intent = new Intent(view.getContext(), LevelSelect.class);
//                break;
//              case 3:
//                intent = new Intent(view.getContext(), MinigameMole.class);
//                break;
//              default:
//                intent = new Intent(view.getContext(), MinigameGuess.class);
//                break;
//
//            }
//            startActivity(intent);
//          } else {
//            Intent intent = new Intent(view.getContext(), MainMenu.class);
//            startActivity(intent);
//          }
        } else {
          Toast.makeText(getApplicationContext(), "Username or password is incorrect", Toast.LENGTH_SHORT).show();
        }
      }
    });


  }


  @Override
  public void onClick(View v) {
//        switch(v.getId()) {
//            case R.id.loginButton:
//                Intent intent = new Intent(this, GameManager.class);
//                startActivity(intent);
//
//                break;
//
//            case R.id.registerButton:
//
////                startActivity(new Intent());
//                break;
//        }

  }

  public static String getCurrentUser() {
    return currentUser;
  }

//    public void buttonOnClickGuess(View v) {
//        Button b = (Button) v;
//        Intent intent = new Intent(this, MainActivity.class);
//        startActivity(intent);
//    }


}
