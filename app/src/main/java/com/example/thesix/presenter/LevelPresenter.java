package com.example.thesix.presenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import com.example.thesix.view.ILevelView;

import com.example.thesix.model.Repository;

public class LevelPresenter implements PresenterInterface {

    private ILevelView levelView;
    private Repository repo;
    private Cursor cursor;

    public LevelPresenter(ILevelView levelView) {
        this.levelView = levelView;
        repo = Repository.get();
    }

    public Cursor getCursor(int category) {
        return repo.getCursor(category);
    }


    public void updateLevel(int category, int imageId, boolean isChecked){
        String table = repo.getTable(category);
        repo.updateCurrentLevel(table, imageId, isChecked);
    }
    @Override
    public void onCreate() {
    }

    @Override
    public void onStart() {

    }
    @Override
    public void onDestroy(){

    }

    @Override
    public void onStop() {
        if (cursor != null)
            cursor.close();
    }
}
