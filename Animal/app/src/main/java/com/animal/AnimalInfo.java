package com.animal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AnimalInfo extends AppCompatActivity {

    ImageView img;
    TextView txtName;
    TextView txtDescription;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animal_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        img = findViewById(R.id.imgCircle);
        txtName = findViewById(R.id.animalName);
        txtDescription = findViewById(R.id.animalDescription);
        Intent intent = getIntent();
        img.setImageResource(intent.getIntExtra("image", R.drawable.dog));
        txtName.setText(intent.getStringExtra("name"));
        txtDescription.setText(intent.getStringExtra("description"));


















    }
}
