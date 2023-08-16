package com.example.thesix;

import android.app.Application;

import com.example.thesix.model.Repository;

public class App extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        Repository.init(this);
    }
}
