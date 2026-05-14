package com.hastashilpa.artisan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MaterialEntry;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MaterialEntryAdapter extends RecyclerView.Adapter<MaterialEntryAdapter.Holder> {
    private final List<MaterialEntry> entries = new ArrayList<>();

    public void submit(List<MaterialEntry> newEntries) {
        entries.clear();
        if (newEntries != null) {
            entries.addAll(newEntries);
        }
        notifyDataSetChanged();
    }

    public MaterialEntry getAt(int position) {
        return entries.get(position);
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_material_entry, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        MaterialEntry entry = entries.get(position);
        holder.name.setText(entry.productName);
        holder.details.setText(String.format(Locale.US, "%d poles | %d cane strips | %.1f hours | %s",
                entry.bambooPoles, entry.caneStrips, entry.hoursWorked,
                DateFormat.getDateInstance(DateFormat.MEDIUM).format(new Date(entry.dateAdded))));
        holder.note.setText(entry.batchNote == null || entry.batchNote.isEmpty() ? "No note" : entry.batchNote);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView name;
        final TextView details;
        final TextView note;

        Holder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.materialProductName);
            details = itemView.findViewById(R.id.materialDetails);
            note = itemView.findViewById(R.id.materialNote);
        }
    }
}
