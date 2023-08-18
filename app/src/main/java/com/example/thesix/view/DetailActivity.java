package com.example.thesix.view;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.CompoundButton;
import android.widget.ImageView;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.ActionBar;

import android.widget.CheckBox;

import com.example.thesix.App;
import com.example.thesix.model.Repository;
import com.example.thesix.presenter.DetailPresenter;
import com.example.thesix.R;

public class DetailActivity extends AppCompatActivity implements IDetailView {

    public static final String DETAIL_ID = "detail_id";
    private int categoryId, imgId;
    private CheckBox checkBox;
    private int[] variantArray;
    private ImageView imageView;

    private DetailPresenter presenter = new DetailPresenter(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        presenter.onCreate();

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
        categoryId = variantArray[0];
        imgId = variantArray[1];
        initData();
        setCheckBoxListener();
        this.setViewTitle(categoryId);

    }
    private void setViewTitle(int category){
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

    // получаем выбранную категорию упражнения, и уровень
    private void initData(){
        presenter.setData(categoryId, imgId);
    }

    private void setCheckBoxListener(){
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                presenter.updateLevel(categoryId, imgId, isChecked);
            }
        });
    }

@Override public void onDestroy(){
        super.onDestroy();
        presenter.onStop();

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

    @Override
    public void setCurrent(boolean isCurrent) {
        checkBox.setChecked(isCurrent);
    }

    @Override
    public void setImage(int imageResId) {
        imageView.setImageResource(imageResId);
    }
}