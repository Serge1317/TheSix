package com.example.thesix.presenter;

import android.database.sqlite.SQLiteDatabase;

import com.example.thesix.view.IMainView;
import com.example.thesix.model.Repository;

public class MainPresenter implements PresenterInterface{

    public IMainView mainView;
    public Repository repo;
    public MainPresenter(IMainView mainView){
        this.mainView = mainView;
        this.repo = Repository.get();
    }


    @Override
    public void onCreate() {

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
