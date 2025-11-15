package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.ParentModel;

import java.util.List;

public class ParentAdapter extends RecyclerView.Adapter<ParentAdapter.ParentViewHolder> {

    private List<ParentModel> list;

    public ParentAdapter(List<ParentModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ParentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_parent, parent, false);
        return new ParentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParentViewHolder holder, int position) {
        ParentModel item = list.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.img.setImageResource(item.getImageRes());

        holder.recyclerViewChild.setLayoutManager(new LinearLayoutManager(
                holder.itemView.getContext(), RecyclerView.HORIZONTAL, false));

        ChildAdapter childAdapter = new ChildAdapter(item.getChildList());
        holder.recyclerViewChild.setAdapter(childAdapter);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ParentViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txtTitle;
        RecyclerView recyclerViewChild;

        public ParentViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgParent);
            txtTitle = itemView.findViewById(R.id.txtParent);
            recyclerViewChild = itemView.findViewById(R.id.recyclerViewChild);
        }
    }
}
