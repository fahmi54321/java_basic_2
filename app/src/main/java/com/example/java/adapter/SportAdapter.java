package com.example.java.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java.Interface.SportListener;
import com.example.java.R;
import com.example.java.model.Sport;

import java.util.List;

public class SportAdapter extends RecyclerView.Adapter<SportAdapter.ViewHolder> {

    private List<Sport> sportList;
    public SportListener sportListener;

    public SportAdapter(List<Sport> sportList) {
        this.sportList = sportList;
    }

    public void setOnCLickListener(SportListener listener){
        this.sportListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sport, parent, false);

        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Sport grocery = sportList.get(position);

        holder.title.setText(grocery.getTitle());
    }

    @Override
    public int getItemCount() {
        return sportList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

        TextView title;
        TextView desc;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.title);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            if(sportListener != null){
                sportListener.onCLick(v,getAdapterPosition());
            }
        }
    }
}
