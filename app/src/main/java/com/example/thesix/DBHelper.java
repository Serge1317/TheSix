package com.example.thesix;

import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;
import android.content.Context;
import android.content.ContentValues;
import android.widget.Toast;

public class DBHelper extends SQLiteOpenHelper{
        private static final String DB_NAME = "the6.db";
        private static final int DB_VERSION = 1;
        public DBHelper(Context context){
            super(context, DB_NAME, null, DB_VERSION);
        }

    @Override
    public void onCreate(SQLiteDatabase db){
        this.update1(db, 0, DB_VERSION);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
           this.update1(db, oldVersion, newVersion);
    }
    public void insert(SQLiteDatabase db, String table, String levels, int imgId){
        ContentValues values = new ContentValues();
        //values.put("CURRENT_LEVEL", current_level);
        values.put("LEVELS", levels);
        values.put("IMG_ID", imgId);
        switch(table) {
            case "PUSH_UPS":
                db.insert("PUSH_UPS", null, values);
                break;
            case "PULL_UPS":
                db.insert("PULL_UPS", null, values);
                break;
            case "SQUATS":
                db.insert("SQUATS", null, values);
                break;
            case "LEG_LIFTS":
                db.insert("LEG_LIFTS", null, values);
                break;
            case "BRIDGES":
                db.insert("BRIDGES", null, values);
                break;
            case "HANDSTANDS":
                db.insert("HANDSTANDS", null, values);
                break;
        }
    }
    public void update1(SQLiteDatabase db, int oldVersion, int newVersion){
        if(oldVersion < 1){
            db.execSQL("CREATE TABLE PUSH_UPS(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "PUSH_UPS",  "Уровень 5", R.drawable.push_up5);
            this.insert(db, "PUSH_UPS", "Уровень 6", R.drawable.push_up6);
            this.insert(db, "PUSH_UPS", "Уровень 7", R.drawable.push_up7);
            this.insert(db, "PUSH_UPS", "Уровень 8", R.drawable.push_up8);
            this.insert(db, "PUSH_UPS", "Уровень 9", R.drawable.push_up9);
            this.insert(db, "PUSH_UPS", "Уровень 10", R.drawable.push_up10);

            db.execSQL("CREATE TABLE PULL_UPS(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "PULL_UPS", "Уровень 5", R.drawable.pull_up5);
            this.insert(db, "PULL_UPS", "Уровень 6", R.drawable.pull_up6);
            this.insert(db, "PULL_UPS", "Уровень 7", R.drawable.pull_up7);
            this.insert(db, "PULL_UPS", "Уровень 8", R.drawable.pull_up8);
            this.insert(db, "PULL_UPS", "Уровень 9", R.drawable.pull_up9);
            this.insert(db, "PULL_UPS", "Уровень 10", R.drawable.pull_up10);

            db.execSQL("CREATE TABLE SQUATS(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "SQUATS", "Уровень 5", R.drawable.squat5);
            this.insert(db, "SQUATS", "Уровень 6", R.drawable.squat6);
            this.insert(db, "SQUATS", "Уровень 7", R.drawable.squat7);
            this.insert(db, "SQUATS", "Уровень 8", R.drawable.squat8);
            this.insert(db, "SQUATS", "Уровень 9", R.drawable.squat9);
            this.insert(db, "SQUATS", "Уровень 10", R.drawable.squat10);

            db.execSQL("CREATE TABLE LEG_LIFTS(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "LEG_LIFTS", "Уровень 5", R.drawable.leg_lifts5);
            this.insert(db, "LEG_LIFTS", "Уровень 6", R.drawable.leg_lifts6);
            this.insert(db, "LEG_LIFTS", "Уровень 7", R.drawable.leg_lifts7);
            this.insert(db, "LEG_LIFTS", "Уровень 8", R.drawable.leg_lifts8);
            this.insert(db, "LEG_LIFTS", "Уровень 9", R.drawable.leg_lifts9);
            this.insert(db, "LEG_LIFTS", "Уровень 10", R.drawable.leg_lifts10);

            db.execSQL("CREATE TABLE BRIDGES(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "BRIDGES", "Уровень 1",  R.drawable.bridge1);
            this.insert(db, "BRIDGES", "Уровень 2", R.drawable.bridge2);
            this.insert(db, "BRIDGES", "Уровень 3", R.drawable.bridge3);
            this.insert(db, "BRIDGES", "Уровень 4", R.drawable.bridge4);
            this.insert(db, "BRIDGES", "Уровень 5", R.drawable.bridge5);
            this.insert(db, "BRIDGES", "Уровень 6", R.drawable.bridge6);
            this.insert(db, "BRIDGES", "Уровень 7", R.drawable.bridge7);
            this.insert(db, "BRIDGES", "Уровень 8", R.drawable.bridge8);
            this.insert(db, "BRIDGES", "Уровень 9", R.drawable.bridge9);
            this.insert(db, "BRIDGES", "Уровень 10", R.drawable.bridge10);

            db.execSQL("CREATE TABLE HANDSTANDS(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "CURRENT_LEVEL NUMERIC, LEVELS TEXT, IMG_ID INTEGER);");
            this.insert(db, "HANDSTANDS", "Уровень 1",  R.drawable.handstand1);
            this.insert(db, "HANDSTANDS", "Уровень 2", R.drawable.handstand2);
            this.insert(db, "HANDSTANDS", "Уровень 3", R.drawable.handstand3);
            this.insert(db, "HANDSTANDS", "Уровень 4", R.drawable.handstand4);
            this.insert(db, "HANDSTANDS", "Уровень 5", R.drawable.handstand5);
            this.insert(db, "HANDSTANDS", "Уровень 6", R.drawable.handstand6);
            this.insert(db, "HANDSTANDS", "Уровень 7", R.drawable.handstand7);
            this.insert(db, "HANDSTANDS", "Уровень 8", R.drawable.handstand8);
            this.insert(db, "HANDSTANDS", "Уровень 9", R.drawable.handstand9);
            this.insert(db, "HANDSTANDS", "Уровень 10", R.drawable.handstand10);
        }
    }
}
