package com.example.demo_nhom05_de08_19cn4.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.demo_nhom05_de08_19cn4.Adapter.Communicate_Adapter;
import com.example.demo_nhom05_de08_19cn4.Model.Communicate_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class Communicate_Activity extends AppCompatActivity {
    Button button1, button2, button3;


    RecyclerView recyclerView;
    ArrayList<Communicate_Model> communicateList = new ArrayList<>();

    String[] NameList = new String[]{
            "Xin chào (Sin chow) – Hello",
            "Tạm biệt (Tam biet) – Goodbye",
            "Cảm ơn (cam on) – Thank you",
            "Xin lỗi (Xin loy) – I’m sorry",
            "Bạn tên là gì?(Ban tain la gi)–What is your name?",
            "Bạn khỏe không? (Ban kwae kong) – How are you?",
            "Xin cho tôi đến….? (Sin cho toy ter-ee) – Tôi muốn đến… = Please let me come….?",
            "…. nằm ở đâu? (…num er dou)/ Đâu là…? = …. where? (…num er dou)/ Where is…?",
            "Bao nhiêu tiền? (Bao tân thiên?) – Bao nhiêu? = How much? (How much?) – How much?",
            "Tôi là….(Toy lah)- Tôi là/Tên tôi là…. = I am….(Toy lah)- I am/My name is…."

    };
    String[] TitleList = new String[]{
            " 'Xin chào' is probably the first phrase you’ll hear when arriving in the country, and is the most simple and common way to say hello to someone.",

            "There are many ways to say goodbye in Vietnamese, but the most simple one that applies everywhere and in most common situations is 'Tạm biệt'.",

            "Try to say 'Cảm ơn' more to the people who provide you with services, or to your landlords. People are more willing to go the extra mile to help people who say this phrase often – so who knows, you might end up getting discounts or extra benefits.",

            "Vietnamese are very nice and don’t hold grudges against small things. But if you accidentally step on their feet or rear-end them on a busy street, just say 'Xin lỗi' and they’ll let it go quickly.",

            "'Bạn tên là gì?' is a popular way to start a conversation with someone. ",

            "You can ask the question 'Bạn khỏe không?' when you want to know about the other person’s well-being or reconnect with that person after a long time of no contact Unlike in the US or other English-speaking countries where 'how are you' can be a daily greeting, in Vietnam, this is not something you say to someone you meet every day, such as your colleague or your neighbor. For them, a simple “Xin chào” will do.",

            "This is how you let the driver know where you are trying to go – by adding the name of the place after 'Please let me go…' .",

            "To ask for directions to a certain place, say the name of the place and then say “…where is it?” .  To get the person's attention or to be polite, you may want to add 'May I ask' (Sorry/May I ask) before asking the question.",

            "'How much?' It's helpful when you're eating food from street stalls when there's no fixed price listed on the menu or buying goods that don't have a price tag on them.",

            "'I am…' or 'I am…' is the simplest and most common way to introduce yourself, your name, your nationality and your job."


    };




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_communicate);
        button1 = findViewById(R.id.bnt1);
        button2 = findViewById(R.id.bnt2);
        button3 = findViewById(R.id.bnt3);
        recyclerView = findViewById(R.id.recyclerview);




        for (int i = 0 ; i < NameList.length ; i++){
            Communicate_Model communicate_model = new Communicate_Model();
            communicate_model.setName(NameList[i]);
            communicate_model.setTitle(TitleList[i]);
            communicateList.add(communicate_model);
        }

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Communicate_Activity.this);
        recyclerView.setLayoutManager(layoutManager);

        Communicate_Adapter communicate_adapter = new Communicate_Adapter(Communicate_Activity.this,communicateList);
        recyclerView.setAdapter(communicate_adapter);




        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent home = new Intent(Communicate_Activity.this,MainActivity.class);
                startActivity(home);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent cuisine = new Intent(Communicate_Activity.this,Cuisine_Activity.class);
                startActivity(cuisine);
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent communicate = new Intent(Communicate_Activity.this,Communicate_Activity.class);
                startActivity(communicate);
            }
        });







    }
}