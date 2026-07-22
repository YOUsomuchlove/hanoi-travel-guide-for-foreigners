package com.example.demo_nhom05_de08_19cn4.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;


import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapbanhmi;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapbuncha;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapbunrieu;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapcafe;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapcafegiang;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapchaca;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapcharuoi;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapcom;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mapkem;
import com.example.demo_nhom05_de08_19cn4.MapsAt.Mappho;
import com.example.demo_nhom05_de08_19cn4.Model.Cuisine_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class Cuisine_Adapter extends RecyclerView.Adapter<Cuisine_Adapter.MyHolder> {
    Context context;
    ArrayList<Cuisine_Model> cuisineList;
    LayoutInflater layoutInflater;

    public Cuisine_Adapter(Context context,ArrayList<Cuisine_Model> cuisineList) {
        this.context = context;
        this.cuisineList = cuisineList;
        layoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        final View view = layoutInflater.inflate(R.layout.cuisine_item,parent,false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        final Cuisine_Model temp = cuisineList.get(position);
        holder.Name.setText(cuisineList.get(position).getName());
        holder.Address.setText(cuisineList.get(position).getAddress());
        holder.image.setImageResource(cuisineList.get(position).getImage());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (temp.getImage() == R.drawable.banhmi) {
                    Intent intent1 = new Intent(context, Mapbanhmi.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.charuoi) {
                    Intent intent1 = new Intent(context, Mapcharuoi.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.bunrieu) {
                    Intent intent1 = new Intent(context, Mapbunrieu.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.cafeg) {
                    Intent intent1 = new Intent(context, Mapcafegiang.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.phohanoi) {
                    Intent intent1 = new Intent(context, Mappho.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.chaca) {
                    Intent intent1 = new Intent(context, Mapchaca.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.kem) {
                    Intent intent1 = new Intent(context, Mapkem.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.cafe) {
                    Intent intent1 = new Intent(context, Mapcafe.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.com) {
                    Intent intent1 = new Intent(context, Mapcom.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }
                if (temp.getImage() == R.drawable.buncha) {
                    Intent intent1 = new Intent(context, Mapbuncha.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);
                }



            }
        });
    }

    @Override
    public int getItemCount() {
        return cuisineList.size();
    }

    public class MyHolder extends RecyclerView.ViewHolder {
        CardView layoutItem;
        TextView Name, Address;
        ImageView image;
        public MyHolder(@NonNull View itemView) {

            super(itemView);

            layoutItem = itemView.findViewById(R.id.layout_item);
            Name = itemView.findViewById(R.id.txt1);
            Address = itemView.findViewById(R.id.txt2);
            image = itemView.findViewById(R.id.image);

        }
    }
}
