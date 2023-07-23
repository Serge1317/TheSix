package com.example.thesix;

import androidx.appcompat.app.AppCompatActivity;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.ActionBar;
import android.view.View;
import android.widget.CheckBox;
import android.content.ContentValues;

public class DetailActivity extends AppCompatActivity
{
    public static final String ID = "id";
    private SQLiteDatabase db;
    private Cursor cursor;
    private int categoryId, imgId, dbImage, dbCurrentLevel;
    private String table;
    private CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_detail_activity);
        this.setSupportActionBar(toolbar);
        // стрелка назад в toolbar
        ActionBar actionBar = this.getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        // выбранный вариант
        int[] variantArray = (int[]) this.getIntent().getExtras().get(ID);
        // получаем выбарнную категорию упражнения, и уровень
        categoryId = variantArray[0];
        imgId = variantArray[1];
        ImageView imageView = findViewById(R.id.imageView);

        SQLiteOpenHelper helper = new DBHelper(this);
        // из какой табилцы вибираем данные
        switch(categoryId)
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
                cursor = db.query(table, new String[]{"_id", "CURRENT_LEVEL", "LEVELS", "IMG_ID"},
                            "_id = ?", new String[]{Integer.toString(imgId)},
                            null, null, null, null);
                if(cursor.moveToFirst())
                    {
                        dbImage = cursor.getInt(3); // т.к. _id == 0, current_level == 1 ....
                        imageView.setImageResource(dbImage);
                        dbCurrentLevel = cursor.getInt(1);
                        checkBox = findViewById(R.id.checkBox);
                        if(dbCurrentLevel == 1)
                            checkBox.setChecked(true);
                    }
            }
        catch(SQLiteException e)
            {
                Toast toast = Toast.makeText(this, "бд недоступна", Toast.LENGTH_SHORT);
                toast.show();
            }
    }
    // обрабатываем checkBox
    public void onCheckBox(View v)
    {
        checkBox = this.findViewById(R.id.checkBox);
        ContentValues contentValuesInsert = new ContentValues();
        ContentValues contentValuesDelete = new ContentValues();
        // в столбец "current_level", ложим значение 1 или 0 (true или false);
        contentValuesInsert.put("CURRENT_LEVEL", checkBox.isChecked());
        contentValuesDelete.put("CURRENT_LEVEL", false);
        DBHelper helper = new DBHelper(this);
        try
        {
            db = helper.getWritableDatabase();
            // удаляем значение 1 (пишем туда false т.е 0) в столбце " CURRENT_LEVEL" в строке где есть единица (1)
            db.update(table, contentValuesDelete, "CURRENT_LEVEL = ?", new String[]{Integer.toString(1)});
            // пишем новое значение в "current_level" в строке которя соответсвует текущей картинке
            db.update(table, contentValuesInsert, "_id = ?", new String[]{Integer.toString(imgId)});
            db.close();
        }
        catch(SQLiteException e)
        {
            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
    }
    // делаем поведение кнопки в actionBar как кнопки "назад"
    @Override
    public boolean  onOptionsItemSelected(MenuItem item)
    {
        switch(item.getItemId())
        {
            case android.R.id.home:
                this.finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}