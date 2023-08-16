package com.example.thesix.presenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import com.example.thesix.view.ILevelView;

import com.example.thesix.model.Repository;

public class LevelPresenter implements PresenterInterface {

    private ILevelView levelView;
    //public App app;
    private Repository repo;
    private SQLiteDatabase db;
    //private int category = 0;
    private Cursor cursor;
    //private String table = "";

    public LevelPresenter(ILevelView levelView) {
        this.levelView = levelView;
        repo = Repository.get();
    }

    public Cursor getCursor(int category) {
        return repo.getCursor(category);
//        String table = repo.getTable(category);
//        try {
//        cursor = repo.db.query(table, new String[]{"_id, CURRENT_LEVEL, LEVELS, IMG_ID"},
//                null, null, null, null, null);
//        } catch (SQLiteException e) {
//            e.printStackTrace();
//        }
//        return cursor;
    }

//    private String getTable(int category) {
//        switch (category) {
//            case App.HANDSTAND:
//                table = "HANDSTANDS";
//                //this.setTitle(R.string.handstands);
//                break;
//            case App.PULL_UP:
//                table = "PULL_UPS";
//                //this.setTitle(R.string.pull_ups);
//                break;
//            case App.LEG_LIFT:
//                table = "LEG_LIFTS";
//                //this.setTitle(R.string.leg_lifts);
//                break;
//            case App.SQUAT:
//                table = "SQUATS";
//                //this.setTitle(R.string.squats);
//                break;
//            case App.BRIDGE:
//                table = "BRIDGES";
//                //this.setTitle(R.string.bridges);
//                break;
//            default:
//                table = "PUSH_UPS";
//                //this.setTitle(R.string.push_ups);
//        }
//        return table;
//    }

    public void updateLevel(int category, int imageId, boolean isChecked){
        String table = repo.getTable(category);
        repo.updateCurrentLevel(table, imageId, isChecked);
    }
    @Override
    public void onCreate() {
//        app = App.getInstance();
//        db = app.getDb(1); // to get db for writing/reading the data (flag == 1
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
        //repo.closeDb();
    }
}
