package com.example.thesix.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import android.widget.TextView;

import com.example.thesix.presenter.MainPresenter;
import com.example.thesix.R;
import com.example.thesix.model.Repository;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements IMainView {

    //private SQLiteDatabase db;
    private Cursor cursor;
    private TextView pushUpText, pullUpText, legLiftText, squatText, bridgeText, handstandText;
    private ArrayList<TextView> textViews;
    private MainPresenter presenter = new MainPresenter(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar_main_vertical);
        this.setSupportActionBar(toolbar);


        //db = App.getInstance().getDb(0);
        initFields();
        setData();
    }

    public void onPushUpClick(View view) {
        toLevelView(Repository.PUSH_UP);
    }

    public void onPullUpClick(View view) {
        toLevelView(Repository.PULL_UP);
    }

    public void onLegLiftClick(View view) {
        toLevelView(Repository.LEG_LIFT);
    }

    public void onSquatClick(View view) {
        toLevelView(Repository.SQUAT);
    }

    public void onBridgeClick(View view) {
        toLevelView(Repository.BRIDGE);
    }

    public void onHandstandClick(View view) {
        toLevelView(Repository.HANDSTAND);
    }


    @Override
    public void toLevelView(int category) {
        sendIntent(category);
    }

    private void sendIntent(int category) {
        Intent intent = new Intent(this, LevelActivity.class);
        intent.putExtra(LevelActivity.CATEGORY_ID, category);
        this.startActivity(intent);
    }

    private void initFields() {
        pushUpText = findViewById(R.id.push_ups_current_level);
        pullUpText = findViewById(R.id.pull_ups_current_level);
        legLiftText = findViewById(R.id.leg_lifts_current_level);
        squatText = findViewById(R.id.squats_current_level);
        bridgeText = findViewById(R.id.bridge_current_level);
        handstandText = findViewById(R.id.handstands_current_level);
        textViews = new ArrayList<>(6);
        textViews.add(0, pushUpText);
        textViews.add(1, pullUpText);
        textViews.add(2, legLiftText);
        textViews.add(3, squatText);
        textViews.add(4, bridgeText);
        textViews.add(5, handstandText);
    }

    @Override
    public void setData() {
        for (int category = 0; category < 6; category++) {
            String currentLevel = presenter.repo.getCurrentLevel(category);
            textViews.get(category).setText(currentLevel);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        presenter.onDestroy();
//        if(cursor != null)
//            cursor.close();
//        db.close();
    }
}