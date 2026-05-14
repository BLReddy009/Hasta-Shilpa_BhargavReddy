package com.hastashilpa.artisan.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MaterialEntry;
import com.hastashilpa.artisan.data.MaterialViewModel;

public class AddMaterialBottomSheet extends BottomSheetDialogFragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.bottom_sheet_material, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        MaterialViewModel viewModel = new ViewModelProvider(requireActivity()).get(MaterialViewModel.class);
        view.findViewById(R.id.saveMaterialEntry).setOnClickListener(v -> {
            try {
                EditText product = view.findViewById(R.id.inputProductName);
                EditText poles = view.findViewById(R.id.inputBambooPoles);
                EditText strips = view.findViewById(R.id.inputCaneStrips);
                EditText hours = view.findViewById(R.id.inputHours);
                EditText note = view.findViewById(R.id.inputBatchNote);
                String productName = product.getText().toString().trim();
                if (productName.isEmpty()) {
                    Snackbar.make(view, "Product name is required", Snackbar.LENGTH_LONG).show();
                    return;
                }
                viewModel.insert(new MaterialEntry(productName,
                        Integer.parseInt(poles.getText().toString().trim()),
                        Integer.parseInt(strips.getText().toString().trim()),
                        Double.parseDouble(hours.getText().toString().trim()),
                        System.currentTimeMillis(),
                        note.getText().toString().trim()));
                dismiss();
            } catch (Exception ex) {
                Snackbar.make(view, "Enter valid material numbers", Snackbar.LENGTH_LONG).show();
            }
        });
    }
}
