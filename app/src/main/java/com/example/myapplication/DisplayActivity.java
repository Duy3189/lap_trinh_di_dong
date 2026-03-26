package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.databinding.ActivityDisplayBinding;

public class DisplayActivity extends AppCompatActivity {

    private ActivityDisplayBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDisplayBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Nhận dữ liệu từ Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name", "");
            String email = extras.getString("email", "");
            String message = extras.getString("message", "");

            // Hiển thị dữ liệu
            binding.textViewName.setText("Tên: " + name);
            binding.textViewEmail.setText("Email: " + email);
            binding.textViewMessage.setText("Tin nhắn: " + message);
        }

        // Xử lý nút quay lại
        binding.buttonBack.setOnClickListener(v -> finish());
    }
}
