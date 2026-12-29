package com.example.myapplication;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class PreviewActivity extends AppCompatActivity {

    private boolean isActive = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        TextView tvName = findViewById(R.id.tvPreviewName);
        TextView tvRole = findViewById(R.id.tvPreviewRole);
        TextView tvStatus = findViewById(R.id.tvStatus);

        ImageView previewImage = findViewById(R.id.previewImage);

        LinearLayout previewCard = findViewById(R.id.previewCard);
        LinearLayout root = findViewById(R.id.previewRoot);
        TextView header = findViewById(R.id.previewHeader);

        String name = getIntent().getStringExtra("name");
        String role = getIntent().getStringExtra("role");

        int image = getIntent().getIntExtra(
                "image", R.drawable.profile_avatar
        );

        String style = getIntent().getStringExtra("style");

        boolean darkMode = getIntent().getBooleanExtra(
                "darkMode", false
        );

        tvName.setText(name);
        tvRole.setText(role);
        previewImage.setImageResource(image);

        // Style selection
        if ("CLASSIC".equals(style)) {

            previewCard.setBackgroundColor(Color.parseColor("#E8E0D5"));

            tvName.setTextColor(Color.parseColor("#263943"));
            tvRole.setTextColor(Color.parseColor("#263943"));

            tvName.setTypeface(null, Typeface.BOLD);
            tvName.setTextSize(34);

        } else if ("MODERN".equals(style)) {

            previewCard.setBackgroundResource(R.drawable.preview_card_bg);

            tvName.setTextColor(Color.WHITE);
            tvRole.setTextColor(Color.WHITE);

            tvName.setTypeface(null, Typeface.BOLD_ITALIC);
            tvName.setTextSize(43);

        } else if ("COLORFUL".equals(style)) {

            previewCard.setBackgroundColor(Color.parseColor("#7B61A8"));

            tvName.setTextColor(Color.WHITE);
            tvRole.setTextColor(Color.parseColor("#FFE082"));

            tvName.setTypeface(null, Typeface.BOLD);
            tvName.setTextSize(40);
        }

        // Dark Mode
        if (darkMode) {

            root.setBackgroundColor(Color.parseColor("#121212"));
            header.setBackgroundColor(Color.parseColor("#171717"));

        } else {

            root.setBackgroundColor(Color.parseColor("#F8F8F6"));
            header.setBackgroundColor(Color.parseColor("#263A44"));
        }

        // Status
        updateStatus(tvStatus);

        tvStatus.setOnClickListener(v -> {

            isActive = !isActive;

            updateStatus(tvStatus);
        });

        // Edit button
        findViewById(R.id.btnEdit).setOnClickListener(v -> {
            finish();
        });
    }

    private void updateStatus(TextView tvStatus) {

        if (isActive) {

            tvStatus.setText("ACTIVE");
            tvStatus.setBackgroundColor(Color.parseColor("#39865A"));

        } else {

            tvStatus.setText("NOT ACTIVE");
            tvStatus.setBackgroundColor(Color.parseColor("#B64040"));
        }

        tvStatus.setTextColor(Color.WHITE);
    }
}


