package com.example.loginapp;

import android.content.Intent;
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

public class MainActivity extends AppCompatActivity {
    Button btnLOGIN;
    EditText editUSER,editPASS;
    int attempts = 3;
    String user,pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLOGIN = findViewById(R.id.btnLogin);
        editUSER = findViewById(R.id.editUsername);
        editPASS = findViewById(R.id.editPassword);

        btnLOGIN.setOnClickListener(v -> {
            user = editUSER.getText().toString();
            pass = editPASS.getText().toString();

            if (user.equals("Zillen") && pass.equals("pass123")){
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
                finish();
            }
            else{
                attempts --;
                Toast.makeText(this, "Incorrect Username or Password, Please Try Again", Toast.LENGTH_SHORT).show();
            }

            if (attempts == 0){
                Toast.makeText(this, "All attempts used, the app will be closed and attempts are back to 3 attempts", Toast.LENGTH_SHORT).show();
                finish();
            }
        });


    }

}