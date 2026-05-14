package com.hastashilpa.artisan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MarketplaceItem;
import com.hastashilpa.artisan.util.ProductImageLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AdminProductAdapter extends RecyclerView.Adapter<AdminProductAdapter.Holder> {
    public interface Actions {
        void edit(MarketplaceItem item);
        void delete(MarketplaceItem item);
    }

    private final List<MarketplaceItem> items = new ArrayList<>();
    private final Actions actions;

    public AdminProductAdapter(Actions actions) {
        this.actions = actions;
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
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_product, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        MarketplaceItem item = items.get(position);
        holder.name.setText(item.name);
        holder.price.setText(String.format(Locale.US, "INR %.0f | %s", item.price, item.sold ? "Sold" : "Available"));
        ProductImageLoader.load(holder.image, item, 360, 260);
        holder.edit.setOnClickListener(v -> actions.edit(item));
        holder.delete.setOnClickListener(v -> actions.delete(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView price;
        final ImageButton edit;
        final ImageButton delete;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.adminImage);
            name = itemView.findViewById(R.id.adminProductName);
            price = itemView.findViewById(R.id.adminProductPrice);
            edit = itemView.findViewById(R.id.adminEdit);
            delete = itemView.findViewById(R.id.adminDelete);
        }
    }
}
