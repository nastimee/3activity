package com.example.profileapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class ProfilActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Button editButton = findViewById(R.id.btnEditProfile);
        editButton.setOnClickListener(v ->
                startActivity(new Intent(ProfilActivity.this, EditProfilActivity.class)));
    }
}
