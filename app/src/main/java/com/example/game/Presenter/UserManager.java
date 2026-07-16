package com.example.game.Presenter;

import android.content.Context;

import com.example.game.Model.UserDatabase;
import com.example.game.Register;

public class UserManager {

    private UserDatabase db;
    private String currentUser;

    public UserManager(Context context) {
        db = new UserDatabase(context);
        currentUser = Register.getCurrentUser();
    }

    public int getCurrentGame() {
        return db.getDatebaseIntValue(currentUser, "CurrentGame");
    }

    public int getCurrentDifficulty() {
        return db.getDatebaseIntValue(currentUser, "CurrentDifficulty");
    }

    public int getCurrentAppearance() {
        return db.getDatebaseIntValue(currentUser, "CurrentAppearance");
    }

    public String getCurrentLanguage() {
        return db.getDatebaseStrValue(currentUser, "CurrentLanguage");
    }

    public void saveCustomization(int appearance, int difficulty, String language) {
        db.update(currentUser, "CurrentAppearance", appearance);
        db.update(currentUser, "CurrentDifficulty", difficulty);
        db.update(currentUser, "CurrentLanguage", language);
    }

    public void saveCurrentGame(int currentGame) {
        db.update(currentUser, "currentGame", currentGame);
    }


    public void saveBestScores(String gameName, int score) {
        String dataBaseColumn = gameName + "BestScore";
        int prevBestScore = db.getDatebaseIntValue(currentUser, dataBaseColumn);
        if (score < prevBestScore) {
            db.update(currentUser, dataBaseColumn, score);
        }
    }

    // check if username exists;
    public boolean checkUsername(String username) {
        return db.checkExistance(new String[]{"username"}, new String[]{username});
    }

    // check the username and password;
    public boolean userPassword(String username, String password) {
        return db.checkExistance(new String[]{"username", "password"}, new String[]{username, password});
    }


    public boolean insert(String username, String password) {
        Boolean ret = db.insert(new String[]{"username", "password"}, new String[]{username, password});
        if (!ret) {
            return false;
        }
        db.update(username, "CurrentGame", 0);
        db.update(username, "CurrentAppearance", 0);
        db.update(username, "CurrentDifficulty", 0);
        db.update(username, "CurrentLanguage", "en");
        return true;

    }

    public void updateCurrentUser(String userName) {
        currentUser = userName;
    }
}
