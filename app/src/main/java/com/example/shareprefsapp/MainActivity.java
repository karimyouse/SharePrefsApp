package com.example.shareprefsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends BaseActivity {

    private TextView tvTitle, tvContent, tvReadMore;

    private boolean expanded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        tvContent = findViewById(R.id.tvContent);
        tvReadMore = findViewById(R.id.tvReadMore);
        Button btnSettings = findViewById(R.id.btnSettings);

        // حركة دخول بسيطة (طالبية وسهلة)
        findViewById(R.id.cardLesson).startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up));
        findViewById(R.id.cardTip).startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up));
        btnSettings.startAnimation(AnimationUtils.loadAnimation(this, R.anim.slide_up));

        applyTextSizeFromPrefs();

        tvReadMore.setOnClickListener(v -> {
            expanded = !expanded;
            tvContent.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));

            if (expanded) {
                tvContent.setMaxLines(100);
                tvReadMore.setText("Show less");
            } else {
                tvContent.setMaxLines(4);
                tvReadMore.setText("Read more");
            }
        });

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SettingsActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        applyTextSizeFromPrefs();
    }

    private void applyTextSizeFromPrefs() {
        String size = Prefs.getTextSize(this);

        float titleSp, contentSp;
        switch (size) {
            case "small":
                titleSp = 18f; contentSp = 14f;
                break;
            case "large":
                titleSp = 26f; contentSp = 20f;
                break;
            default:
                titleSp = 22f; contentSp = 17f;
                break;
        }

        tvTitle.setTextSize(titleSp);
        tvContent.setTextSize(contentSp);
        tvReadMore.setTextSize(14f);
    }
}
