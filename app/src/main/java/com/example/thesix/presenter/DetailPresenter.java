package com.example.thesix.presenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import com.example.thesix.App;
import com.example.thesix.model.Repository;
import com.example.thesix.view.IDetailView;


public class DetailPresenter implements PresenterInterface {

    private IDetailView detailView;
    private Repository repo;
    private SQLiteDatabase db;
    private String table = "HANDSTANDS";
    private Cursor cursor;

    public DetailPresenter(IDetailView detailView) {
        this.detailView = detailView;
    }

    public void updateLevel(int category, int dbImage, boolean isChecked) {
        table = repo.getTable(category);
        repo.updateCurrentLevel(table, dbImage, isChecked);
    }

        public void setData(int categoryId, int imgId) {
            detailView.setImage(imgId);
            boolean isCurrent = repo.isCurrent(categoryId, imgId);
            detailView.setCurrent(isCurrent);
        }
    @Override
    public void onCreate() {
        repo = Repository.get();
        db = repo.getDb();


    }

    @Override
    public void onStart() {

    }

    @Override
    public void onDestroy() {

    }

    @Override
    public void onStop() {
        if (cursor != null)
            cursor.close();
        db.close();
    }
}
