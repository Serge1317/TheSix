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
    private int defaultValue = 0;
    private ListView levelList;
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

        Cursor cursor = presenter.getCursor(category);
        adapter = new DataAdapter(this, this, R.layout.list_item,
                cursor, new String[]{"LEVELS", "CURRENT_LEVEL", "IMG_ID"}, new int[]{R.id.item_list_text,
                R.id.item_list_checkbox}, 0);    // адаптер для listView

        levelList.setAdapter(adapter);

    }

    @Override
    public void setCurrentLevel(View view, int imageId) {
        if (((CheckBox) view).isChecked()) {
            presenter.updateLevel(category, imageId, true);

        } else {
            presenter.updateLevel(category, imageId, false);
        }
        this.initLevelData(category);
    }

    @SuppressLint("Range")
    @Override
    public void toDetailView(View view, int imageId) {
        Intent intent = new Intent(this, DetailActivity.class);
//                //выбранный вариант в mainActivity и выбранный вариант в этой activity
        int[] variantArray = new int[]{category, imageId};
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
