package com.hastashilpa.artisan.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.BlueprintActivity;
import com.hastashilpa.artisan.PriceSuggesterActivity;
import com.hastashilpa.artisan.R;

public class TrendsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_trends, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recycler = view.findViewById(R.id.designRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(new DesignAdapter(SampleDesigns.all(), this::openBlueprint));
        view.findViewById(R.id.priceFab).setOnClickListener(v -> startActivity(new Intent(requireContext(), PriceSuggesterActivity.class)));
    }

    private void openBlueprint(DesignItem item) {
        Intent intent = new Intent(requireContext(), BlueprintActivity.class);
        intent.putExtra(BlueprintActivity.EXTRA_PRODUCT_ID, item.id);
        intent.putExtra(BlueprintActivity.EXTRA_PRODUCT_NAME, item.name);
        startActivity(intent);
    }
}
