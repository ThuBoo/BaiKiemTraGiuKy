package com.example.baikiemtragiuaky;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        etName=findViewById(R.id.etName);
        etMail=findViewById(R.id.etName);
        etPassword=findViewById(R.id.etName);
        Intent intent=new Intent(MainActivity.this,DetailActivity.class);
        intent.putExtra("name",name);
        intent.putExtra("email",email);
        intent.putExtra("password",password);
        startActivities(intent);

        });
    }
}