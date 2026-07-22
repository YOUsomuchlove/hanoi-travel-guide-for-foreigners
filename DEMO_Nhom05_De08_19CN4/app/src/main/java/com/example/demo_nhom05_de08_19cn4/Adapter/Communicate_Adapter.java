package com.example.demo_nhom05_de08_19cn4.Adapter;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo_nhom05_de08_19cn4.Model.Communicate_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class Communicate_Adapter extends RecyclerView.Adapter<Communicate_Adapter.MyHolder> {
    Context context;
    ArrayList<Communicate_Model> communicateList;
    LayoutInflater layoutInflater;

    public Communicate_Adapter(Context context,ArrayList<Communicate_Model> communicateList) {
        this.context = context;
        this.communicateList = communicateList;
        layoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        final View view = layoutInflater.inflate(R.layout.communicate_item,parent,false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        final Communicate_Model temp = communicateList.get(position);
        holder.name.setText(communicateList.get(position).getName());
        holder.title.setText(communicateList.get(position).getTitle());

        holder.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (temp.getName() == "Xin chào (Sin chow) – Hello"){
                    final MediaPlayer mp1 = MediaPlayer.create(context, R.raw.xinchao);
                    mp1.start();

                }
                if (temp.getName() == "Tạm biệt (Tam biet) – Goodbye"){
                    final MediaPlayer mp2 = MediaPlayer.create(context, R.raw.tambiet);
                    mp2.start();
                }

                if (temp.getName() == "Cảm ơn (cam on) – Thank you"){
                    final MediaPlayer mp3 = MediaPlayer.create(context, R.raw.camon);
                    mp3.start();
                }

                if (temp.getName() == "Xin lỗi (Xin loy) – I’m sorry"){
                    final MediaPlayer mp4 = MediaPlayer.create(context, R.raw.xinloi);
                    mp4.start();
                }

                if (temp.getName() == "Bạn tên là gì?(Ban tain la gi)–What is your name?"){
                    final MediaPlayer mp5 = MediaPlayer.create(context, R.raw.bantengi);
                    mp5.start();
                }

                if (temp.getName() == "Bạn khỏe không? (Ban kwae kong) – How are you?"){
                    final MediaPlayer mp6 = MediaPlayer.create(context, R.raw.bankhoekhong);
                    mp6.start();
                }

                if (temp.getName() == "Xin cho tôi đến….? (Sin cho toy ter-ee) – Tôi muốn đến… = Please let me come….?"){
                    final MediaPlayer mp7 = MediaPlayer.create(context, R.raw.chotoitoi);
                    mp7.start();
                }

                if (temp.getName() == "…. nằm ở đâu? (…num er dou)/ Đâu là…? = …. where? (…num er dou)/ Where is…?"){
                    final MediaPlayer mp8 = MediaPlayer.create(context, R.raw.namodau);
                    mp8.start();
                }

                if (temp.getName() == "Bao nhiêu tiền? (Bao tân thiên?) – Bao nhiêu? = How much? (How much?) – How much?"){
                    final MediaPlayer mp9 = MediaPlayer.create(context, R.raw.baonhieutien);
                    mp9.start();
                }

                if (temp.getName() == "Tôi là….(Toy lah)- Tôi là/Tên tôi là…. = I am….(Toy lah)- I am/My name is…."){
                    final MediaPlayer mp10 = MediaPlayer.create(context, R.raw.toila);
                    mp10.start();
                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return communicateList.size();
    }

    public class MyHolder extends RecyclerView.ViewHolder {

        TextView name, title;
        Button button;
        public MyHolder(@NonNull View itemView) {

            super(itemView);

            name = itemView.findViewById(R.id.txtName);
            title = itemView.findViewById(R.id.txtTitle);
            button = itemView.findViewById(R.id.bnt);


        }
    }
}
