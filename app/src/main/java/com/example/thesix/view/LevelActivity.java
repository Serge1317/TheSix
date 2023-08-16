package com.example.thesix.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.thesix.presenter.DataAdapter;
import com.example.thesix.presenter.LevelPresenter;
import com.example.thesix.R;
import com.example.thesix.model.Repository;

public class LevelActivity extends AppCompatActivity implements ILevelView {

    public static final String CATEGORY_ID = "category_id";
    public static final String CURRENT_CATEGORY = "current_category";
    private int category = 0;
    private SQLiteDatabase db;
    private Cursor cursor;
    //private String table;
    private int defaultValue = 0;
    private ListView levelList;
    //private App app;
    private DataAdapter adapter;

    private LevelPresenter presenter = new LevelPresenter(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level);
        // тулбар
        Toolbar toolbar = findViewById(R.id.toolbar_level_activity);
        this.setSupportActionBar(toolbar);

        // стрелочка "назад" в тулбар
        ActionBar actionBar = this.getSupportActionBar();
        assert actionBar != null;
        actionBar.setDisplayHomeAsUpEnabled(true);

        levelList = findViewById(R.id.level_list);
//        app = App.getInstance();
//        db = app.getDb(0);
        presenter.onCreate();

        //получение интента с выбранным вариантом
        category = this.getIntent().getIntExtra(CATEGORY_ID, defaultValue);

        this.setViewTitle(category);

    }

    private void setViewTitle(int category) {
        switch (category) {
            case Repository.HANDSTAND:
                this.setTitle(R.string.handstands);
                break;
            case Repository.PULL_UP:
                this.setTitle(R.string.pull_ups);
                break;
            case Repository.LEG_LIFT:
                this.setTitle(R.string.leg_lifts);
                break;
            case Repository.SQUAT:
                this.setTitle(R.string.squats);
                break;
            case Repository.BRIDGE:
                this.setTitle(R.string.bridges);
                break;
            default:
                this.setTitle(R.string.push_ups);
        }
    }

    public void initLevelData(int category) {

        //            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_1,
        //                    cursor, new String[]{"LEVELS"}, new int[]{android.R.id.text1}, 0);    // адаптер для listView

        //            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, R.layout.list_item,
        //                    cursor, new String[]{"LEVELS", "CURRENT_LEVEL"}, new int[]{R.id.item_list_text, R.id.item_list_checkbox}, 0);    // адаптер для listView

        Cursor cursor = presenter.getCursor(category);
        adapter = new DataAdapter(this, this, R.layout.list_item,
                //category,
                //table,
                cursor, new String[]{"LEVELS", "CURRENT_LEVEL", "IMG_ID"}, new int[]{R.id.item_list_text,
                R.id.item_list_checkbox}, 0);    // адаптер для listView
//        adapter = new DataAdapter(this, this, R.layout.list_item,
//                //category,
//                //table,
//                cursor, new String[]{"_id, CURRENT_LEVEL, LEVELS, IMG_ID"}, new int[]{R.id.item_list_text,
//                R.id.item_list_checkbox}, 0);    // адаптер для listView

        levelList.setAdapter(adapter);

    }

    @Override
    public void setCurrentLevel(View view, int imageId) {
        if (((CheckBox) view).isChecked()) {
            //App.getInstance().updateCurrentLevel(table, imageId, true);
            presenter.updateLevel(category, imageId, true);

        } else {
            //App.getInstance().updateCurrentLevel(table, imageId, false);
            presenter.updateLevel(category, imageId, false);
        }
        this.initLevelData(category);
    }

    @SuppressLint("Range")
    @Override
    public void toDetailView(View view, int imageId) {
        //int imageId = cursor.getInt(cursor.getColumnIndex("IMG_ID"));
        //System.out.println(((TextView) view).getText() + " has clicked");
        Intent intent = new Intent(this, DetailActivity.class);
//                //выбранный вариант в mainActivity и выбранный вариант в этой activity
        int[] variantArray = new int[]{category, imageId};
//                System.out.println(Arrays.toString(variantArray) + " $$$$$$$$$");
        intent.putExtra(DetailActivity.DETAIL_ID, variantArray);
        this.startActivity(intent);
    }

    @Override
    public void onStart() {
        super.onStart();
        initLevelData(category);
    }

    @Override
    public void onStop(){
        super.onStop();
        presenter.onDestroy();
    }

//    @Override
//    public void onDestroy() {
//        super.onDestroy();
////        if (cursor != null)
////            cursor.close();
////        //db.close();
////        app.closeDb();
//
//
//    }


    @Override
    protected void onSaveInstanceState(Bundle savedInstanceState) {
        savedInstanceState.putInt(CURRENT_CATEGORY, category);
        super.onSaveInstanceState(savedInstanceState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        defaultValue = savedInstanceState.getInt(CURRENT_CATEGORY);
    }
}
