package com.example.thesix;

/**
 * The very first app, july 2022
 * @author Kuznetsov Serega
 */

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    public static final int PUSH_UP = 0;
    public static final int PULL_UP = 1;
    public static final int LEG_LIFT = 2;
    public static final int SQUAT = 3;
    public static final int BRIDGE = 4;
    public static final int HANDSTAND = 5;
    private SQLiteDatabase db;
    private Cursor cursor;
    private TextView pushUpText, pullUpText, legLiftText, squatText, bridgeText, handstandText;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // панель инструментов
        Toolbar toolbar = findViewById(R.id.toolbar_main_vertical);
        this.setSupportActionBar(toolbar);
        this.setLevels();
    }
    public void onPushUpClick(View view)
    {
        this.sendIntent(PUSH_UP);
    }
    public void onPullUpClick(View view)
    {
        this.sendIntent(PULL_UP);
    }
    public void onLegLiftClick(View view)
    {
        this.sendIntent(LEG_LIFT);
    }
    public void onSquatClick(View view)
    {
        this.sendIntent(SQUAT);
    }
    public void onBridgeClick(View view)
    {
        this.sendIntent(BRIDGE);
    }
    public void onHandstandClick(View view)
    {
        this.sendIntent(HANDSTAND);
    }

    private void sendIntent(int category)
    {
        Intent intent = new Intent(this, LevelActivity.class);
        intent.putExtra(LevelActivity.STR_ID, category);
        this.startActivity(intent);
    }
    private void setLevels()
    {
         pushUpText = findViewById(R.id.push_ups_current_level);
         pullUpText = findViewById(R.id.pull_ups_current_level);
         legLiftText = findViewById(R.id.leg_lifts_current_level);
         squatText = findViewById(R.id.squats_current_level);
         bridgeText = findViewById(R.id.bridge_current_level);
         handstandText = findViewById(R.id.handstands_current_level);

        DBHelper helper = new DBHelper(this);
        db = helper.getReadableDatabase();

        this.fillTheForm("PUSH_UPS", pushUpText);
        this.fillTheForm("PULL_UPS", pullUpText);
        this.fillTheForm("LEG_LIFTS", legLiftText);
        this.fillTheForm("SQUATS", squatText);
        this.fillTheForm("BRIDGES", bridgeText);
        this.fillTheForm("HANDSTANDS", handstandText);

        cursor.close();
        db.close();
    }
    private void fillTheForm(String table, TextView textView)
    {
        try
        {
             cursor = db.query(table, new String[]{"CURRENT_LEVEL", "LEVELS"}, "CURRENT_LEVEL = ?",
                    new String[]{Integer.toString(1)}, null, null, null );
            if(cursor.moveToLast())
            {
                String text = cursor.getString(1);
                textView.setText(text);
            }
        }
        catch(SQLiteException e)
        {
            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
    }
}