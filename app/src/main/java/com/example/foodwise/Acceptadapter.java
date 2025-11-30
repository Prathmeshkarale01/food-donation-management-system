package com.example.foodwise;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Acceptadapter extends RecyclerView.Adapter<Acceptadapter.ViewHolder>{

    private Context context;
    private List<ModelClass> modelClassList;

    public Acceptadapter(Context context, List<ModelClass> modelClassList) {
        this.context = context;
        this.modelClassList = modelClassList;
    }

    @NonNull
    @Override
    public Acceptadapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Acceptadapter.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.accept, parent, false));

    }

    @Override
    public void onBindViewHolder(@NonNull Acceptadapter.ViewHolder holder, int position) {
        holder.name.setText(modelClassList.get(position).getName());
        holder.item.setText(modelClassList.get(position).getFooditem());
        holder.number.setText(modelClassList.get(position).getPhone());
    }

    @Override
    public int getItemCount() {
        return modelClassList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView name,item,number;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            item=itemView.findViewById(R.id.fooditem);
            number=itemView.findViewById(R.id.nphone);
        }
    }
}
