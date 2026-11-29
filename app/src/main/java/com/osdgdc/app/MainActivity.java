package com.osdgdc.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends Activity {

    LinearLayout root, content;
    int bg = Color.rgb(9, 12, 20);
    int card = Color.rgb(21, 27, 40);
    int accent = Color.rgb(0, 235, 190);
    int white = Color.WHITE;
    int gray = Color.rgb(160, 174, 195);

    Handler handler = new Handler(Looper.getMainLooper());
    JSONObject catalog;
    boolean loading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        home();
    }

    GradientDrawable gradient(int c1, int c2, int radius) {
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{c1, c2});
        d.setCornerRadius(radius);
        return d;
    }

    GradientDrawable solid(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size,
                  int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    void animateView(View v, int delay) {
        v.setAlpha(0f);
        v.setTranslationY(25f);
        v.animate().alpha(1f).translationY(0f)
                .setDuration(350).setStartDelay(delay).start();
    }

    void base(String subtitle) {
        root = vertical();
        root.setPadding(22, 24, 22, 15);
        root.setBackgroundColor(bg);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView logo = text("O", 28, accent, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(gradient(
                Color.rgb(0, 120, 115),
                Color.rgb(15, 45, 65), 18));

        header.addView(logo, new LinearLayout.LayoutParams(52, 52));

        LinearLayout branding = vertical();
        branding.setPadding(15, 0, 0, 0);
        branding.addView(text("OSdgdc", 23, white, true));
        branding.addView(text("MOBILE WORKSPACE", 11, accent, true));
        header.addView(branding);

        root.addView(header);

        TextView sub = text(subtitle, 15, gray, false);
        sub.setPadding(0, 22, 0, 18);
        root.addView(sub);

        ScrollView scroll = new ScrollView(this);
        content = vertical();
        scroll.addView(content);

        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = text("OSdgdc / MOBILE SYSTEM", 11, gray, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 20, 0, 10);
        root.addView(footer);

        setContentView(root);

        animateView(header, 0);
        animateView(sub, 100);
    }

    void card(String title, String desc,
              String icon, Runnable action) {
        LinearLayout box = vertical();
        box.setPadding(20, 20, 20, 20);
        box.setBackground(gradient(
                Color.rgb(25, 34, 48),
                Color.rgb(15, 20, 30), 25));

        TextView symbol = text(icon, 25, accent, true);
        symbol.setGravity(Gravity.CENTER);
        symbol.setBackground(solid(Color.rgb(31, 49, 65), 17));

        box.addView(symbol, new LinearLayout.LayoutParams(55, 55));

        TextView name = text(title, 19, white, true);
        name.setPadding(0, 17, 0, 7);
        box.addView(name);

        box.addView(text(desc, 14, gray, false));

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 15);
        content.addView(box, p);

        animateView(box, 120 + content.getChildCount() * 40);

        box.setOnClickListener(v -> {
            v.animate().scaleX(0.97f).scaleY(0.97f)
                    .setDuration(80).withEndAction(() -> {
                        v.animate().scaleX(1f).scaleY(1f)
                                .setDuration(100).start();
                        action.run();
                    }).start();
        });
    }

    void button(String label, Runnable action) {
        TextView b = text(label, 16, white, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(18, 18, 18, 18);
        b.setBackground(gradient(
                Color.rgb(0, 120, 110),
                Color.rgb(15, 55, 75), 20));

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 15);
        content.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void home() {
        base("Dashboard / Home");

        LinearLayout hero = vertical();
        hero.setPadding(22, 25, 22, 25);
        hero.setBackground(gradient(
                Color.rgb(0, 100, 100),
                Color.rgb(19, 29, 48), 28));

        hero.addView(text("WELCOME", 12, accent, true));
        TextView ht = text("Your workspace.", 27, white, true);
        ht.setPadding(0, 12, 0, 10);
        hero.addView(ht);

        hero.addView(text(
                "Tools, projects and API discovery.",
                14, Color.rgb(220, 230, 240), false));

        content.addView(hero);
        animateView(hero, 150);

        card("API Explorer",
                "Discover real API specifications randomly",
                "⌘", () -> apiExplorer());

        card("Tools",
                "Explore available tools",
                "⚙", () -> tools());

        card("Projects",
                "Workspace projects",
                "▣", () -> projects());

        card("Settings",
                "Application preferences",
                "☰", () -> settings());

        card("About",
                "Application information",
                "ⓘ", () -> about());
    }

    void apiExplorer() {
        base("Random API Explorer");

        TextView info = text(
                "Fetch a real API specification "
                + "from the public directory.",
                15, gray, false);

        info.setPadding(0, 0, 0, 20);
        content.addView(info);

        button("GET RANDOM API", () -> randomAPI());

        card("Source",
                "APIs.guru public directory",
                "🌐", () -> msg("APIs.guru"));

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void randomAPI() {
        if (loading) {
            msg("Please wait...");
            return;
        }

        loading = true;
        base("Fetching a real API");

        TextView progress = text(
                "Downloading directory and choosing an API...",
                15, accent, false);

        content.addView(progress);

        new Thread(() -> {
            try {
                if (catalog == null) {
                    catalog = getJSON(
                            "https://api.apis.guru/v2/list.json");
                }

                ArrayList<String> keys = new ArrayList<>();
                java.util.Iterator<String> it = catalog.keys();

                while (it.hasNext()) keys.add(it.next());

                if (keys.isEmpty()) throw new Exception("Empty catalog");

                String provider = keys.get(
                        new Random().nextInt(keys.size()));

                JSONObject entry = catalog.getJSONObject(provider);
                JSONObject versions = entry.getJSONObject("versions");

                String preferred = entry.optString("preferred");
                JSONObject version;

                if (!preferred.isEmpty() && versions.has(preferred)) {
                    version = versions.getJSONObject(preferred);
                } else {
                    java.util.Iterator<String> vi = versions.keys();
                    if (!vi.hasNext()) throw new Exception("No versions");
                    version = versions.getJSONObject(vi.next());
                }

                String specURL = version.optString("swaggerUrl");

                if (specURL.isEmpty()) {
                    throw new Exception("No specification URL");
                }

                JSONObject spec = getJSON(specURL);
                JSONObject inf = spec.optJSONObject("info");

                String name = inf != null
                        ? inf.optString("title", provider)
                        : provider;

                String description = inf != null
                        ? inf.optString("description", "No description")
                        : "No description";

                JSONObject paths = spec.optJSONObject("paths");

                ArrayList<String> endpoints = new ArrayList<>();

                if (paths != null) {
                    java.util.Iterator<String> pathKeys = paths.keys();

                    while (pathKeys.hasNext()) {
                        String path = pathKeys.next();
                        JSONObject pathObject = paths.optJSONObject(path);

                        if (pathObject == null) continue;

                        String[] methods = {
                                "get", "post", "put", "delete",
                                "patch", "options", "head"
                        };

                        for (String method : methods) {
                            if (pathObject.has(method)) {
                                endpoints.add(
                                        method.toUpperCase() + "  " + path);
                            }
                        }
                    }
                }

                final String finalName = name;
                final String finalDescription = description;
                final String finalURL = specURL;
                final String finalProvider = provider;
                final ArrayList<String> finalEndpoints = endpoints;

                handler.post(() -> {
                    loading = false;
                    showAPI(finalName, finalDescription,
                            finalProvider, finalURL, finalEndpoints);
                });

            } catch (Exception e) {
                handler.post(() -> {
                    loading = false;
                    base("API Explorer");

                    TextView err = text(
                            "Could not fetch the API. "
                            + "Check your internet and try again.",
                            15, Color.rgb(255, 150, 150), false);

                    content.addView(err);

                    button("TRY AGAIN", () -> randomAPI());
                    button("HOME", () -> home());
                });
            }
        }).start();
    }

    JSONObject getJSON(String address) throws Exception {
        URL url = new URL(address);
        HttpURLConnection c = (HttpURLConnection) url.openConnection();

        c.setRequestMethod("GET");
        c.setConnectTimeout(15000);
        c.setReadTimeout(20000);
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("User-Agent", "OSdgdc");

        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(c.getInputStream(), "UTF-8"));

            StringBuilder result = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                result.append(line);
            }

            reader.close();
            return new JSONObject(result.toString());

        } finally {
            c.disconnect();
        }
    }

    void showAPI(String name, String description,
                 String provider, String specURL,
                 ArrayList<String> endpoints) {

        base("API Result");

        TextView nameView = text(name, 25, white, true);
        nameView.setPadding(0, 10, 0, 15);
        content.addView(nameView);

        TextView providerView = text(
                "Provider: " + provider,
                13, accent, false);

        content.addView(providerView);

        TextView desc = text(
                description, 15, gray, false);

        desc.setPadding(0, 20, 0, 20);
        content.addView(desc);

        TextView count = text(
                "Discovered endpoints: " + endpoints.size(),
                16, accent, true);

        content.addView(count);

        TextView endpointList = text("", 14, white, false);
        endpointList.setPadding(0, 15, 0, 20);

        StringBuilder sb = new StringBuilder();

        int max = Math.min(endpoints.size(), 80);

        for (int i = 0; i < max; i++) {
            sb.append(endpoints.get(i)).append("\n\n");
        }

        if (endpoints.size() > max) {
            sb.append("More endpoints omitted from display...");
        }

        if (endpoints.isEmpty()) {
            sb.append("No endpoints found in this specification.");
        }

        endpointList.setText(sb.toString());
        content.addView(endpointList);

        button("COPY SPECIFICATION URL",
                () -> copy(specURL));

        button("RANDOM API AGAIN",
                () -> randomAPI());

        button("HOME",
                () -> home());

        TextView note = text(
                "This displays the API specification. "
                + "It does not execute requests against the "
                + "listed API services.",
                12, gray, false);

        note.setPadding(0, 15, 0, 15);
        content.addView(note);
    }

    void copy(String value) {
        android.content.ClipboardManager cm =
                (android.content.ClipboardManager)
                getSystemService(CLIPBOARD_SERVICE);

        cm.setPrimaryClip(
                android.content.ClipData.newPlainText(
                        "API specification URL", value));

        msg("URL copied");
    }

    void tools() {
        base("Tools");

        card("API Explorer",
                "Random API catalog",
                "⌘", () -> apiExplorer());

        card("System Information",
                "Application information",
                "◈", () -> systemInfo());

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void systemInfo() {
        base("System Information");

        card("Package",
                "com.osdgdc.app",
                "▣", () -> msg("com.osdgdc.app"));

        card("Platform",
                "Android",
                "◉", () -> msg("Android"));

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void projects() {
        base("Projects");

        card("Workspace",
                "Workspace initialized",
                "▣", () -> msg("Workspace"));

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void settings() {
        base("Settings");

        card("Appearance",
                "Dark appearance",
                "◐", () -> msg("Dark theme"));

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void about() {
        base("About");

        TextView info = text(
                "OSdgdc\\n\\nMobile Workspace\\n\\n"
                + "Version 1.0\\nAndroid\\nJava",
                16, white, false);

        content.addView(info);

        card("Home",
                "Return to dashboard",
                "⌂", () -> home());
    }

    void msg(String value) {
        Toast.makeText(this,
                value, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        home();
    }
}