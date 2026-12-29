

package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int currentAvatarIndex = 0;

    private int[] avatarImages = {
            R.drawable.avatar_1,
            R.drawable.avatar_2,
            R.drawable.avatar_3
    };

    private boolean darkMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etFullName = findViewById(R.id.etFullName);
        EditText etRole = findViewById(R.id.etRole);

        Button btnCreateCard = findViewById(R.id.btnCreateCard);

        ImageView profileImage = findViewById(R.id.profileImage);
        TextView btnPrevious = findViewById(R.id.btnPrevious);
        TextView btnNext = findViewById(R.id.btnNext);

        RadioGroup radioGroupStyle = findViewById(R.id.radioGroupStyle);
        Switch switchDarkMode = findViewById(R.id.switchDarkMode);

        profileImage.setImageResource(avatarImages[currentAvatarIndex]);

        btnNext.setOnClickListener(v -> {
            currentAvatarIndex++;

            if (currentAvatarIndex == avatarImages.length) {
                currentAvatarIndex = 0;
            }

            profileImage.setImageResource(avatarImages[currentAvatarIndex]);
        });

        btnPrevious.setOnClickListener(v -> {
            currentAvatarIndex--;

            if (currentAvatarIndex < 0) {
                currentAvatarIndex = avatarImages.length - 1;
            }

            profileImage.setImageResource(avatarImages[currentAvatarIndex]);
        });

        // Dark Mode
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            darkMode = isChecked;
            applyMainDarkMode(isChecked);
        });

        // Create Card
        btnCreateCard.setOnClickListener(v -> {

            String name = etFullName.getText().toString();
            String role = etRole.getText().toString();

            String selectedStyle = "MODERN";

            int selectedId = radioGroupStyle.getCheckedRadioButtonId();

            if (selectedId == R.id.rbClassic) {
                selectedStyle = "CLASSIC";
            } else if (selectedId == R.id.rbColorful) {
                selectedStyle = "COLORFUL";
            } else if (selectedId == R.id.rbModern) {
                selectedStyle = "MODERN";
            }

            Intent intent = new Intent(MainActivity.this, PreviewActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("role", role);
            intent.putExtra("image", avatarImages[currentAvatarIndex]);
            intent.putExtra("style", selectedStyle);
            intent.putExtra("darkMode", darkMode);

            startActivity(intent);
        });
    }

    private void applyMainDarkMode(boolean enabled) {

        View root = findViewById(R.id.main);

        if (enabled) {
            root.setBackgroundColor(Color.parseColor("#1E2023"));
            changeTextColors(root, Color.WHITE);

        } else {
            root.setBackgroundColor(Color.parseColor("#F8F8F6"));
            changeTextColors(root, Color.parseColor("#222222"));
        }
    }

    private void changeTextColors(View view, int color) {

        if (view instanceof EditText) {

            EditText editText = (EditText) view;
            editText.setTextColor(color);

            editText.setHintTextColor(
                    color == Color.WHITE
                            ? Color.LTGRAY
                            : Color.GRAY
            );

            editText.setBackgroundTintList(
                    ColorStateList.valueOf(
                            color == Color.WHITE
                                    ? Color.parseColor("#555B60")
                                    : Color.parseColor("#CCCCCC")
                    )
            );

        } else if (view instanceof RadioButton) {

            ((RadioButton) view).setTextColor(color);

        } else if (view instanceof TextView) {

            ((TextView) view).setTextColor(color);
        }

        if (view instanceof ViewGroup) {

            ViewGroup group = (ViewGroup) view;

            for (int i = 0; i < group.getChildCount(); i++) {
                changeTextColors(group.getChildAt(i), color);
            }
        }
    }
}

