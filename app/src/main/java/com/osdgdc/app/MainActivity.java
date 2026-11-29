package com.osdgdc.app;

import android.app.Activity;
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

    LinearLayout المحتوى;
    int الخلفية = Color.rgb(10, 13, 22);
    int البطاقة = Color.rgb(24, 30, 43);
    int اللون = Color.rgb(0, 220, 180);
    int الأبيض = Color.WHITE;
    int الرمادي = Color.rgb(170, 180, 195);

    Handler معالج = new Handler(Looper.getMainLooper());
    JSONObject الفهرس;
    boolean جاري_الجلب = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        الرئيسية();
    }

    GradientDrawable تدرج(int لون1, int لون2, int نصف) {
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{لون1, لون2});
        d.setCornerRadius(نصف);
        return d;
    }

    GradientDrawable خلفية(int لون, int نصف) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(لون);
        d.setCornerRadius(نصف);
        return d;
    }

    TextView نص(String القيمة, int الحجم,
                 int اللون, boolean عريض) {
        TextView t = new TextView(this);
        t.setText(القيمة);
        t.setTextSize(الحجم);
        t.setTextColor(اللون);
        if (عريض) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    LinearLayout عمودي() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    void حركة(View v, int تأخير) {
        v.setAlpha(0f);
        v.setTranslationY(25f);
        v.animate().alpha(1f).translationY(0f)
                .setDuration(350).setStartDelay(تأخير).start();
    }

    void أساس(String العنوان) {

        LinearLayout root = عمودي();
        root.setPadding(22, 24, 22, 15);
        root.setBackgroundColor(الخلفية);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView logo = نص("O", 28, اللون, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(تدرج(
                Color.rgb(0, 120, 115),
                Color.rgb(15, 45, 65), 18));

        header.addView(logo, new LinearLayout.LayoutParams(52, 52));

        LinearLayout branding = عمودي();
        branding.setPadding(15, 0, 0, 0);
        branding.addView(نص("OSdgdc", 23, الأبيض, true));
        branding.addView(نص("مساحة العمل المحمولة", 12, اللون, true));
        header.addView(branding);

        root.addView(header);

        TextView العنوان = نص(العنوان, 16, الرمادي, false);
        العنوان.setPadding(0, 22, 0, 18);
        root.addView(العنوان);

        ScrollView scroll = new ScrollView(this);
        المحتوى = عمودي();
        scroll.addView(المحتوى);

        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = نص("OSdgdc • النظام المحمول", 11, الرمادي, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 20, 0, 10);
        root.addView(footer);

        setContentView(root);

        حركة(header, 0);
        حركة(العنوان, 100);
    }

    void بطاقة(String العنوان, String الوصف,
               String الرمز, Runnable العمل) {

        LinearLayout box = عمودي();
        box.setPadding(20, 20, 20, 20);

        box.setBackground(تدرج(
                Color.rgb(25, 34, 48),
                Color.rgb(15, 20, 30), 25));

        TextView symbol = نص(الرمز, 25, اللون, true);
        symbol.setGravity(Gravity.CENTER);
        symbol.setBackground(خلفية(Color.rgb(31, 49, 65), 17));

        box.addView(symbol, new LinearLayout.LayoutParams(55, 55));

        TextView name = نص(العنوان, 19, الأبيض, true);
        name.setPadding(0, 17, 0, 7);
        box.addView(name);

        box.addView(نص(الوصف, 14, الرمادي, false));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);

        p.setMargins(0, 0, 0, 15);
        المحتوى.addView(box, p);

        حركة(box, 100 + المحتوى.getChildCount() * 40);

        box.setOnClickListener(v -> {
            v.animate().scaleX(0.97f).scaleY(0.97f)
                    .setDuration(80).withEndAction(() -> {
                        v.animate().scaleX(1f).scaleY(1f)
                                .setDuration(100).start();
                        العمل.run();
                    }).start();
        });
    }

    void زر(String القيمة, Runnable العمل) {
        TextView b = نص(القيمة, 16, الأبيض, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(18, 18, 18, 18);
        b.setBackground(تدرج(
                Color.rgb(0, 120, 110),
                Color.rgb(15, 55, 75), 20));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);

        p.setMargins(0, 0, 0, 15);
        المحتوى.addView(b, p);

        b.setOnClickListener(v -> العمل.run());
        حركة(b, 100);
    }

    void الرئيسية() {

        أساس("لوحة التحكم");

        LinearLayout hero = عمودي();
        hero.setPadding(22, 25, 22, 25);

        hero.setBackground(تدرج(
                Color.rgb(0, 100, 100),
                Color.rgb(19, 29, 48), 28));

        hero.addView(نص("أهلاً بك", 13, اللون, true));

        TextView ht = نص("مساحة عملك", 27, الأبيض, true);
        ht.setPadding(0, 12, 0, 10);
        hero.addView(ht);

        hero.addView(نص(
                "الأدوات والمشاريع واكتشاف واجهات API",
                14, Color.rgb(220, 230, 240), false));

        المحتوى.addView(hero);
        حركة(hero, 150);

        بطاقة("مستكشف واجهات API",
                "اكتشاف مواصفات حقيقية عشوائياً",
                "⌘", () -> المستكشف());

        بطاقة("الأدوات",
                "عرض الأدوات المتاحة",
                "⚙", () -> الأدوات());

        بطاقة("المشاريع",
                "مساحة المشاريع",
                "▣", () -> المشاريع());

        بطاقة("الإعدادات",
                "إعدادات التطبيق",
                "☰", () -> الإعدادات());

        بطاقة("حول التطبيق",
                "معلومات التطبيق",
                "ⓘ", () -> حول());
    }

    void المستكشف() {

        أساس("مستكشف واجهات API");

        المحتوى.addView(نص(
                "يجلب مواصفات حقيقية من دليل عام ويختار واحدة عشوائياً.",
                15, الرمادي, false));

        زر("جلب API عشوائية", () -> جلب());

        بطاقة("مصدر البيانات",
                "دليل APIs.guru العام",
                "🌐", () -> رسالة("دليل APIs.guru"));

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void جلب() {

        if (جاري_الجلب) {
            رسالة("انتظر حتى يكتمل الجلب");
            return;
        }

        جاري_الجلب = true;
        أساس("جارٍ جلب البيانات");

        المحتوى.addView(نص(
                "جارٍ تحميل الفهرس واختيار API...",
                15, اللون, false));

        new Thread(() -> {

            try {

                if (الفهرس == null) {
                    الفهرس = جلبJSON(
                            "https://api.apis.guru/v2/list.json");
                }

                ArrayList<String> المفاتيح = new ArrayList<>();

                java.util.Iterator<String> it = الفهرس.keys();

                while (it.hasNext()) {
                    المفاتيح.add(it.next());
                }

                if (المفاتيح.isEmpty())
                    throw new Exception("الفهرس فارغ");

                String المزود = المفاتيح.get(
                        new Random().nextInt(المفاتيح.size()));

                JSONObject entry = الفهرس.getJSONObject(المزود);
                JSONObject versions = entry.getJSONObject("versions");

                String preferred = entry.optString("preferred");

                JSONObject version;

                if (!preferred.isEmpty()
                        && versions.has(preferred)) {

                    version = versions.getJSONObject(preferred);

                } else {

                    java.util.Iterator<String> vi = versions.keys();

                    if (!vi.hasNext())
                        throw new Exception("لا توجد نسخ");

                    version = versions.getJSONObject(vi.next());
                }

                String specURL = version.optString("swaggerUrl");

                if (specURL.isEmpty())
                    throw new Exception("الرابط غير متوفر");

                JSONObject spec = جلبJSON(specURL);

                JSONObject inf = spec.optJSONObject("info");

                String name = inf != null
                        ? inf.optString("title", المزود)
                        : المزود;

                String description = inf != null
                        ? inf.optString("description", "لا يوجد وصف")
                        : "لا يوجد وصف";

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
                final String finalProvider = المزود;
                final ArrayList<String> finalEndpoints = endpoints;

                معالج.post(() -> {
                    جاري_الجلب = false;

                    عرضAPI(
                            finalName,
                            finalDescription,
                            finalProvider,
                            finalURL,
                            finalEndpoints);
                });

            } catch (Exception e) {

                String السبب = e.getClass().getSimpleName()
                        + ": " + e.getMessage();

                معالج.post(() -> {
                    جاري_الجلب = false;
                    أساس("تعذّر الجلب");

                    المحتوى.addView(نص(
                            "حدث خطأ أثناء جلب البيانات.",
                            16, Color.rgb(255, 150, 150), true));

                    المحتوى.addView(نص(
                            السبب,
                            13, الرمادي, false));

                    زر("إعادة المحاولة", () -> جلب());
                    زر("الرئيسية", () -> الرئيسية());
                });
            }

        }).start();
    }

    JSONObject جلبJSON(String address) throws Exception {

        URL url = new URL(address);

        HttpURLConnection c =
                (HttpURLConnection) url.openConnection();

        c.setRequestMethod("GET");
        c.setConnectTimeout(15000);
        c.setReadTimeout(20000);
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("User-Agent", "OSdgdc");

        try {

            int code = c.getResponseCode();

            if (code < 200 || code >= 300) {
                throw new Exception("HTTP " + code);
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            c.getInputStream(), "UTF-8"));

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

    void عرضAPI(String name, String description,
                String provider, String specURL,
                ArrayList<String> endpoints) {

        أساس("نتيجة API");

        TextView nameView = نص(name, 25, الأبيض, true);
        nameView.setPadding(0, 10, 0, 15);
        المحتوى.addView(nameView);

        المحتوى.addView(نص(
                "المزوّد: " + provider,
                13, اللون, false));

        TextView desc = نص(description, 15, الرمادي, false);
        desc.setPadding(0, 20, 0, 20);
        المحتوى.addView(desc);

        المحتوى.addView(نص(
                "عدد المسارات المكتشفة: " + endpoints.size(),
                16, اللون, true));

        TextView list = نص("", 14, الأبيض, false);
        list.setPadding(0, 15, 0, 20);

        StringBuilder sb = new StringBuilder();

        int max = Math.min(endpoints.size(), 80);

        for (int i = 0; i < max; i++) {
            sb.append(endpoints.get(i)).append("\n\n");
        }

        if (endpoints.size() > max) {
            sb.append("تم اختصار القائمة للعرض.");
        }

        if (endpoints.isEmpty()) {
            sb.append("لم يتم العثور على مسارات.");
        }

        list.setText(sb.toString());
        المحتوى.addView(list);

        زر("نسخ رابط المواصفات", () -> نسخ(specURL));

        زر("جلب API عشوائية أخرى", () -> جلب());

        زر("الرئيسية", () -> الرئيسية());

        المحتوى.addView(نص(
                "يعرض التطبيق المواصفات المكتشفة "
                + "ولا ينفذ طلبات على الخدمات.",
                12, الرمادي, false));
    }

    void نسخ(String value) {

        android.content.ClipboardManager cm =
                (android.content.ClipboardManager)
                getSystemService(CLIPBOARD_SERVICE);

        cm.setPrimaryClip(
                android.content.ClipData.newPlainText(
                        "رابط المواصفات", value));

        رسالة("تم نسخ الرابط");
    }

    void الأدوات() {

        أساس("الأدوات");

        بطاقة("مستكشف واجهات API",
                "جلب API عشوائية",
                "⌘", () -> المستكشف());

        بطاقة("معلومات النظام",
                "معلومات التطبيق",
                "◈", () -> معلومات());

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void معلومات() {

        أساس("معلومات النظام");

        بطاقة("الحزمة",
                "com.osdgdc.app",
                "▣", () -> رسالة("com.osdgdc.app"));

        بطاقة("النظام",
                "أندرويد",
                "◉", () -> رسالة("أندرويد"));

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void المشاريع() {

        أساس("المشاريع");

        بطاقة("مساحة العمل",
                "مساحة العمل جاهزة",
                "▣", () -> رسالة("مساحة العمل"));

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void الإعدادات() {

        أساس("الإعدادات");

        بطاقة("المظهر",
                "المظهر الداكن",
                "◐", () -> رسالة("المظهر الداكن"));

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void حول() {

        أساس("حول التطبيق");

        TextView info = نص(
                "OSdgdc\\n\\n"
                + "مساحة العمل المحمولة\\n\\n"
                + "الإصدار 1.0\\n"
                + "أندرويد\\n"
                + "جافا",
                16, الأبيض, false);

        المحتوى.addView(info);

        بطاقة("الرئيسية",
                "العودة إلى لوحة التحكم",
                "⌂", () -> الرئيسية());
    }

    void رسالة(String value) {

        Toast.makeText(this,
                value, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        الرئيسية();
    }
}