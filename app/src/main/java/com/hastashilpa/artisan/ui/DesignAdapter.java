package com.hastashilpa.artisan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.hastashilpa.artisan.R;

import java.util.List;

public class DesignAdapter extends RecyclerView.Adapter<DesignAdapter.Holder> {
    public interface OnBlueprintClick {
        void open(DesignItem item);
    }

    private final List<DesignItem> items;
    private final OnBlueprintClick listener;

    public DesignAdapter(List<DesignItem> items, OnBlueprintClick listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_design_card, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        DesignItem item = items.get(position);
        holder.name.setText(item.name);
        holder.material.setText(item.material);
        holder.initial.setText(item.name.substring(0, 1));
        holder.button.setOnClickListener(v -> listener.open(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView name;
        final TextView material;
        final TextView initial;
        final MaterialButton button;

        Holder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.productName);
            material = itemView.findViewById(R.id.materialTag);
            initial = itemView.findViewById(R.id.imageInitial);
            button = itemView.findViewById(R.id.viewBlueprint);
        }
    }
}
