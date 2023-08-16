package com.example.thesix.presenter;

import android.database.sqlite.SQLiteDatabase;

import com.example.thesix.view.IMainView;
import com.example.thesix.model.Repository;

public class MainPresenter implements PresenterInterface{

    public IMainView mainView;
    public Repository repo;
    private SQLiteDatabase db;
    public MainPresenter(IMainView mainView){
        this.mainView = mainView;
        this.repo = Repository.get();
        //this.db = app.getDb(0); // to get db for reading the data (flag == 0)
    }


    @Override
    public void onCreate() {
        //repo.getDb();
    }

    @Override
    public void onStart() {

    }

    @Override
    public void onDestroy() {
       repo.closeDb();
    }

    @Override
    public void onStop() {

    }
}
