package com.example.thesix;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.widget.CheckBox;
import android.widget.Toast;

public class App extends Application {
    public static final int PUSH_UP = 0;
    public static final int PULL_UP = 1;
    public static final int LEG_LIFT = 2;
    public static final int SQUAT = 3;
    public static final int BRIDGE = 4;
    public static final int HANDSTAND = 5;

    public static App instance = null;
    private SQLiteDatabase db;

    @Override
    public void onCreate() {
        super.onCreate();
        getDb(0);
        instance = this;

    }

    public void closeDb() {
        db.close();
    }

    /**
     * @param flag 0 == to read data, 1 == to write data
     * @return
     */
    public SQLiteDatabase getDb(int flag) {
        try {
            if (flag == 0)
                db = new DBHelper(this).getReadableDatabase();
            else
                db = new DBHelper(this).getWritableDatabase();

        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return db;
    }

    public void updateCurrentLevel(String table, int imageId, CheckBox checkBox) {
        //checkBox = this.findViewById(R.id.checkBox);
        ContentValues contentValuesInsert = new ContentValues();
        ContentValues contentValuesDelete = new ContentValues();
        // в столбец "current_level", ложим значение 1 или 0 (true или false);
        contentValuesInsert.put("CURRENT_LEVEL", checkBox.isChecked());
        contentValuesDelete.put("CURRENT_LEVEL", false);
        //DBHelper helper = new DBHelper(this);
        try {
            //db = helper.getWritableDatabase();
            db = getDb(1); // flag 1 == getWritableDatabase
            // удаляем значение 1 (пишем туда false т.е 0) в столбце " CURRENT_LEVEL" в строке где есть единица (1)
            db.update(table, contentValuesDelete, "CURRENT_LEVEL = ?", new String[]{Integer.toString(1)});
            // пишем новое значение в "current_level" в строке которя соответсвует текущей картинке
            db.update(table, contentValuesInsert, "IMG_ID = ?", new String[]{Integer.toString(imageId)});
            db.close();
            Toast.makeText(this, this.getResources().getString(R.string.saved), Toast.LENGTH_SHORT).show();
            //app.closeDb();
        } catch (SQLiteException e) {
            Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT).show();
        }
    }

    public void updateCurrentLevel(String table, int imageId, boolean isChecked) {
        //checkBox = this.findViewById(R.id.checkBox);
        ContentValues contentValuesInsert = new ContentValues();
        ContentValues contentValuesDelete = new ContentValues();
        // в столбец "current_level", ложим значение 1 или 0 (true или false);
        contentValuesInsert.put("CURRENT_LEVEL", isChecked);
        contentValuesDelete.put("CURRENT_LEVEL", false);
        //DBHelper helper = new DBHelper(this);
        try {
            //db = helper.getWritableDatabase();
            db = getDb(1); // flag 1 == getWritableDatabase
            // удаляем значение 1 (пишем туда false т.е 0) в столбце " CURRENT_LEVEL" в строке где есть единица (1)
            db.update(table, contentValuesDelete, "CURRENT_LEVEL = ?", new String[]{Integer.toString(1)});
            // пишем новое значение в "current_level" в строке которя соответсвует текущей картинке
            db.update(table, contentValuesInsert, "IMG_ID = ?", new String[]{Integer.toString(imageId)});
            db.close();
            Toast.makeText(this, this.getResources().getString(R.string.saved), Toast.LENGTH_SHORT).show();
            // app.closeDb();
        } catch (SQLiteException e) {
            Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT).show();
        }
    }

    public static App getInstance() {
        return instance;
    }


}
