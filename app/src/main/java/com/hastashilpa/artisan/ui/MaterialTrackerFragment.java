package com.hastashilpa.artisan.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MaterialEntry;
import com.hastashilpa.artisan.data.MaterialViewModel;

import java.util.Locale;

public class MaterialTrackerFragment extends Fragment {
    private MaterialViewModel viewModel;
    private final MaterialEntryAdapter adapter = new MaterialEntryAdapter();
    private TextView summaryText;
    private View emptyState;
    private int weeklyPoles;
    private double weeklyHours;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_tracker, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(MaterialViewModel.class);
        summaryText = view.findViewById(R.id.summaryText);
        emptyState = view.findViewById(R.id.emptyState);

        RecyclerView recycler = view.findViewById(R.id.materialRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(adapter);
        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                MaterialEntry entry = adapter.getAt(viewHolder.getBindingAdapterPosition());
                viewModel.delete(entry);
                Snackbar.make(view, "Entry deleted", Snackbar.LENGTH_LONG).show();
            }
        }).attachToRecyclerView(recycler);

        view.findViewById(R.id.addMaterialFab).setOnClickListener(v -> new AddMaterialBottomSheet().show(getParentFragmentManager(), "add_material"));

        viewModel.getAllEntries().observe(getViewLifecycleOwner(), entries -> {
            adapter.submit(entries);
            emptyState.setVisibility(entries == null || entries.isEmpty() ? View.VISIBLE : View.GONE);
        });
        viewModel.getPolesThisWeek().observe(getViewLifecycleOwner(), poles -> {
            weeklyPoles = poles == null ? 0 : poles;
            updateSummary();
        });
        viewModel.getHoursThisWeek().observe(getViewLifecycleOwner(), hours -> {
            weeklyHours = hours == null ? 0 : hours;
            updateSummary();
        });
        updateSummary();
    }

    private void updateSummary() {
        if (summaryText != null) {
            summaryText.setText(String.format(Locale.US, "This week: %d bamboo poles used | %.1f hours worked", weeklyPoles, weeklyHours));
        }
    }
}
