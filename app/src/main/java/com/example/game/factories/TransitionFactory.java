package com.example.game.factories;

public class TransitionFactory {

  public Class createTransition(String transition) {
    switch (transition) {
      case "congrats":
        return Congrats.class;
      case "game over":
        return Congrats.class;
      default:
        // next level
        return Congrats.class;
    }
  }
}
