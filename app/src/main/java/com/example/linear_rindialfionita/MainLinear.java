package com.example.linear_rindialfionita;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainLinear extends AppCompatActivity {
EditText inputUsername, inputPassword;
Button btnMasuk;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.linear_main);
        inputUsername = findViewById(R.id.editUsername);
        inputPassword = findViewById(R.id.editPassword);
btnMasuk= findViewById(R.id.btnMasuk);

btnMasuk.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    String username = inputUsername.getText().toString();
                                    String password = inputPassword.getText().toString();

                                    if (username.isEmpty() || password.isEmpty()) {
                                        Toast.makeText(MainLinear.this, "Mohon Masukkan Username dan Password", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(MainLinear.this, "Login Berhasil:" +username, Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}