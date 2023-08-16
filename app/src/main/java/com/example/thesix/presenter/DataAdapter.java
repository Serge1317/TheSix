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
//    private int[] to;

    private Context context;
    private Cursor cursor;
    private int layout;
    //private int currentLevel;
    private ViewHolder holder;
   // private int category;
   // private String table;
    private ILevelView levelView;


    public DataAdapter(Context context, ILevelView levelView, int layout,
                       //int category,
                       //String table,
                       Cursor c, String[] from, int[] to, int flags) {
        super(context, layout, c, from, to, flags);
        this.context = context;
        this.layout = layout;
        this.cursor = c;
        this.from = from;
       // this.to = to;
        //this.category = category;
        //this.table = table;
        this.levelView = levelView;
    }

     static class ViewHolder {
        TextView textView;
        CheckBox checkBox;
    }


    @SuppressLint("Range")
    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        System.out.println("newView()*********************");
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
            //System.out.println("**************************************** call the method bindView*******************");
            String columnNameLevel = from[0];
            String columnNameCurrent = from[1];
            String columnNameImage = from[2];
            //System.out.println(Arrays.toString(from) + " %%%%%%%%%%%%%%%%%%%%%%%%%%%%");
            //System.out.println("*******************columnName is " + columnNameLevel);
            String levelName = cursor.getString(cursor.getColumnIndex(columnNameLevel));
            int imageId = cursor.getInt(cursor.getColumnIndex(columnNameImage));
            //System.out.println("imageId " + imageId + " &&&&&&&&&&&&&&&&&&");
            holder.textView.setText(levelName);
            //if (cursor.moveToFirst()) {
            //currentLevel = cursor.getInt(1); // column CURRENT_LEVEL in the database
            int currentLevel = cursor.getInt(cursor.getColumnIndex(columnNameCurrent));

            holder.checkBox.setChecked(currentLevel == 1);
            //holder.checkBox.setTag(cursor.getInt(cursor.getColumnIndex(from[2])));

            holder.checkBox.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View view){
                    levelView.setCurrentLevel(view, imageId);
                    System.out.println("imageid checkbox _> " + imageId);
                    System.out.println("levelName checkbox _> " + levelName);

                }
            });
            holder.textView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                   levelView.toDetailView(v, imageId);
                    System.out.println("imageId text " + imageId);
                }
            });

    }

}
