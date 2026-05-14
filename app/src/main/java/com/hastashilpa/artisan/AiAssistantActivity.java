package com.hastashilpa.artisan;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.util.GeminiTextClient;

import java.util.Locale;

public class AiAssistantActivity extends AppCompatActivity {
    private final GeminiTextClient gemini = new GeminiTextClient();
    private TextView chatLog;
    private EditText input;
    private ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        MaterialToolbar toolbar = findViewById(R.id.aiToolbar);
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        toolbar.setNavigationOnClickListener(v -> finish());

        chatLog = findViewById(R.id.chatLog);
        input = findViewById(R.id.aiInput);
        scrollView = findViewById(R.id.chatScroll);
        findViewById(R.id.sendAi).setOnClickListener(v -> send());
    }

    private void send() {
        String question = input.getText().toString().trim();
        if (question.isEmpty()) {
            Snackbar.make(input, "Type a question first", Snackbar.LENGTH_LONG).show();
            return;
        }
        append("You: " + question);
        input.setText("");

        String prompt = "You are Hasta-Shilpa assistant for bamboo and cane artisans in Western Ghats. "
                + "Give short practical advice about designs, materials, blueprints, pricing, and marketplace listing. Question: "
                + question;
        if (gemini.hasApiKey()) {
            append("Assistant: Thinking...");
            gemini.ask(prompt, answer -> {
                removeThinkingLine();
                append("Assistant: " + (answer == null || answer.trim().isEmpty() ? localAnswer(question) : answer.trim()));
            });
        } else {
            append("Assistant: " + localAnswer(question));
        }
    }

    private void append(String line) {
        chatLog.append("\n" + line + "\n");
        scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }

    private void removeThinkingLine() {
        String text = chatLog.getText().toString();
        chatLog.setText(text.replace("\nAssistant: Thinking...\n", "\n"));
    }

    private String localAnswer(String question) {
        String q = question.toLowerCase(Locale.US);
        if (q.contains("price") || q.contains("cost")) {
            return "Use material cost + labor at INR 120/hour + 15% overhead, then multiply by 2.5. Add a premium for custom sizing or tight weaving.";
        }
        if (q.contains("blueprint") || q.contains("dimension")) {
            return "Start with width, height, and depth in cm. Keep support ribs every 8-12 cm and add cane cross-bracing for shelves, stands, and racks.";
        }
        if (q.contains("image") || q.contains("photo")) {
            return "Use a clear front photo on a plain background. If no photo is selected, the app creates a simple concept image automatically.";
        }
        if (q.contains("material") || q.contains("bamboo") || q.contains("cane")) {
            return "Use bamboo for structural strength and cane for weaving, curves, and finishing. Mention seasoning, finish, and handmade details in listings.";
        }
        return "Try asking for a product idea, price suggestion, material plan, marketplace description, or blueprint dimensions.";
    }
}
