package com.hastashilpa.artisan.util;

import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;

import com.hastashilpa.artisan.BuildConfig;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class GeminiTextClient {
    public interface ResultCallback {
        void onResult(String text);
    }

    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private final OkHttpClient client = new OkHttpClient();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public boolean hasApiKey() {
        return BuildConfig.GEMINI_API_KEY != null && !BuildConfig.GEMINI_API_KEY.trim().isEmpty();
    }

    public void ask(String prompt, ResultCallback callback) {
        if (!hasApiKey()) {
            return;
        }
        try {
            JSONObject text = new JSONObject().put("text", prompt);
            JSONObject part = new JSONObject().put("parts", new JSONArray().put(text));
            JSONObject body = new JSONObject().put("contents", new JSONArray().put(part));
            Request request = new Request.Builder()
                    .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + BuildConfig.GEMINI_API_KEY)
                    .post(RequestBody.create(body.toString(), JSON))
                    .build();
            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    mainHandler.post(() -> callback.onResult(""));
                }

                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                    String value = "";
                    try {
                        String raw = response.body() == null ? "" : response.body().string();
                        JSONObject json = new JSONObject(raw);
                        value = json.getJSONArray("candidates")
                                .getJSONObject(0)
                                .getJSONObject("content")
                                .getJSONArray("parts")
                                .getJSONObject(0)
                                .optString("text", "");
                    } catch (Exception ignored) {
                        value = "";
                    }
                    String finalValue = value;
                    mainHandler.post(() -> callback.onResult(finalValue));
                }
            });
        } catch (Exception ex) {
            callback.onResult("");
        }
    }
}
