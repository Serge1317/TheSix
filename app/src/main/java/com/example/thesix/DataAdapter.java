package com.example.thesix;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import java.util.Arrays;


public class DataAdapter extends SimpleCursorAdapter {

    //@UnsupportedAppUsage(maxTargetSdk = Build.VERSION_CODES.P, trackingBug = 115609023)
    protected int[] mFrom;

    protected int[] mTo;

    private ViewBinder mViewBinder;

    private String[] from;
    private int[] to;

    private Context context;
    private Cursor cursor;
    private int layout;
    //private int currentLevel;
    private ViewHolder holder;
    private int category;
    private String table;
   // private String levelName;
    //private int imageId;
    //private String columnNameCurrent;

//    private TextView textView;
//    private CheckBox checkBox;

    public DataAdapter(Context context, int layout, int category, String table, Cursor c, String[] from, int[] to, int flags) {
        super(context, layout, c, from, to, flags);
        this.context = context;
        this.layout = layout;
        this.cursor = c;
        this.from = from;
        this.to = to;
        this.category = category;
        this.table = table;
    }

     static class ViewHolder {
        TextView textView;
        CheckBox checkBox;
    }

//    @Override
//    public View getView(int position, View convertView, ViewGroup parent) {
//        //ViewHolder holder;
//        View rowView = convertView;
//        if (rowView == null) {
//            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//            rowView = inflater.inflate(layout, null);
//            holder = new ViewHolder();
//            holder.textView = (TextView) rowView.findViewById(R.id.item_list_text);
//            holder.checkBox = (CheckBox) rowView.findViewById(R.id.item_list_checkbox);
//            holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//                @Override
//                public void onCheckedChanged(CompoundButton button, boolean isChecked) {
//                    System.out.println("галочка " + position + " " + isChecked);
//                }
//            });
//            rowView.setTag(holder);
//        } else {
//            holder = (ViewHolder) rowView.getTag();
//        }
//
//
////        if (cursor.moveToFirst()) {
////            currentLevel = cursor.getInt(1); // column CURRENT_LEVEL in the database
////            if (currentLevel == 1) {
////                holder.checkBox.setChecked(true);
////            }
////        }
//        this.bindView(rowView, context, cursor);
//        return rowView;
//    }
//    @Override
//    public View getView(int position, View convertView, ViewGroup parent){
////        holder = new ViewHolder();
////        holder.textView = convertView.findViewById(R.id.item_list_text);
////        holder.checkBox = convertView.findViewById(R.id.item_list_checkbox);
//        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton button, boolean isChecked) {
//                System.out.println("галочка "  + position +   " " + isChecked);
//            }
//        });
//        return super.getView(position, convertView, parent);
//    }

    @SuppressLint("Range")
    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        System.out.println("newView()*********************");
        holder = new ViewHolder();
        //View rowView = null;
        //if(rowView == null) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View newView = inflater.inflate(layout, parent, false);
//        holder.textView = newView.findViewById(R.id.item_list_text);
//        holder.checkBox = newView.findViewById(R.id.item_list_checkbox);

//        String columnNameLevel = from[0];
//         columnNameCurrent = from[1];
//        String columnNameImage = from[2];
//        levelName = cursor.getString(cursor.getColumnIndex(columnNameLevel));
//        imageId = cursor.getInt(cursor.getColumnIndex(columnNameImage));
//        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//                @Override
//                public void onCheckedChanged(CompoundButton button, boolean isChecked) {
//                    System.out.println("галочка "  +  " " + isChecked);
//                }
//            });
//        holder.textView.setOnClickListener(new View.OnClickListener(){
//            @Override
//            public void onClick(View v){
//                System.out.println("text " + " has clicked");
//            }
//        });
        //}
        return newView;
//
//                //ViewHolder holder;
////        View rowView = null;
//        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        View rowView = inflater.inflate(layout, null);
//
//        ViewHolder holder = new ViewHolder();
//        holder.textView = (TextView) rowView.findViewById(R.id.item_list_text);
//        holder.checkBox = (CheckBox) rowView.findViewById(R.id.item_list_checkbox);
//        rowView.setTag(holder);
//        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){
//            @Override
//            public void onCheckedChanged(CompoundButton button, boolean isChecked){
//                System.out.println("галочка " + " " + isChecked );
//            }
//        });
//
//        if(cursor.moveToFirst()){
//            currentLevel = cursor.getInt(1); // column CURRENT_LEVEL in the database
//            if(currentLevel == 1){
//                holder.checkBox.setChecked(true);
//            }
//        }
        // return rowView;
    }

    @SuppressLint("Range")
    @Override
    public void bindView(View view, Context context, Cursor cursor) {
        System.out.println("bindView()%%%%%%%%%%%%%");
        //super.bindView(view, context, cursor);
        //holder = new ViewHolder();
       // for(int i = 0; i < to.length; i++){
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
                    if(((CheckBox) view).isChecked()){
                        App.getInstance().updateCurrentLevel(table, imageId, true);
                    }else{
                        App.getInstance().updateCurrentLevel(table, imageId, false);
                    }
                    ((LevelActivity) context).initData();

                }
            });
            holder.textView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    System.out.println(((TextView) v).getText() + " has clicked");
                    Intent intent = new Intent(context,  DetailActivity.class);
