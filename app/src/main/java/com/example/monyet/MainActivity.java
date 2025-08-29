package com.example.monyet;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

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
        Toast.makeText(this,"selamat datang di aplikasi kami",Toast.LENGTH_LONG).show();


    }
    public void TampilToast(View view){
        Toast.makeText(this,"selamat datang di aplikasi kami",Toast.LENGTH_LONG).show();

    }

}