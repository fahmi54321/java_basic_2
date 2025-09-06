package com.example.java.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.java.R;
import com.example.java.model.Planet;
import com.example.java.model.Volume;

import java.util.ArrayList;

public class VolumeAdapter extends ArrayAdapter<Volume> {

    final private ArrayList<Volume> volumeArrayList;
    final private Context context;

    public VolumeAdapter(ArrayList<Volume> volumeArrayList, Context context) {
        super(context, R.layout.item_volume,volumeArrayList);
        this.volumeArrayList = volumeArrayList;
        this.context = context;
    }

    private static class ViewHolder{
        TextView text1;
        TextView text2;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Volume volume  = getItem(position);

        ViewHolder myViewHolder;
        final View result;

        if(convertView == null){
            myViewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(
                    R.layout.item_volume,
                    parent,
                    false
            );

            myViewHolder.text1 = (TextView) convertView.findViewById(R.id.text1);
            myViewHolder.text2 = (TextView) convertView.findViewById(R.id.text2);

            result = convertView;

            convertView.setTag(myViewHolder);
        }else{
            myViewHolder = (ViewHolder) convertView.getTag();
            result = convertView;
        }

        myViewHolder.text1.setText(volume != null ? volume.getText1() : "");
        myViewHolder.text2.setText(volume != null ? volume.getText2() : "");
        return result;
    }
}
