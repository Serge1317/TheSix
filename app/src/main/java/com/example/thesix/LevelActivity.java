package com.example.thesix;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;

import android.widget.ListView;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteException;
import android.widget.Toast;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.widget.SimpleCursorAdapter;
import android.widget.AdapterView;

public class LevelActivity extends AppCompatActivity {

    public static final String LEVEL_ID = "level_id";
    private int category = 0;
    private SQLiteDatabase db;
    private Cursor cursor;
    private String table;
    private int defaultValue = 0;
    private ListView levelList;
    private App app;
    private DataAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level);
        // тулбар
        Toolbar toolbar = findViewById(R.id.toolbar_level_activity);
        this.setSupportActionBar(toolbar);

        // стрелочка "назад" в тулбар
        ActionBar actionBar = this.getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        app = App.getInstance();
        db = app.getDb(0);

        //получение интента с выбранным вариантом
        category = this.getIntent().getIntExtra(LEVEL_ID, defaultValue);

//        levelList = findViewById(R.id.level_list);
//        //SQLiteOpenHelper helper = new DBHelper(this);
//        // вибараем из какой таблицы вибирать данные
//        switch (category) {
//            case App.HANDSTAND:
//                table = "HANDSTANDS";
//                this.setTitle(R.string.handstands);
//                break;
//            case App.PULL_UP:
//                table = "PULL_UPS";
//                this.setTitle(R.string.pull_ups);
//                break;
//            case App.LEG_LIFT:
//                table = "LEG_LIFTS";
//                this.setTitle(R.string.leg_lifts);
//                break;
//            case App.SQUAT:
//                table = "SQUATS";
//                this.setTitle(R.string.squats);
//                break;
//            case App.BRIDGE:
//                table = "BRIDGES";
//                this.setTitle(R.string.bridges);
//                break;
//            default:
//                table = "PUSH_UPS";
//                this.setTitle(R.string.push_ups);
//        }
//        try {
//            //db = helper.getReadableDatabase();
//            cursor = db.query(table, new String[]{"_id, CURRENT_LEVEL, LEVELS, IMG_ID"},
//                    null, null, null, null, null);
//
////            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_1,
////                    cursor, new String[]{"LEVELS"}, new int[]{android.R.id.text1}, 0);    // адаптер для listView
//
////            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, R.layout.list_item,
////                    cursor, new String[]{"LEVELS", "CURRENT_LEVEL"}, new int[]{R.id.item_list_text, R.id.item_list_checkbox}, 0);    // адаптер для listView
//
//            adapter = new DataAdapter(this, R.layout.list_item, category,
//                    table, cursor, new String[]{"LEVELS", "CURRENT_LEVEL", "IMG_ID"}, new int[]{R.id.item_list_text,
//                    R.id.item_list_checkbox}, 0);    // адаптер для listView
//
//
//            levelList.setAdapter(adapter);
////            levelList.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
////            levelList.setItemChecked(2, true);
//        } catch (SQLiteException e) {
//            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
//            toast.show();
//        }
//        //слушатель для ListView
//        AdapterView.OnItemClickListener listener = new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int position, long levelId) {
//
//                Intent intent = new Intent(LevelActivity.this, DetailActivity.class);
//                //выбаранный вариант в mainActivity и выбранный вариант в этой activity
//                int[] variantArray = new int[]{category, (int) levelId};
//                intent.putExtra(DetailActivity.DETAIL_ID, variantArray);
//                startActivity(intent);
//            }
//        };
//
//        //levelList.setAdapter(adapter);
//        //levelList.setOnItemClickListener(listener); // регистрируем слушателя
    }

    public void initData() {
        levelList = findViewById(R.id.level_list);
        //SQLiteOpenHelper helper = new DBHelper(this);
        // вибараем из какой таблицы вибирать данные
        switch (category) {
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
            //db = helper.getReadableDatabase();
            cursor = db.query(table, new String[]{"_id, CURRENT_LEVEL, LEVELS, IMG_ID"},
                    null, null, null, null, null);

//            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_1,
//                    cursor, new String[]{"LEVELS"}, new int[]{android.R.id.text1}, 0);    // адаптер для listView

//            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, R.layout.list_item,
//                    cursor, new String[]{"LEVELS", "CURRENT_LEVEL"}, new int[]{R.id.item_list_text, R.id.item_list_checkbox}, 0);    // адаптер для listView

            adapter = new DataAdapter(this, R.layout.list_item, category,
                    table, cursor, new String[]{"LEVELS", "CURRENT_LEVEL", "IMG_ID"}, new int[]{R.id.item_list_text,
                    R.id.item_list_checkbox}, 0);    // адаптер для listView


            levelList.setAdapter(adapter);

//            levelList.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
//            levelList.setItemChecked(2, true);
        } catch (SQLiteException e) {
            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }

    }

    @Override
    public void onStart() {
        super.onStart();
        initData();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        if (cursor != null)
            cursor.close();
        //db.close();
        app.closeDb();

    }

    @Override
    protected void onSaveInstanceState(Bundle savedInstanceState) {
        savedInstanceState.putInt("defVal", category);
        super.onSaveInstanceState(savedInstanceState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        defaultValue = savedInstanceState.getInt("defVal");
    }
}