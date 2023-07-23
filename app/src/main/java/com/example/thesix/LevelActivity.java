package com.example.thesix;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

    public static final String STR_ID = "str_id";
    private int category = 0;
    private SQLiteDatabase db;
    private Cursor cursor;
    private String table;
    private int defaultValue = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level);
        // тулбар
        Toolbar toolbar = findViewById(R.id.toolbar_level_activity);
        this.setSupportActionBar(toolbar);

        // стрелочка "назад" в тулбар
        ActionBar actionBar = this.getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

//        if(savedInstanceState != null) {
//            defaultValue = savedInstanceState.getInt("defVal");
//            System.out.println(defaultValue + "------------------------------------------");
//        }
//        else System.out.println("00000000000000000000000000000000000-------------000000000000000");

        //получение интента с выбранным вариантом
        category = this.getIntent().getIntExtra(STR_ID, defaultValue);

        ListView levelList = findViewById(R.id.level_list);
        SQLiteOpenHelper helper = new DBHelper(this);
        // вибараем из какой таблицы вибирать данные
        switch(category)
        {
            case MainActivity.HANDSTAND:
                table = "HANDSTANDS";
                this.setTitle(R.string.handstands);
                break;
            case MainActivity.PULL_UP:
                table = "PULL_UPS";
                this.setTitle(R.string.pull_ups);
                break;
            case MainActivity.LEG_LIFT:
                table = "LEG_LIFTS";
                this.setTitle(R.string.leg_lifts);
                break;
            case MainActivity.SQUAT:
                table = "SQUATS";
                this.setTitle(R.string.squats);
                break;
            case MainActivity.BRIDGE:
                table = "BRIDGES";
                this.setTitle(R.string.bridges);
                break;
            default:
                table = "PUSH_UPS";
                this.setTitle(R.string.push_ups);
        }
        try
        {
            db = helper.getReadableDatabase();
                cursor = db.query(table, new String[]{"_id, LEVELS"},
                        null, null, null, null, null);

            SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_1,
                    cursor, new String[]{"LEVELS"}, new int[]{android.R.id.text1}, 0);    // адаптер для listView
            levelList.setAdapter(adapter);
        }
        catch(SQLiteException e)
        {
            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
        //слушатель для ListView
        AdapterView.OnItemClickListener listener = new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long levelId)
            {
                Intent intent = new Intent(LevelActivity.this, DetailActivity.class);
                //выбаранный вариант в mainActivity и выбарнный вариант в этой activity
                int[] variantArray = new int[] {category, (int) levelId};
                intent.putExtra(DetailActivity.ID, variantArray);
                startActivity(intent);
            }
        };
        levelList.setOnItemClickListener(listener); // регистрируем слушателя
    }
    @Override
    public void onDestroy()
    {
        super.onDestroy();
        cursor.close();
        db.close();
    }
    @Override
    protected void onSaveInstanceState(Bundle savedInstanceState)
    {
        savedInstanceState.putInt("defVal", category);
        System.err.println("ВЫЗВАН МЕТОД onSaveInstanceState()");
        System.err.println(category + " ПЕРЕМЕННАЯ CATEGORY");
        super.onSaveInstanceState(savedInstanceState);
    }
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState)
    {
        super.onRestoreInstanceState(savedInstanceState);
        defaultValue = savedInstanceState.getInt("defVal");
        System.err.println(defaultValue + " defaultValue в методе onRestore///////");
    }
}