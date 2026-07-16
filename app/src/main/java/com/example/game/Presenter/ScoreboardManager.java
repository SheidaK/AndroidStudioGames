package com.example.game.Presenter;


import com.example.game.Model.UserDatabase;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;

public class ScoreboardManager {
    private UserDatabase db;
    private SortedMap<String, Integer> scoresGuessNumber;
    private SortedMap<String, Integer> scoreTiles;
    private SortedMap<String, Integer> scoreMole;

    static ArrayList<String> scoreEntries = new ArrayList<String>() {
        {
            add("GuessNumberBestScore");
            add("TilesBestScore");
            add("MoleBestScore");
        }
    };

    public ScoreboardManager(UserDatabase db) {
        this.db = db;
    }

    private void update_score() {
        scoresGuessNumber = db.getDatebaseIntValuesAllRows("GuessNumberBestScore");
        scoreTiles = db.getDatebaseIntValuesAllRows("TilesBestScore");
        scoreMole = db.getDatebaseIntValuesAllRows("MoleBestScore");

    }

    public String[][] get_score(String entry, int numberToShow) {
        update_score();
        String[][] ret = new String[numberToShow][2];
        SortedMap<String, Integer> scores;

        switch (entry) {
            case "GuessNumberBestScore":
                scores = scoresGuessNumber;
                break;
            case "TilesBestScore":
                scores = scoreTiles;
                break;
            case "MoleBestScore":
                scores = scoreMole;
                break;
            default:
                throw new InvalidParameterException("Invalid Game Name");
        }

        Iterator it = scores.entrySet().iterator();
        int i = 0;

        while (it.hasNext() && i < numberToShow) {
            Map.Entry<String, Integer> row = (Map.Entry) it.next();
            ret[i][0] = row.getKey();
            ret[i][1] = row.getValue().toString();
            i++;
        }
        return ret;
    }

}
