package com.example.thesix.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import com.example.thesix.R;
import com.example.thesix.view.DetailActivity;
import com.example.thesix.view.ILevelView;

import com.example.thesix.view.MainActivity;
import com.example.thesix.view.LevelActivity;


public class DataAdapter extends SimpleCursorAdapter {

    private String[] from;
    private Context context;
    private Cursor cursor;
    private int layout;
    private ViewHolder holder;
    private ILevelView levelView;


    public DataAdapter(Context context, ILevelView levelView, int layout,
                       Cursor c, String[] from, int[] to, int flags) {
        super(context, layout, c, from, to, flags);
        this.context = context;
        this.layout = layout;
        this.cursor = c;
        this.from = from;
        this.levelView = levelView;
    }

     static class ViewHolder {
        TextView textView;
        CheckBox checkBox;
    }


    @SuppressLint("Range")
    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        holder = new ViewHolder();
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View newView = inflater.inflate(layout, parent, false);

        return newView;
    }

    @SuppressLint("Range")
    @Override
    public void bindView(View view, Context context, Cursor cursor) {

            holder.textView = view.findViewById(R.id.item_list_text);
            holder.checkBox = view.findViewById(R.id.item_list_checkbox);

            String columnNameLevel = from[0];
            String columnNameCurrent = from[1];
            String columnNameImage = from[2];

            String levelName = cursor.getString(cursor.getColumnIndex(columnNameLevel));
            int imageId = cursor.getInt(cursor.getColumnIndex(columnNameImage));

            holder.textView.setText(levelName);
            int currentLevel = cursor.getInt(cursor.getColumnIndex(columnNameCurrent));

            holder.checkBox.setChecked(currentLevel == 1);

            holder.checkBox.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View view){
                    levelView.setCurrentLevel(view, imageId);
                }
            });
            holder.textView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                   levelView.toDetailView(v, imageId);
                }
            });

    }

}
