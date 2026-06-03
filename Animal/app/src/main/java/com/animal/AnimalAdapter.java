package com.animal;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalRowHolder> {
    ArrayList<Animal> animalData;
    Context context;
    MyClickListener myClickListener;

    public AnimalAdapter(ArrayList<Animal> animalData, Context context, MyClickListener myClickListener) {
        this.animalData = animalData;
        this.context = context;
        this.myClickListener = myClickListener;
    }

    @NonNull
    @Override
    public AnimalRowHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.animal_row, parent, false);
        return new AnimalRowHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalRowHolder holder, int position) {
        holder.txtAnimalName.setText(animalData.get(position).getAnimalName());
        holder.imgAnimalImage.setImageResource(animalData.get(position).getAnimalImage());
    }

    @Override
    public int getItemCount() {
        return animalData.size();
    }

    class AnimalRowHolder extends RecyclerView.ViewHolder {

        TextView txtAnimalName;
        ImageView imgAnimalImage;

        public AnimalRowHolder(@NonNull View itemView) {
            super(itemView);
            txtAnimalName = itemView.findViewById(R.id.txt_animal_name);
            imgAnimalImage = itemView.findViewById(R.id.img_animal);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    myClickListener.onClick(view, getAdapterPosition());
                }
            });
        }


    }
    interface MyClickListener {
        void onClick(View view, int position);
    }






















}
