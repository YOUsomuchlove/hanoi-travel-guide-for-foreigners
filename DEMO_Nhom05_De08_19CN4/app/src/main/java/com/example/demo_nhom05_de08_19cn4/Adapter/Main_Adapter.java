package com.example.demo_nhom05_de08_19cn4.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo_nhom05_de08_19cn4.Maps.MapBaDinh;
import com.example.demo_nhom05_de08_19cn4.Maps.MapHoanKiem;
import com.example.demo_nhom05_de08_19cn4.Maps.MapNhahat;
import com.example.demo_nhom05_de08_19cn4.Maps.MapNhatho;
import com.example.demo_nhom05_de08_19cn4.Maps.MapQuocTuGiam;
import com.example.demo_nhom05_de08_19cn4.Maps.MapTranQuoc;
import com.example.demo_nhom05_de08_19cn4.Model.Main_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class Main_Adapter extends RecyclerView.Adapter<Main_Adapter.ViewHolder> {

    Context mContext;
    ArrayList<Main_Model> mainList;
    LayoutInflater layoutInflater;

    public  Main_Adapter (Context mContext, ArrayList<Main_Model> mainList){
        this.mContext = mContext;
        this.mainList = mainList;
        layoutInflater = LayoutInflater.from(mContext);
    }

    @NonNull
    @Override
    public Main_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.main_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Main_Model temp = mainList.get(position);

        holder.textView1.setText(mainList.get(position).getName());

        holder.textView2.setText(mainList.get(position).getTitle());

        holder.imageView.setImageResource(mainList.get(position).getImage());

        holder.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (temp.getImage() == R.drawable.hoankiem) {
                    Intent intent1 = new Intent(mContext, MapHoanKiem.class);
                    intent1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent1);
                }

                if (temp.getImage() == R.drawable.nhatho) {
                    Intent intent2 = new Intent(mContext, MapNhatho.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent2);
                }

                if (temp.getImage() == R.drawable.tranquoc) {
                    Intent intent3 = new Intent(mContext, MapTranQuoc.class);
                    intent3.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent3);
                }

                if (temp.getImage() == R.drawable.badinh) {
                    Intent intent4 = new Intent(mContext, MapBaDinh.class);
                    intent4.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent4);
                }

                if (temp.getImage() == R.drawable.nhahat) {
                    Intent intent5 = new Intent(mContext, MapNhahat.class);
                    intent5.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent5);
                }

                if (temp.getImage() == R.drawable.quoctugiam) {
                    Intent intent6 = new Intent(mContext, MapQuocTuGiam.class);
                    intent6.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    mContext.startActivity(intent6);
                }
            }
        });


    }

    @Override
    public int getItemCount() {
        return mainList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        Button button;
        TextView textView1, textView2;
        Context Context;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            button = itemView.findViewById(R.id.bnt);
            imageView = itemView.findViewById(R.id.imageView);
            textView1 = itemView.findViewById(R.id.txtName);
            textView2 = itemView.findViewById(R.id.txtTitle);

        }


    }
}
