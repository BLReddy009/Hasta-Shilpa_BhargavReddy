package com.hastashilpa.artisan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MarketplaceItem;
import com.hastashilpa.artisan.util.ProductImageLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MarketplaceAdapter extends RecyclerView.Adapter<MarketplaceAdapter.Holder> {
    public interface OnSoldChanged {
        void changed(MarketplaceItem item);
        void blueprint(MarketplaceItem item);
    }

    private final List<MarketplaceItem> items = new ArrayList<>();
    private final OnSoldChanged listener;

    public MarketplaceAdapter(OnSoldChanged listener) {
        this.listener = listener;
    }

    public void submit(List<MarketplaceItem> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_marketplace, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        MarketplaceItem item = items.get(position);
        holder.initial.setText(item.name.substring(0, 1));
        holder.image.setVisibility(View.VISIBLE);
        holder.initial.setVisibility(item.imageUri == null || item.imageUri.trim().isEmpty() ? View.VISIBLE : View.GONE);
        ProductImageLoader.load(holder.image, item, 640, 420);
        holder.name.setText(item.name);
        holder.description.setText(item.description);
        holder.price.setText(String.format(Locale.US, "INR %.0f", item.price));
        holder.soldSwitch.setOnCheckedChangeListener(null);
        holder.soldSwitch.setChecked(item.sold);
        holder.soldSwitch.setText(item.sold ? "Sold" : "Available");
        holder.soldSwitch.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> {
            item.sold = isChecked;
            buttonView.setText(isChecked ? "Sold" : "Available");
            listener.changed(item);
        });
        holder.blueprint.setOnClickListener(v -> listener.blueprint(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView initial;
        final ImageView image;
        final TextView name;
        final TextView description;
        final TextView price;
        final com.google.android.material.button.MaterialButton blueprint;
        final SwitchCompat soldSwitch;

        Holder(@NonNull View itemView) {
            super(itemView);
            initial = itemView.findViewById(R.id.marketInitial);
            image = itemView.findViewById(R.id.marketImage);
            name = itemView.findViewById(R.id.marketName);
            description = itemView.findViewById(R.id.marketDescription);
            price = itemView.findViewById(R.id.priceBadge);
            blueprint = itemView.findViewById(R.id.marketBlueprint);
            soldSwitch = itemView.findViewById(R.id.soldSwitch);
        }
    }
}
