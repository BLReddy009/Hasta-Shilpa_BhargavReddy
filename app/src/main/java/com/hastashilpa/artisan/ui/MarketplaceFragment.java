package com.hastashilpa.artisan.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.BlueprintActivity;
import com.hastashilpa.artisan.R;
import com.hastashilpa.artisan.data.MarketplaceItem;
import com.hastashilpa.artisan.data.MarketplaceViewModel;
import com.hastashilpa.artisan.util.AiDesignAssistant;
import com.hastashilpa.artisan.util.ProductArtGenerator;

import java.util.List;

public class MarketplaceFragment extends Fragment {
    private MarketplaceViewModel viewModel;
    private MarketplaceAdapter adapter;
    private LiveData<List<MarketplaceItem>> activeSource;
    private Uri selectedImageUri;
    private ImageView activePreview;
    private ActivityResultLauncher<String[]> imagePicker;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_marketplace, container, false);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        imagePicker = registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
            if (uri != null) {
                selectedImageUri = uri;
                try {
                    requireContext().getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } catch (SecurityException ignored) {
                    // The selected URI can still be shown for the current session.
                }
                if (activePreview != null) {
                    activePreview.setImageURI(uri);
                }
            }
        });
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(MarketplaceViewModel.class);
        adapter = new MarketplaceAdapter(new MarketplaceAdapter.OnSoldChanged() {
            @Override
            public void changed(MarketplaceItem item) {
                viewModel.update(item);
            }

            @Override
            public void blueprint(MarketplaceItem item) {
                openBlueprint(item);
            }
        });

        RecyclerView recycler = view.findViewById(R.id.marketRecycler);
        recycler.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
        recycler.setAdapter(adapter);
        observe(viewModel.getAllItems());

        ChipGroup filters = view.findViewById(R.id.filterChips);
        filters.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipAvailable)) {
                observe(viewModel.getItemsBySoldState(false));
            } else if (checkedIds.contains(R.id.chipSold)) {
                observe(viewModel.getItemsBySoldState(true));
            } else {
                observe(viewModel.getAllItems());
            }
        });

        view.findViewById(R.id.addProductFab).setOnClickListener(v -> showAddDialog(view));
    }

    private void observe(LiveData<List<MarketplaceItem>> source) {
        if (activeSource != null) {
            activeSource.removeObservers(getViewLifecycleOwner());
        }
        activeSource = source;
        activeSource.observe(getViewLifecycleOwner(), adapter::submit);
    }

    private void showAddDialog(View anchor) {
        selectedImageUri = null;
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_product, null, false);
        activePreview = dialogView.findViewById(R.id.dialogImagePreview);
        activePreview.setImageResource(R.drawable.ic_launcher_foreground);
        dialogView.findViewById(R.id.dialogChooseImage).setOnClickListener(v -> imagePicker.launch(new String[]{"image/*"}));
        new AlertDialog.Builder(requireContext())
                .setTitle("Add Product")
                .setView(dialogView)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Add", (dialog, which) -> {
                    try {
                        EditText name = dialogView.findViewById(R.id.dialogProductName);
                        EditText desc = dialogView.findViewById(R.id.dialogDescription);
                        EditText price = dialogView.findViewById(R.id.dialogPrice);
                        EditText material = dialogView.findViewById(R.id.dialogMaterial);
                        EditText width = dialogView.findViewById(R.id.dialogWidth);
                        EditText height = dialogView.findViewById(R.id.dialogHeight);
                        EditText depth = dialogView.findViewById(R.id.dialogDepth);
                        String productName = name.getText().toString().trim();
                        if (productName.isEmpty()) {
                            Snackbar.make(anchor, "Product name is required", Snackbar.LENGTH_LONG).show();
                            return;
                        }
                        MarketplaceItem item = new MarketplaceItem(productName, desc.getText().toString().trim(),
                                Double.parseDouble(price.getText().toString().trim()), false, System.currentTimeMillis(),
                                selectedImageUri == null ? "" : selectedImageUri.toString(),
                                material.getText().toString().trim(), parseInt(width), parseInt(height), parseInt(depth));
                        viewModel.insert(AiDesignAssistant.enrich(item));
                    } catch (Exception ex) {
                        Snackbar.make(anchor, "Enter a valid price", Snackbar.LENGTH_LONG).show();
                    }
                })
                .show();
        EditText name = dialogView.findViewById(R.id.dialogProductName);
        EditText desc = dialogView.findViewById(R.id.dialogDescription);
        EditText price = dialogView.findViewById(R.id.dialogPrice);
        EditText material = dialogView.findViewById(R.id.dialogMaterial);
        EditText width = dialogView.findViewById(R.id.dialogWidth);
        EditText height = dialogView.findViewById(R.id.dialogHeight);
        EditText depth = dialogView.findViewById(R.id.dialogDepth);
        dialogView.findViewById(R.id.dialogAiSuggest).setOnClickListener(v -> {
            MarketplaceItem draft = AiDesignAssistant.enrich(new MarketplaceItem(name.getText().toString().trim(), desc.getText().toString().trim(), parseDouble(price), false, System.currentTimeMillis(), ""));
            material.setText(draft.material);
            width.setText(String.valueOf(draft.widthCm));
            height.setText(String.valueOf(draft.heightCm));
            depth.setText(String.valueOf(draft.depthCm));
            if (desc.getText().toString().trim().isEmpty()) {
                desc.setText(draft.description);
            }
            if (selectedImageUri == null && activePreview != null) {
                activePreview.setImageBitmap(ProductArtGenerator.create(draft, 640, 420));
            }
        });
    }

    private void openBlueprint(MarketplaceItem item) {
        MarketplaceItem enriched = AiDesignAssistant.enrich(item);
        Intent intent = new Intent(requireContext(), BlueprintActivity.class);
        intent.putExtra(BlueprintActivity.EXTRA_PRODUCT_ID, (int) enriched.id);
        intent.putExtra(BlueprintActivity.EXTRA_PRODUCT_NAME, enriched.name);
        intent.putExtra(BlueprintActivity.EXTRA_MATERIAL, enriched.material);
        intent.putExtra(BlueprintActivity.EXTRA_WIDTH_CM, enriched.widthCm);
        intent.putExtra(BlueprintActivity.EXTRA_HEIGHT_CM, enriched.heightCm);
        intent.putExtra(BlueprintActivity.EXTRA_DEPTH_CM, enriched.depthCm);
        startActivity(intent);
    }

    private int parseInt(EditText editText) {
        try {
            return Integer.parseInt(editText.getText().toString().trim());
        } catch (Exception ex) {
            return 0;
        }
    }

    private double parseDouble(EditText editText) {
        try {
            return Double.parseDouble(editText.getText().toString().trim());
        } catch (Exception ex) {
            return 0;
        }
    }
}
