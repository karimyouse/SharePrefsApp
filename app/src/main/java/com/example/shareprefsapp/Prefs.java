package com.example.shareprefsapp;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {

    private static final String PREF_NAME = "edu_prefs";

    public static final String KEY_LANG = "lang";            // "en" or "ar"
    public static final String KEY_TEXT_SIZE = "text_size";  // "small" "medium" "large"

    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static void setLang(Context c, String lang) {
        sp(c).edit().putString(KEY_LANG, lang).apply();
    }

    public static String getLang(Context c) {
        return sp(c).getString(KEY_LANG, "en"); // default
    }

    public static void setTextSize(Context c, String size) {
        sp(c).edit().putString(KEY_TEXT_SIZE, size).apply();
    }

    public static String getTextSize(Context c) {
        return sp(c).getString(KEY_TEXT_SIZE, "medium"); // default
    }
}
