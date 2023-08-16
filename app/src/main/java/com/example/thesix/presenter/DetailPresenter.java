package com.example.thesix.presenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

import com.example.thesix.App;
import com.example.thesix.model.Repository;
import com.example.thesix.view.IDetailView;


public class DetailPresenter implements PresenterInterface {

    private IDetailView detailView;
//    public App app;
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

//    public void setData(int categoryId, int imgId) {
//        try {
//            table = repo.getTable(categoryId);
//            System.out.println("the imgId!!!!!!!! " + imgId);
//            db = repo.getDb();
//            cursor = db.query(table, new String[]{"_id", "CURRENT_LEVEL", "LEVELS", "IMG_ID"},
//                    "IMG_ID = ?", new String[]{Integer.toString(imgId)},
//                    null, null, null, null);
//            System.out.println("table and imgId: " + table + " " +  imgId);
//            int cursorPosition = cursor.getPosition();
//            System.out.println("cursorPosition " + cursorPosition);
//
//            if (cursor.moveToFirst()) {
//                System.out.println("cursor moved to the first row");
//                int dbImage = cursor.getInt(3); // т.к. _id == 0, current_level == 1 ....
//                //imageView.setImageResource(dbImage);
//               detailView.setImage(dbImage);
//                System.out.println("dbImage -> " + dbImage);
//                //detailView.setImage(imgId);
//                //System.out.println("image that was set to the view ->->->" + imageView);
////                int dbCurrentLevel = cursor.getInt(1);
////                //checkBox = findViewById(R.id.checkBox);
////                if (dbCurrentLevel == 1)
////                    //checkBox.setChecked(true);}
////                    detailView.setCurrent(true);
//            }
//
//        } catch (SQLiteException e) {
//            e.printStackTrace();
//        }
//    }

        public void setData(int categoryId, int imgId) {
            detailView.setImage(imgId);
            boolean isCurrent = repo.isCurrent(categoryId, imgId);
            detailView.setCurrent(isCurrent);
        }
    @Override
    public void onCreate() {
//        app = App.getInstance();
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
