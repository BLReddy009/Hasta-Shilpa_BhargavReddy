package com.hastashilpa.artisan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.R;

import java.util.List;

public class TextAdapter extends RecyclerView.Adapter<TextAdapter.Holder> {
    private final List<String> rows;

    public TextAdapter(List<String> rows) {
        this.rows = rows;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_text_row, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.text.setText(rows.get(position));
    }

    @Override
    public int getItemCount() {
        return rows.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView text;
        Holder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.textRow);
        }
    }
}