//                //выбранный вариант в mainActivity и выбранный вариант в этой activity
                    int[] variantArray = new int[]{category,  imageId};
//                System.out.println(Arrays.toString(variantArray) + " $$$$$$$$$");
                    intent.putExtra(DetailActivity.DETAIL_ID, variantArray);
                    context.startActivity(intent);

                    //System.out.println("levelName === " + levelName);
                   // System.out.println("imageId === " + imageId);
                    //System.out.println("table name (category) === " + category);
                    //System.out.println(Arrays.toString(variantArray) + " === variantArray");
                }
            });
        //}


//view.setTag(holder);
        //}
    }
//    @SuppressLint("Range")
//    private String getCheckedLevel(){
//        //System.out.println("**************************************** call the method bindView*******************");
//        String columnNameLevel = from[0];
//        String columnNameCurrent = from[1];
//       // System.out.println("*******************columnName is " + columnNameLevel);
//        String levelName = cursor.getString(cursor.getColumnIndex(columnNameLevel));
//        //System.out.println("******************** name is " + levelName);
//        holder.textView.setText(levelName);
//        //if (cursor.moveToFirst()) {
//        //currentLevel = cursor.getInt(1); // column CURRENT_LEVEL in the database
//        int currentLevel = cursor.getInt(cursor.getColumnIndex(columnNameCurrent));
//
//        //holder.checkBox.setChecked(currentLevel == 1);
//        holder.checkBox.setTag(currentLevel == 1);
//
//        return levelName;
//    }
//    interface DataAdapterListener extends CompoundButton.OnCheckedChangeListener, View.OnClickListener {
//
//        @Override
//        void onCheckedChanged(CompoundButton button, boolean isChecked);
//
//
//        @Override
//        void onClick(View v);
//
//    }
//
////
////    }
////    @Override
////    public void bindView(View view, Context context, Cursor cursor) {
////        final ViewBinder binder = mViewBinder;
////        final int count = mTo.length;
////        final int[] from = mFrom;
////        final int[] to = mTo;
////
////        for (int i = 0; i < count; i++) {
////            final View v = view.findViewById(to[i]);
////            if (v != null) {
////                boolean bound = false;
////                if (binder != null) {
////                    bound = binder.setViewValue(v, cursor, from[i]);
////                }
////
////                if (!bound) {
////                    String text = cursor.getString(from[i]);
////                    if (text == null) {
////                        text = "";
////                    }
////
////                    if (v instanceof TextView) {
////                        setViewText((TextView) v, text);
////                    } else if (v instanceof ImageView) {
////                        setViewImage((ImageView) v, text);
////                    } else {
////                        throw new IllegalStateException(v.getClass().getName() + " is not a " +
////                                " view that can be bounds by this SimpleCursorAdapter");
////                    }
////                }
////            }
////        }
////    }
////    @Override
////    public ViewBinder getViewBinder() {
////        return mViewBinder;
////    }
////    @Override
////    public void setViewBinder(ViewBinder viewBinder) {
////        mViewBinder = viewBinder;
////    }
////    @Override
////    public void setViewText(TextView v, String text) {
////        v.setText(text);
////    }

}
