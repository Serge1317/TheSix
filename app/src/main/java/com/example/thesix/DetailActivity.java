package com.example.thesix;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.view.MenuItem;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.ActionBar;

import android.view.View;
import android.widget.CheckBox;
import android.content.ContentValues;

import java.util.Arrays;

public class DetailActivity extends AppCompatActivity {
    public static final String DETAIL_ID = "detail_id";
    private SQLiteDatabase db;
    private Cursor cursor;
    private int categoryId, imgId, dbImage, dbCurrentLevel;
    private String table;
    private CheckBox checkBox;
    private App app;
    private int[] variantArray;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        app = App.getInstance();
        //db = app.getDb(0);

        imageView = findViewById(R.id.imageView);
        checkBox = findViewById(R.id.checkBox);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_detail_activity);
        this.setSupportActionBar(toolbar);

        // стрелка назад в toolbar
        ActionBar actionBar = this.getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        // выбранный вариант
        variantArray = (int[]) this.getIntent().getExtras().get(DETAIL_ID);
        System.out.println(Arrays.toString(variantArray) + " ===== variantArray (DetailActivity"); // [5, 7] "стойка на руках и уровень - 7)
        categoryId = variantArray[0];
        imgId = variantArray[1];
        initData();
        setCheckBoxListener();

    }

    // получаем выбранную категорию упражнения, и уровень
    private void initData(){

        //SQLiteOpenHelper helper = new DBHelper(this);
        // из какой таблицы вибираем данные
        switch (categoryId) {
            case App.HANDSTAND:
                table = "HANDSTANDS";
                this.setTitle(R.string.handstands);
                break;
            case App.PULL_UP:
                table = "PULL_UPS";
                this.setTitle(R.string.pull_ups);
                break;
            case App.LEG_LIFT:
                table = "LEG_LIFTS";
                this.setTitle(R.string.leg_lifts);
                break;
            case App.SQUAT:
                table = "SQUATS";
                this.setTitle(R.string.squats);
                break;
            case App.BRIDGE:
                table = "BRIDGES";
                this.setTitle(R.string.bridges);
                break;
            default:
                table = "PUSH_UPS";
                this.setTitle(R.string.push_ups);
        }
        try {
            //db = new DBHelper(this).getReadableDatabase();
            System.out.println("category id id ++++++++++++++ " + categoryId); // 5
            System.out.println("table is +++++++++++++ " + table); // HANDSTANDS
            db = app.getDb(1);
            cursor = db.query(table, new String[]{"_id", "CURRENT_LEVEL", "LEVELS", "IMG_ID"},
                    "IMG_ID = ?", new String[]{Integer.toString(imgId)},
                    null, null, null, null);
            System.out.println("table and imagId: " + table + " " +  imgId);
            int cursorPosition = cursor.getPosition();
            System.out.println("cursorPosition " + cursorPosition);

            if (cursor.moveToFirst()) {
                dbImage = cursor.getInt(3); // т.к. _id == 0, current_level == 1 ....
                imageView.setImageResource(dbImage);
                System.out.println("image that was set to the view ->->->" + imageView);
                dbCurrentLevel = cursor.getInt(1);
                //checkBox = findViewById(R.id.checkBox);
                if (dbCurrentLevel == 1)
                    checkBox.setChecked(true);}
        } catch (SQLiteException e) {
        Toast toast = Toast.makeText(this, "бд недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
//
//        int id_image = cursor.getInt(3);
//        String level = cursor.getString(2);
//        System.out.println("id of the image from cursor ====== " + id_image + " levels =>" + level);

        int cp = cursor.getPosition();
        System.out.println("cursorPos = == " + cp);
    }

    // обрабатываем checkBox
    public void onCheckBox(View v) {
        //App.getInstance().updateCurrentLevel(table, imgId, checkBox);
    }
    private void setCheckBoxListener(){
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                app.updateCurrentLevel(table, dbImage, isChecked);
            }
        });
    }

@Override public void onDestroy(){
        super.onDestroy();
        cursor.close();
        app.closeDb();
}
    // делаем поведение кнопки в actionBar как кнопки "назад"
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                this.finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}