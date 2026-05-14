package com.hastashilpa.artisan;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.util.AiDesignAssistant;
import com.hastashilpa.artisan.util.GeminiTextClient;
import com.hastashilpa.artisan.util.PriceCalculator;

import java.util.Locale;

public class PriceSuggesterActivity extends AppCompatActivity {
    private EditText costPerPole;
    private EditText costPerStrip;
    private EditText polesUsed;
    private EditText caneStrips;
    private EditText hoursWorked;
    private Spinner productType;
    private TextView resultText;
    private CardView resultCard;
    private final GeminiTextClient geminiTextClient = new GeminiTextClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_price_suggester);

        MaterialToolbar toolbar = findViewById(R.id.priceToolbar);
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        toolbar.setNavigationOnClickListener(v -> finish());

        costPerPole = findViewById(R.id.inputCostPerPole);
        costPerStrip = findViewById(R.id.inputCostPerStrip);
        polesUsed = findViewById(R.id.inputPolesUsed);
        caneStrips = findViewById(R.id.inputCaneStrips);
        hoursWorked = findViewById(R.id.inputHoursWorked);
        productType = findViewById(R.id.productTypeSpinner);
        resultText = findViewById(R.id.resultText);
        resultCard = findViewById(R.id.resultCard);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Laptop Stand", "Lamp Shade", "Magazine Rack", "Bookshelf", "Phone Holder", "Storage Basket"});
        productType.setAdapter(adapter);
        loadDefaults();
        findViewById(R.id.calculateButton).setOnClickListener(this::calculate);
    }

    private void calculate(View anchor) {
        try {
            PriceCalculator.Result result = PriceCalculator.calculate(
                    parse(costPerPole), parse(costPerStrip), parse(polesUsed), parse(caneStrips), parse(hoursWorked)
            );
            animateResult(result);
            askGeminiForAdvice(result);
            saveHistory(result);
        } catch (NumberFormatException ex) {
            Snackbar.make(anchor, "Enter valid local material costs and quantities", Snackbar.LENGTH_LONG).show();
        }
    }

    private void animateResult(PriceCalculator.Result result) {
        resultCard.setVisibility(View.VISIBLE);
        ValueAnimator animator = ValueAnimator.ofFloat(0f, (float) result.suggestedPrice);
        animator.setDuration(800);
        animator.addUpdateListener(animation -> {
            double current = (float) animation.getAnimatedValue();
            resultText.setText(String.format(Locale.US,
                    "Suggested retail price: INR %.0f\nRecommended selling price: INR %.0f\nProfit margin: %.1f%%\nMaterial cost: INR %.0f (%.1f%%)\nLabor + overhead: INR %.0f\n\n%s",
                    current,
                    current,
                    result.profitMargin,
                    result.materialCost,
                    result.materialPercent,
                    result.laborCost + result.overhead,
                    AiDesignAssistant.priceAdvice(result, String.valueOf(productType.getSelectedItem()))));
        });
        animator.start();
    }

    private void saveHistory(PriceCalculator.Result result) {
        SharedPreferences prefs = getSharedPreferences("price_history", MODE_PRIVATE);
        String row = String.format(Locale.US, "%s|%.2f|%d", productType.getSelectedItem(), result.suggestedPrice, System.currentTimeMillis());
        prefs.edit().putString("last_calculation", row).apply();
    }

    private void loadDefaults() {
        costPerPole.setText("180");
        costPerStrip.setText("8");
        polesUsed.setText("3");
        caneStrips.setText("18");
        hoursWorked.setText("5");
    }

    private double parse(EditText editText) {
        String value = editText.getText() == null ? "" : editText.getText().toString().trim();
        if (value.isEmpty()) {
            throw new NumberFormatException("empty");
        }
        return Double.parseDouble(value);
    }

    private void askGeminiForAdvice(PriceCalculator.Result result) {
        if (!geminiTextClient.hasApiKey()) {
            return;
        }
        String prompt = "Give concise pricing advice for an Indian bamboo/cane artisan product. Product: "
                + productType.getSelectedItem()
                + ", material cost INR " + Math.round(result.materialCost)
                + ", total cost INR " + Math.round(result.totalCost)
                + ", suggested price INR " + Math.round(result.suggestedPrice)
                + ". Keep it under 45 words.";
        geminiTextClient.ask(prompt, advice -> {
            if (advice != null && !advice.trim().isEmpty()) {
                resultText.append("\n\nGemini: " + advice.trim());
            }
        });
    }
}
