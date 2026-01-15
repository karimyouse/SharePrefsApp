package com.example.shareprefsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;

public class SettingsActivity extends BaseActivity {

    private Chip chipEn, chipAr, chipSmall, chipMedium, chipLarge;
    private TextView tvPreview;

    private String selectedLang = "en";
    private String selectedSize = "medium";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        chipEn = findViewById(R.id.chipEn);
        chipAr = findViewById(R.id.chipAr);

        chipSmall = findViewById(R.id.chipSmall);
        chipMedium = findViewById(R.id.chipMedium);
        chipLarge = findViewById(R.id.chipLarge);

        tvPreview = findViewById(R.id.tvPreview);
        MaterialButton btnSave = findViewById(R.id.btnSave);

        findViewById(R.id.cardSettings).startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up));

        loadPrefsToUI();
        applyPreviewSize();

        chipEn.setOnClickListener(v -> { selectedLang = "en"; });
        chipAr.setOnClickListener(v -> { selectedLang = "ar"; });

        chipSmall.setOnClickListener(v -> { selectedSize = "small"; applyPreviewSize(); });
        chipMedium.setOnClickListener(v -> { selectedSize = "medium"; applyPreviewSize(); });
        chipLarge.setOnClickListener(v -> { selectedSize = "large"; applyPreviewSize(); });

        btnSave.setOnClickListener(v -> {
            Prefs.setLang(this, selectedLang);
            Prefs.setTextSize(this, selectedSize);

            // ارجع للرئيسية وطبّق اللغة فوراً
            Intent i = new Intent(SettingsActivity.this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }

    private void loadPrefsToUI() {
        selectedLang = Prefs.getLang(this);
        selectedSize = Prefs.getTextSize(this);

        if ("ar".equals(selectedLang)) chipAr.setChecked(true);
        else chipEn.setChecked(true);

        if ("small".equals(selectedSize)) chipSmall.setChecked(true);
        else if ("large".equals(selectedSize)) chipLarge.setChecked(true);
        else chipMedium.setChecked(true);
    }

    private void applyPreviewSize() {
        tvPreview.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));

        float sp;
        if ("small".equals(selectedSize)) sp = 14f;
        else if ("large".equals(selectedSize)) sp = 20f;
        else sp = 17f;

        tvPreview.setTextSize(sp);
    }
}
