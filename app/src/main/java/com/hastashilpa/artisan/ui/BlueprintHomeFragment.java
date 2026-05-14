package com.hastashilpa.artisan.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hastashilpa.artisan.R;

public class BlueprintHomeFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_blueprint_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recycler = view.findViewById(R.id.blueprintRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(new DesignAdapter(SampleDesigns.all(), item -> {
            android.content.Intent intent = new android.content.Intent(requireContext(), com.hastashilpa.artisan.BlueprintActivity.class);
            intent.putExtra(com.hastashilpa.artisan.BlueprintActivity.EXTRA_PRODUCT_ID, item.id);
            intent.putExtra(com.hastashilpa.artisan.BlueprintActivity.EXTRA_PRODUCT_NAME, item.name);
            startActivity(intent);
        }));
    }
}
