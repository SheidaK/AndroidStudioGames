package com.example.game.factories;

import com.example.game.mole.MoleUnit;
import com.example.game.mole.MoleUnitLevel1;
import com.example.game.mole.MoleUnitLevel2;
import com.example.game.mole.MoleUnitLevel3;
import com.example.game.mole.MoleUnitLevel4;
import com.example.game.mole.MoleUnitLevel5;

import java.util.ArrayList;

public class MoleFactory {
    /**
     * Create different kinds of moles to the corresponding level and return the list of moles
     * @param level : level of the mole game that the user selected
     */
    public ArrayList<MoleUnit> createMoles(int level){
        ArrayList<MoleUnit> options = new ArrayList<>();
        options.add(new MoleUnitLevel1());
        options.add(new MoleUnitLevel2());
        options.add(new MoleUnitLevel3());
        options.add(new MoleUnitLevel4());
        options.add(new MoleUnitLevel5());
        ArrayList<MoleUnit> moles = new ArrayList<>(options.subList(0, level));
        return moles;
    }
}
