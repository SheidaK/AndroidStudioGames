package com.example.game;

import android.app.Application;

import com.yariksoffice.lingver.Lingver;

public class LanguageInitializer extends Application {
  @Override
  public void onCreate() {
    super.onCreate();
    Lingver.init(this, "en");
  }
}
