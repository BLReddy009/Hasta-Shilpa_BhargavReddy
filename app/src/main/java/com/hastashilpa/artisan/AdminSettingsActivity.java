package com.hastashilpa.artisan;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.data.MarketplaceItem;
import com.hastashilpa.artisan.data.MarketplaceViewModel;
import com.hastashilpa.artisan.ui.AdminProductAdapter;
import com.hastashilpa.artisan.util.AiDesignAssistant;
import com.hastashilpa.artisan.util.ProductArtGenerator;

public class AdminSettingsActivity extends AppCompatActivity {
    private static final String PREFS = "admin_settings";
    private static final String KEY_ADMIN_PIN = "admin_pin";
    private static final String DEFAULT_ADMIN_PIN = "1234";

    private MarketplaceViewModel viewModel;
    private View loginPanel;
    private View adminPanel;
    private Uri selectedImageUri;
    private ImageView activePreview;
    private ActivityResultLauncher<String[]> imagePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_settings);

        imagePicker = registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
            if (uri != null) {
                selectedImageUri = uri;
                try {
                    getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } catch (SecurityException ignored) {
                    // Some pickers do not offer persistable grants; the URI still works for the current session.
                }
                if (activePreview != null) {
                    activePreview.setImageURI(uri);
                }
            }
        });

        MaterialToolbar toolbar = findViewById(R.id.adminToolbar);
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        toolbar.setNavigationOnClickListener(v -> finish());

        loginPanel = findViewById(R.id.loginPanel);
        adminPanel = findViewById(R.id.adminPanel);
        viewModel = new ViewModelProvider(this).get(MarketplaceViewModel.class);

        findViewById(R.id.adminLoginButton).setOnClickListener(v -> login());
        findViewById(R.id.adminAddProduct).setOnClickListener(v -> showProductDialog(null));
        findViewById(R.id.changeAdminPin).setOnClickListener(v -> showChangePinDialog());

        AdminProductAdapter adapter = new AdminProductAdapter(new AdminProductAdapter.Actions() {
            @Override
            public void edit(MarketplaceItem item) {
                showProductDialog(item);
            }

            @Override
            public void delete(MarketplaceItem item) {
                confirmDelete(item);
            }
        });
        RecyclerView recycler = findViewById(R.id.adminProductRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);
        viewModel.getAllItems().observe(this, adapter::submit);
    }

    private void login() {
        EditText pin = findViewById(R.id.adminPin);
        if (getAdminPin().equals(pin.getText().toString().trim())) {
            loginPanel.setVisibility(View.GONE);
            adminPanel.setVisibility(View.VISIBLE);
        } else {
            Snackbar.make(loginPanel, "Wrong admin PIN. Demo PIN is 1234.", Snackbar.LENGTH_LONG).show();
        }
    }

    private void showProductDialog(MarketplaceItem existing) {
        selectedImageUri = existing == null || existing.imageUri == null || existing.imageUri.isEmpty() ? null : Uri.parse(existing.imageUri);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_product, null, false);
        ImageView preview = dialogView.findViewById(R.id.dialogImagePreview);
        activePreview = preview;
        if (selectedImageUri != null) {
            preview.setImageURI(selectedImageUri);
        } else {
            preview.setImageResource(R.drawable.ic_launcher_foreground);
        }

        EditText name = dialogView.findViewById(R.id.dialogProductName);
        EditText desc = dialogView.findViewById(R.id.dialogDescription);
        EditText price = dialogView.findViewById(R.id.dialogPrice);
        EditText material = dialogView.findViewById(R.id.dialogMaterial);
        EditText width = dialogView.findViewById(R.id.dialogWidth);
        EditText height = dialogView.findViewById(R.id.dialogHeight);
        EditText depth = dialogView.findViewById(R.id.dialogDepth);
        if (existing != null) {
            name.setText(existing.name);
            desc.setText(existing.description);
            price.setText(String.valueOf(existing.price));
            material.setText(existing.material);
            width.setText(String.valueOf(existing.widthCm));
            height.setText(String.valueOf(existing.heightCm));
            depth.setText(String.valueOf(existing.depthCm));
        }
        dialogView.findViewById(R.id.dialogChooseImage).setOnClickListener(v -> imagePicker.launch(new String[]{"image/*"}));
        dialogView.findViewById(R.id.dialogAiSuggest).setOnClickListener(v -> {
            MarketplaceItem draft = new MarketplaceItem(name.getText().toString().trim(), desc.getText().toString().trim(), parseDouble(price, 0), false, System.currentTimeMillis(), "");
            AiDesignAssistant.enrich(draft);
            material.setText(draft.material);
            width.setText(String.valueOf(draft.widthCm));
            height.setText(String.valueOf(draft.heightCm));
            depth.setText(String.valueOf(draft.depthCm));
            if (desc.getText().toString().trim().isEmpty()) {
                desc.setText(draft.description);
            }
            if (selectedImageUri == null) {
                preview.setImageBitmap(ProductArtGenerator.create(draft, 640, 420));
            }
        });

        new AlertDialog.Builder(this)
                .setTitle(existing == null ? "Add Product" : "Edit Product")
                .setView(dialogView)
                .setNegativeButton("Cancel", null)
                .setPositiveButton(existing == null ? "Add" : "Save", (dialog, which) -> saveProduct(existing, name, desc, price, material, width, height, depth))
                .show();
    }

    private void saveProduct(MarketplaceItem existing, EditText name, EditText desc, EditText price, EditText material, EditText width, EditText height, EditText depth) {
        try {
            String productName = name.getText().toString().trim();
            if (productName.isEmpty()) {
                Snackbar.make(adminPanel, "Product name is required", Snackbar.LENGTH_LONG).show();
                return;
            }
            String image = selectedImageUri == null ? "" : selectedImageUri.toString();
            if (existing == null) {
                MarketplaceItem item = new MarketplaceItem(productName, desc.getText().toString().trim(),
                        Double.parseDouble(price.getText().toString().trim()), false, System.currentTimeMillis(), image,
                        material.getText().toString().trim(), parseInt(width, 0), parseInt(height, 0), parseInt(depth, 0));
                viewModel.insert(AiDesignAssistant.enrich(item));
            } else {
                existing.name = productName;
                existing.description = desc.getText().toString().trim();
                existing.price = Double.parseDouble(price.getText().toString().trim());
                existing.imageUri = image;
                existing.material = material.getText().toString().trim();
                existing.widthCm = parseInt(width, 0);
                existing.heightCm = parseInt(height, 0);
                existing.depthCm = parseInt(depth, 0);
                viewModel.update(AiDesignAssistant.enrich(existing));
            }
            Snackbar.make(adminPanel, "Product saved", Snackbar.LENGTH_LONG).show();
        } catch (Exception ex) {
            Snackbar.make(adminPanel, "Enter a valid product name and price", Snackbar.LENGTH_LONG).show();
        }
    }

    private void confirmDelete(MarketplaceItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Remove product?")
                .setMessage("This removes \"" + item.name + "\" from the marketplace list.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (dialog, which) -> {
                    viewModel.delete(item);
                    Snackbar.make(adminPanel, "Product removed", Snackbar.LENGTH_LONG).show();
                })
                .show();
    }

    private void showChangePinDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_change_pin, null, false);
        EditText currentPin = dialogView.findViewById(R.id.currentPin);
        EditText newPin = dialogView.findViewById(R.id.newPin);
        new AlertDialog.Builder(this)
                .setTitle("Change Admin PIN")
                .setView(dialogView)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    String current = currentPin.getText().toString().trim();
                    String next = newPin.getText().toString().trim();
                    if (!getAdminPin().equals(current)) {
                        Snackbar.make(adminPanel, "Current PIN is incorrect", Snackbar.LENGTH_LONG).show();
                        return;
                    }
                    if (next.length() < 4) {
                        Snackbar.make(adminPanel, "New PIN must be at least 4 digits", Snackbar.LENGTH_LONG).show();
                        return;
                    }
                    getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(KEY_ADMIN_PIN, next).apply();
                    Snackbar.make(adminPanel, "Admin PIN updated", Snackbar.LENGTH_LONG).show();
                })
                .show();
    }

    private String getAdminPin() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        return prefs.getString(KEY_ADMIN_PIN, DEFAULT_ADMIN_PIN);
    }

    private int parseInt(EditText editText, int fallback) {
        try {
            return Integer.parseInt(editText.getText().toString().trim());
        } catch (Exception ex) {
            return fallback;
        }
    }

    private double parseDouble(EditText editText, double fallback) {
        try {
            return Double.parseDouble(editText.getText().toString().trim());
        } catch (Exception ex) {
            return fallback;
        }
    }
}
