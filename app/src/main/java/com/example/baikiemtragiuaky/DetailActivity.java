package com.example.baikiemtragiuaky;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class DetailActivity {
    TextView tvDetail;
    Button btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        tvDetail=findViewById(R.id.tvDetail);
        BtnBack=findViewById(R.id.btnBack);
        Intent intent=new Intent();
        String name = intent.getStringExtra("name");
        String email = intent.getStringExtra("email");
        String password = intent.getStringExtra("password");

        tvInfo.setText("Họ tên: " + name + "\nEmail: " + email + "\nMật khẩu: " + password);

        btnBack.setOnClickListener(v -> finish());
}
