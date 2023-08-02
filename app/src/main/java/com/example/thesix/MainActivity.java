package com.example.thesix;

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

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private SQLiteDatabase db;
    private Cursor cursor;
    private TextView pushUpText, pullUpText, legLiftText, squatText, bridgeText, handstandText;
    private ArrayList<TextView> textViews;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar_main_vertical);
        this.setSupportActionBar(toolbar);

        db = App.getInstance().getDb(0);
        this.initFields();
        setData();


    }
    public void onPushUpClick(View view)
    {
        this.sendIntent(App.PUSH_UP);
    }
    public void onPullUpClick(View view)
    {
        this.sendIntent(App.PULL_UP);
    }
    public void onLegLiftClick(View view)
    {
        this.sendIntent(App.LEG_LIFT);
    }
    public void onSquatClick(View view)
    {
        this.sendIntent(App.SQUAT);
    }
    public void onBridgeClick(View view)
    {
        this.sendIntent(App.BRIDGE);
    }
    public void onHandstandClick(View view)
    {
        this.sendIntent(App.HANDSTAND);
    }

    private void sendIntent(int category)
    {
        Intent intent = new Intent(this, LevelActivity.class);
        intent.putExtra(LevelActivity.LEVEL_ID, category);
        this.startActivity(intent);
    }
    private void initFields()
    {
         pushUpText = findViewById(R.id.push_ups_current_level);
         pullUpText = findViewById(R.id.pull_ups_current_level);
         legLiftText = findViewById(R.id.leg_lifts_current_level);
         squatText = findViewById(R.id.squats_current_level);
         bridgeText = findViewById(R.id.bridge_current_level);
         handstandText = findViewById(R.id.handstands_current_level);
         textViews = new ArrayList<>(6);
         textViews.add(0, pushUpText);
         textViews.add(1,pullUpText);
         textViews.add(2,legLiftText);
         textViews.add(3,squatText);
         textViews.add(4, bridgeText);
         textViews.add(5, handstandText);

//        DBHelper helper = new DBHelper(this);
//        db = helper.getReadableDatabase();

//        this.fillTheForm("PUSH_UPS", pushUpText);
//        this.fillTheForm("PULL_UPS", pullUpText);
//        this.fillTheForm("LEG_LIFTS", legLiftText);
//        this.fillTheForm("SQUATS", squatText);
//        this.fillTheForm("BRIDGES", bridgeText);
//        this.fillTheForm("HANDSTANDS", handstandText);

//        cursor.close();
//        //db.close();
    }
    private void setData(){
        for(int category = 0; category < 6; category++){
            String currentLevel = getCurrentLevel(category);
            textViews.get(category).setText(currentLevel);
        }


    }
    private String getCurrentLevel(int category){
        String table = "";
        switch (category) {
            case App.HANDSTAND:
                table = "HANDSTANDS";
                break;
            case App.PULL_UP:
                table = "PULL_UPS";
                break;
            case App.LEG_LIFT:
                table = "LEG_LIFTS";;
                break;
            case App.SQUAT:
                table = "SQUATS";
                break;
            case App.BRIDGE:
                table = "BRIDGES";
                break;
            default:
                table = "PUSH_UPS";
        }
        String text = "";
        try {
            cursor = db.query(table, new String[]{"CURRENT_LEVEL", "LEVELS"}, "CURRENT_LEVEL = ?",
                    new String[]{Integer.toString(1)}, null, null, null );
            if(cursor.moveToLast())
                text = cursor.getString(1);
        }
        catch(SQLiteException e) {
            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
            toast.show();
        }
        return text;
    }
//    private void fillTheForm(String table, TextView textView)
//    {
//        try
//        {
//             cursor = db.query(table, new String[]{"CURRENT_LEVEL", "LEVELS"}, "CURRENT_LEVEL = ?",
//                    new String[]{Integer.toString(1)}, null, null, null );
//            if(cursor.moveToLast())
//            {
//                String text = cursor.getString(1);
//                textView.setText(text);
//            }
//        }
//        catch(SQLiteException e)
//        {
//            Toast toast = Toast.makeText(this, "БД недоступна", Toast.LENGTH_SHORT);
//            toast.show();
//        }
//    }
    @Override
    public void onDestroy(){
        super.onDestroy();
        if(cursor != null)
            cursor.close();
        db.close();
    }
}