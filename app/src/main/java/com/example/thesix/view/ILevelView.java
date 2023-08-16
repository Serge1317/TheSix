package com.example.thesix.view;

import android.view.View;

public interface ILevelView {
    //void initData();

    /**
     *
     * @param view the view  represents the current level;
     */
    void setCurrentLevel(View view, int imageId);

    /**
     *
     * @param view the view represents the level to go to;
     */
    void toDetailView(View view, int imageId);
}
