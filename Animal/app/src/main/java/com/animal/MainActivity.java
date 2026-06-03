package com.animal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AnimalAdapter.MyClickListener {

    RecyclerView recyclerView;
    ArrayList<Animal> animalData;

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
        recyclerView = findViewById(R.id.recycler_view);

        animalData = new ArrayList<>();
        animalData.add(new Animal("Dog", R.drawable.dog, "Friend not Food"));
        AnimalAdapter adapter = new AnimalAdapter(animalData, this, this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        
    }

    @Override
    public void onClick(View view, int position) {
        Toast.makeText(this, animalData.get(position).getAnimalName(), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, AnimalInfo.class);
        intent.putExtra("image", animalData.get(position).getAnimalImage());
        intent.putExtra("name", animalData.get(position).getAnimalName());
        intent.putExtra("description", animalData.get(position).getDescription());
        startActivity(intent);

    }
}