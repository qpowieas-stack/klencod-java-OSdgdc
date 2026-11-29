package com.osdgdc.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout root, content;
    int bg = Color.rgb(9, 12, 20);
    int card = Color.rgb(21, 27, 40);
    int accent = Color.rgb(0, 235, 190);
    int white = Color.WHITE;
    int gray = Color.rgb(160, 174, 195);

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

        if (bold)
            t.setTypeface(Typeface.DEFAULT,
                    Typeface.BOLD);

        return t;
    }

    LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    LinearLayout horizontal() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    void animateView(View v, int delay) {
        AlphaAnimation fade = new AlphaAnimation(0f, 1f);
        fade.setDuration(400);
        fade.setStartOffset(delay);

        TranslateAnimation move = new TranslateAnimation(
                0, 0, 35, 0);
        move.setDuration(400);
        move.setStartOffset(delay);

        v.startAnimation(fade);
        v.startAnimation(move);
    }

    void base(String subtitle) {

        root = vertical();
        root.setPadding(22, 24, 22, 15);
        root.setBackgroundColor(bg);

        LinearLayout header = horizontal();

        TextView logo = text("O", 28, accent, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(gradient(
                Color.rgb(0, 120, 115),
                Color.rgb(15, 45, 65), 18));

        LinearLayout.LayoutParams logoP =
                new LinearLayout.LayoutParams(52, 52);

        header.addView(logo, logoP);

        LinearLayout branding = vertical();
        branding.setPadding(15, 0, 0, 0);

        branding.addView(text(
                "OSdgdc", 23, white, true));

        branding.addView(text(
                "MOBILE WORKSPACE", 11, accent, true));

        header.addView(branding);

        root.addView(header);

        TextView sub = text(
                subtitle, 15, gray, false);

        sub.setPadding(0, 22, 0, 18);
        root.addView(sub);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);

        content = vertical();
        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(
                        -1, 0, 1));

        TextView footer = text(
                "OSdgdc  /  MOBILE SYSTEM",
                11, gray, false);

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

        LinearLayout top = horizontal();

        TextView symbol = text(
                icon, 25, accent, true);

        symbol.setGravity(Gravity.CENTER);
        symbol.setBackground(solid(
                Color.rgb(31, 49, 65), 17));

        LinearLayout.LayoutParams iconP =
                new LinearLayout.LayoutParams(55, 55);

        top.addView(symbol, iconP);

        TextView arrow = text(
                "›", 28, accent, true);

        arrow.setGravity(Gravity.CENTER);

        top.addView(arrow,
                new LinearLayout.LayoutParams(
                        -2, -2));

        top.setGravity(Gravity.CENTER_VERTICAL);

        box.addView(top);

        TextView name = text(
                title, 19, white, true);

        name.setPadding(0, 17, 0, 7);
        box.addView(name);

        TextView description = text(
                desc, 14, gray, false);

        box.addView(description);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        -1, -2);

        p.setMargins(0, 0, 0, 15);

        content.addView(box, p);

        animateView(box,
                120 + content.getChildCount() * 70);

        box.setOnClickListener(v -> {

            v.animate()
                    .scaleX(0.97f)
                    .scaleY(0.97f)
                    .setDuration(90)
                    .withEndAction(() -> {

                        v.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(120)
                                .start();

                        action.run();
                    })
                    .start();
        });
    }

    void home() {

        base("Dashboard / Home");

        LinearLayout hero = vertical();
        hero.setPadding(22, 25, 22, 25);

        hero.setBackground(gradient(
                Color.rgb(0, 100, 100),
                Color.rgb(19, 29, 48), 28));

        hero.addView(text(
                "WELCOME BACK", 12, accent, true));

        TextView heroTitle = text(
                "Your workspace.",
                27, white, true);

        heroTitle.setPadding(0, 12, 0, 10);
        hero.addView(heroTitle);

        hero.addView(text(
                "Manage tools and projects "
                + "in one place.",
                14, Color.rgb(220, 230, 240),
                false));

        LinearLayout.LayoutParams hp =
                new LinearLayout.LayoutParams(-1, -2);

        hp.setMargins(0, 0, 0, 22);

        content.addView(hero, hp);
        animateView(hero, 150);

        card("Tools",
                "Explore your available tools",
                "⚙", () -> tools());

        card("Projects",
                "Manage your workspace",
                "▣", () -> projects());

        card("Settings",
                "Configure application preferences",
                "☰", () -> settings());

        card("About OSdgdc",
                "Application information",
                "ⓘ", () -> about());
    }

    void tools() {

        base("Tools");

        card("System Information",
                "Application and platform information",
                "◈", () -> systemInfo());

        card("Notes",
                "Notes module",
                "✎", () -> notes());

        card("Home",
                "Return to main dashboard",
                "⌂", () -> home());
    }

    void systemInfo() {

        base("System Information");

        card("Application",
                "OSdgdc Mobile Edition",
                "◈", () -> msg("OSdgdc"));

        card("Package",
                "com.osdgdc.app",
                "▣", () -> msg("com.osdgdc.app"));

        card("Platform",
                "Android",
                "◉", () -> msg("Android"));

        card("Back",
                "Return to tools",
                "←", () -> tools());
    }

    void projects() {

        base("Projects");

        card("Workspace",
                "Your workspace is initialized",
                "▣", () -> msg("Workspace"));

        card("Project Manager",
                "Project manager module",
                "＋", () -> msg("Coming soon"));

        card("Home",
                "Return to dashboard",
                "←", () -> home());
    }

    void settings() {

        base("Settings");

        card("Appearance",
                "Dark appearance",
                "◐", () -> msg("Dark theme"));

        card("Preferences",
                "Application preferences",
                "⚙", () -> msg("Preferences"));

        card("Home",
                "Return to dashboard",
                "←", () -> home());
    }

    void about() {

        base("About OSdgdc");

        TextView info = text(
                "OSdgdc\\n\\n"
                + "Mobile Workspace\\n\\n"
                + "Version 1.0\\n"
                + "Platform Android\\n"
                + "Java Application\\n\\n"
                + "Built for a mobile workspace.",
                16, white, false);

        info.setPadding(15, 15, 15, 25);
        content.addView(info);

        animateView(info, 150);

        card("Home",
                "Return to dashboard",
                "←", () -> home());
    }

    void notes() {

        base("Notes");

        card("Notes Module",
                "Notes feature placeholder",
                "✎", () -> msg("Notes"));

        card("Home",
                "Return to dashboard",
                "←", () -> home());
    }

    void msg(String message) {

        Toast.makeText(this,
                message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        home();
    }
}