package com.example.baitap_7_10;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileName, tvEmail, tvPhone, tvBio;
    ImageButton btnSetting, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Ánh xạ view
        tvProfileName = findViewById(R.id.tvProfileName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvBio = findViewById(R.id.tvBio);
        btnSetting = findViewById(R.id.btnSetting);
        btnBack = findViewById(R.id.btnBack);

        // Nhận username từ LoginActivity
        String user = getIntent().getStringExtra("username");
        if (user != null && !user.isEmpty()) {
            tvProfileName.setText(user);
            tvEmail.setText("Email: " + user.toLowerCase() + "@gmail.com");
            tvPhone.setText("Phone: +84 999 555 111");
            tvBio.setText("Bio: Xin chào, mình là " + user + " và mình yêu thích Android!");
        }

        // Nút Setting → quay về LoginActivity
        btnSetting.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // kết thúc ProfileActivity để không quay lại bằng nút Back
        });

        // Nút Back → quay lại LoginActivity (hoặc activity trước)
        btnBack.setOnClickListener(v -> onBackPressed());
    }
}
