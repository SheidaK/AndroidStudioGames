package com.example.game.tools;

import android.content.Context;

import com.example.game.Presenter.UserManager;

public class UIColors {
  private final Context context;

  public UIColors(Context context) {
    this.context = context;
  }

  /*
  Return the light or dark version of image resource <name>
   */
  public int getImage(String name) {
    UserManager userManager = new UserManager(context);
    int appearance = userManager.getCurrentAppearance();
    if (appearance == 0) {
      return context.getResources().getIdentifier("l_" + name, "drawable", context.getPackageName());
    } else {
      return context.getResources().getIdentifier("d_" + name, "drawable", context.getPackageName());
    }
  }
}