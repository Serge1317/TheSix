package com.example.thesix.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.widget.Toast;

import com.example.thesix.R;

public class Repository {

    public static final int PUSH_UP = 0;
    public static final int PULL_UP = 1;
    public static final int LEG_LIFT = 2;
    public static final int SQUAT = 3;
    public static final int BRIDGE = 4;
    public static final int HANDSTAND = 5;

    private static Repository INSTANCE = null;
    private Context context = null;
    public SQLiteDatabase db;

    private Repository(Context context) {
        this.context = context;
        db = getDb();
    }

    public void closeDb() {
        db.close();
    }

    //    /**
//     * @param flag 0 == to read data, 1 == to write data
//     * @return
//     */
    public SQLiteDatabase getDb() {
        SQLiteDatabase database = null;
        try {
//            if (flag == 0)
//                db = new DBHelper(this).getReadableDatabase();
//            else
            database = new DBHelper(context).getWritableDatabase();

        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return database;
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
            if (!db.isOpen())
                db = getDb();
            // удаляем значение 1 (пишем туда false т.е 0) в столбце " CURRENT_LEVEL" в строке где есть единица (1)
            db.update(table, contentValuesDelete, "CURRENT_LEVEL = ?", new String[]{Integer.toString(1)});
            // пишем новое значение в "current_level" в строке которя соответствует текущей картинке
            db.update(table, contentValuesInsert, "IMG_ID = ?", new String[]{Integer.toString(imageId)});
            db.close();
            Toast.makeText(context, context.getResources().getString(R.string.saved), Toast.LENGTH_SHORT).show();
            // app.closeDb();
        } catch (SQLiteException e) {
            Toast.makeText(context, "БД недоступна", Toast.LENGTH_SHORT).show();
        }
    }
    public Cursor getCursor(int category) {
        String table = getTable(category);
        Cursor cursor = null;
        try {
            if(!db.isOpen())
                db = getDb();
            cursor = db.query(table, new String[]{"_id, CURRENT_LEVEL, LEVELS, IMG_ID"},
                    null, null, null, null, null);

        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return cursor;
    }

    public String getCurrentLevel(int category) {
        String table = getTable(category);
//        switch (category) {
//            case HANDSTAND:
//                table = "HANDSTANDS";
//                break;
//            case PULL_UP:
//                table = "PULL_UPS";
//                break;
//            case LEG_LIFT:
//                table = "LEG_LIFTS";;
//                break;
//            case SQUAT:
//                table = "SQUATS";
//                break;
//            case BRIDGE:
//                table = "BRIDGES";
//                break;
//            default:
//                table = "PUSH_UPS";
//        }
        String currentLevel = "";
        try {
            if (!db.isOpen())
                db = getDb();
            Cursor cursor = db.query(table, new String[]{"CURRENT_LEVEL", "LEVELS"}, "CURRENT_LEVEL = ?",
                    new String[]{Integer.toString(1)}, null, null, null);
            if (cursor.moveToLast())
                currentLevel = cursor.getString(1);
            cursor.close();
        } catch (SQLiteException e) {
            Toast toast = Toast.makeText(context, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
        return currentLevel;
    }
//    private void setData(int categoryId, int imgId) {
//        try {
//            String table = getTable(categoryId);
//            System.out.println("the imgId!!!!!!!! " + imgId);
//            if(!db.isOpen())
//            db = getDb();
//            Cursor cursor = db.query(table, new String[]{"_id", "CURRENT_LEVEL", "LEVELS", "IMG_ID"},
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
//                detailView.setImage(dbImage);
//                System.out.println("dbImage -> " + dbImage);
//                //detailView.setImage(imgId);
//                //System.out.println("image that was set to the view ->->->" + imageView);
//                int dbCurrentLevel = cursor.getInt(1);
//                //checkBox = findViewById(R.id.checkBox);
//                if (dbCurrentLevel == 1)
//                    //checkBox.setChecked(true);}
//                    detailView.setCurrent(true);
//            }
//            cursor.close();
//
//        } catch (SQLiteException e) {
//            e.printStackTrace();
//        }
//    }
    public boolean isCurrent(int category, int imgId){
        try{
        String table = getTable(category);
        if(!db.isOpen())
            db = getDb();
        Cursor cursor = db.query(table, new String[]{"_id", "CURRENT_LEVEL", "IMG_ID"},
                "IMG_ID = ?", new String[]{Integer.toString(imgId)},
                null, null, null, null);
        //System.out.println("table and imgId: " + table + " " +  imgId);
        int cursorPosition = cursor.getPosition();
        System.out.println("cursorPosition " + cursorPosition);

        if (cursor.moveToFirst()) {
            System.out.println("cursor moved to the first row");
            //int dbImage = cursor.getInt(3); // т.к. _id == 0, current_level == 1 ....
            //imageView.setImageResource(dbImage);
            //detailView.setImage(dbImage);
            //System.out.println("dbImage -> " + dbImage);
            //detailView.setImage(imgId);
            //System.out.println("image that was set to the view ->->->" + imageView);
            int dbCurrentLevel = cursor.getInt(1);
            //checkBox = findViewById(R.id.checkBox);
            if (dbCurrentLevel == 1)
                //checkBox.setChecked(true);}
                return true;
        }
        cursor.close();

    } catch (SQLiteException e) {
        e.printStackTrace();
    }
        return false;
    }

    public String getTable(int category) {
        String table = "";
        switch (category) {
            case HANDSTAND:
                table = "HANDSTANDS";
                break;
            case PULL_UP:
                table = "PULL_UPS";
                break;
            case LEG_LIFT:
                table = "LEG_LIFTS";
                break;
            case SQUAT:
                table = "SQUATS";
                break;
            case BRIDGE:
                table = "BRIDGES";
                break;
            default:
                table = "PUSH_UPS";
        }
        return table;
    }


    public static void init(Context context) {
        if (INSTANCE == null) {
            INSTANCE = new Repository(context);
        }
    }

    public static Repository get() {
        return INSTANCE;
    }
}
