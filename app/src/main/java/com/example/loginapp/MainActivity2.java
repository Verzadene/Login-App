package com.example.loginapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    Button  btnBROWSER, btnDIAL, btnYOUTUBE, btnVOICECOMMAND, btnCAMERA, btnLOGOUT;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBROWSER = findViewById(R.id.btnBrowser);
        btnDIAL = findViewById(R.id.btnDial);
        btnYOUTUBE = findViewById(R.id.btnYoutube);
        btnVOICECOMMAND = findViewById(R.id.btnVoiceCommand);
        btnCAMERA = findViewById(R.id.btnCamera);
        btnLOGOUT = findViewById(R.id.btnLogout);

        btnBROWSER.setOnClickListener(v -> {
            Uri google = Uri.parse("https://google.com");
            Intent intentBrowser = new Intent(Intent.ACTION_VIEW,google);
            startActivity(intentBrowser);
        });

        btnDIAL.setOnClickListener(v -> {
            Uri phone_num = Uri.parse("tel: +420143449119");
            Intent intentDial = new Intent(Intent.ACTION_VIEW,phone_num);
            startActivity(intentDial);
        });

        btnYOUTUBE.setOnClickListener(v -> {
            Uri yout = Uri.parse("https://www.youtube.com");
            Intent intentYoutube = new Intent(Intent.ACTION_VIEW,yout);
            intentYoutube.setPackage("com.google.android.youtube"); // Force open with YouTube app
            startActivity(intentYoutube);
        });

        btnVOICECOMMAND.setOnClickListener(v -> {
            Intent intentVoiceCommand = new Intent(Intent.ACTION_VOICE_COMMAND);
            startActivity(intentVoiceCommand);
        });

        btnCAMERA.setOnClickListener(v -> {
            Intent intentCamera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivity(intentCamera);
        });

        btnLOGOUT.setOnClickListener(v -> {
            Intent intentLogout = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intentLogout);
            Toast.makeText(this, "Logout Successful", Toast.LENGTH_SHORT).show();
        });
    }
}