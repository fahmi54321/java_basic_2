package com.example.java.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java.Interface.GroceryListener;
import com.example.java.R;
import com.example.java.model.Grocery;

import java.util.List;

public class GroceryAdapter extends RecyclerView.Adapter<GroceryAdapter.ViewHolder> {

    private List<Grocery> groceryList;
    public GroceryListener groceryListener;

    public GroceryAdapter(List<Grocery> groceryList) {
        this.groceryList = groceryList;
    }

    public void setOnCLickListener(GroceryListener listener){
        this.groceryListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_grocery, parent, false);

        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Grocery grocery = groceryList.get(position);

        holder.title.setText(grocery.getTitle());
        holder.desc.setText(grocery.getDesc());
    }

    @Override
    public int getItemCount() {
        return groceryList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

        TextView title;
        TextView desc;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.title);
            desc = itemView.findViewById(R.id.desc);

            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            if(groceryListener != null){
                groceryListener.onCLick(v,getAdapterPosition());
            }
        }
    }
}
