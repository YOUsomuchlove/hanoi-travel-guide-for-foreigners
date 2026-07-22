package com.example.demo_nhom05_de08_19cn4.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo_nhom05_de08_19cn4.Adapter.Cuisine_Adapter;
import com.example.demo_nhom05_de08_19cn4.Model.Cuisine_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class Cuisine_Activity extends AppCompatActivity {
    Button button1, button2, button3;
    SearchView searchView;

    RecyclerView recyclerView;
    ArrayList<Cuisine_Model> cuisineList = new ArrayList<>();
    ArrayList<Cuisine_Model> searchList;
    String[] NameList = new String[]{

            "HaNoi bread",
            "Bun cha HaNoi",
            "HaNoi fried rice",
            "HaNoi crab noodle soup",
            "Cafe Giang",
            "HaNoi pho",
            "Cha Ca La Vong",
            "Trang Tien ice cream",
            "Egg coffee",
            "Hanoi com"
    };
    String[] AddressList = new String[]{
            "Restaurant: Banh mi Pho Co.\nAddress: 38 Dinh Liet, Hang Dao Ward, Hoan Kiem, Hanoi.\nOpen: 07:00 - 01:00.\nPrice: 10,000 VND - 60,000 VND.",

            "Restaurant: Bun cha Ba Tuyet.\nAddress: 34 Hang Than, Ba Dinh, Hanoi.\nOpen: 7:00 - 17:00.\nPrice: 35,000 - 55,000 VND.",

            "Restaurant: Cha ruoi Hang Beo.\nAddress: 244 Lo Duc, Hai Ba Trung, Hanoi.\nOpen: 09:30 - 13:30 | 15:00 - 19:30.\nPrice: 20,000 VND - 50,000 VND.",

            "Restaurant: Bun rieu cua Cau Go.\nAddress: 42 Cau Go, Hang Bac, Hoan Kiem, Hanoi.\nOpen: 08:00 - 14:00 and 18:00 - 23:00.\nPrice: 35,000 - 50,000 VND.",

            "Restaurant: Cafe Giang.\nAddress: 39 Nguyen Huu Huan, Hoan Kiem, Hanoi.\nOpen: 07:00 - 22:30.\nPrice: 15,000 VND - 33,000 VND.",

            "Restaurant: Pho Bat Dan.\nAddress: 49 Bat Dan, Hoan Kiem, Hanoi.\nOpen: 08:00 - 10:00; 18:00 - 20:30.\nPrice: 30,000 - 55,000 VND.",

            "Restaurant: Cha ca La Vong.\n Address: 14 Cha Ca, Hang Dao, Hoan Kiem, Hanoi.\n Open: 11:00 - 14:00 | 17:00 - 21:00.\nPrice: 30,000VND - 66,000VND.",

            "Restaurant: Trang Tien ice cream.\nAddress: 35 Trang Tien, Hoan Kiem, Hanoi.\nOpen: 08:00 - 22:00.\n Price: 5,000 VND - 11,000 VND.",

            "Restaurant: Tien Coffee - Grilled Egg Coffee - Le Duan.\n Address: 247 Le Duan, Nguyen Du, Hai Ba Trung, Hanoi.\n Open: 07:00 - 20:00.\nPrice: 15,000 VND - 50,000 VND.",

            "Restaurant:Nguyen Ninh Com Cake.\n Address: 11 Hang Than , Ba Dinh, Hanoi.\n Open 09:00 - 21:00 .\n Price: 20,000 VND - 50,000 VND.",
    };
    int[] imgList = new int[]{
            R.drawable.banhmi,
            R.drawable.buncha,
            R.drawable.charuoi,
            R.drawable.bunrieu,
            R.drawable.cafeg,
            R.drawable.phohanoi,
            R.drawable.chaca,
            R.drawable.kem,
            R.drawable.cafe,
            R.drawable.com

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuisine);
        button1 = findViewById(R.id.bnt1);
        button2 = findViewById(R.id.bnt2);
        button3 = findViewById(R.id.bnt3);
        recyclerView = findViewById(R.id.recyclerview);
        searchView = findViewById(R.id.seachView);
        searchView.setIconified(false);
        searchView.clearFocus();



        for (int i = 0 ; i < NameList.length ; i++){
            Cuisine_Model cuisine_model = new Cuisine_Model();
            cuisine_model.setName(NameList[i]);
            cuisine_model.setAddress(AddressList[i]);
            cuisine_model.setImage(imgList[i]);
            cuisineList.add(cuisine_model);
        }

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Cuisine_Activity.this);
        recyclerView.setLayoutManager(layoutManager);

        Cuisine_Adapter cuisineAdapter = new Cuisine_Adapter(Cuisine_Activity.this,cuisineList);
        recyclerView.setAdapter(cuisineAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchList = new ArrayList<>();

                if(query.length() > 0){
                    for (int i = 0; i <cuisineList.size() ; i++){
                        if (cuisineList.get(i).getName().toUpperCase().contains(query.toUpperCase()) || cuisineList.get(i).getAddress().toUpperCase().contains(query.toUpperCase())){

                            Cuisine_Model cuisine_model = new Cuisine_Model();
                            cuisine_model.setName(cuisineList.get(i).getName());
                            cuisine_model.setAddress(cuisineList.get(i).getAddress());
                            cuisine_model.setImage(cuisineList.get(i).getImage());
                            searchList.add(cuisine_model);
                        }
                    }
                    RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Cuisine_Activity.this);
                    recyclerView.setLayoutManager(layoutManager);

                    Cuisine_Adapter cuisine_adapter = new Cuisine_Adapter(Cuisine_Activity.this,searchList);
                    recyclerView.setAdapter(cuisine_adapter);

                }
                else{
                    RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Cuisine_Activity.this);
                    recyclerView.setLayoutManager(layoutManager);

                    Cuisine_Adapter cuisine_adapter = new Cuisine_Adapter(Cuisine_Activity.this,cuisineList);
                    recyclerView.setAdapter(cuisine_adapter);
                }

                return false;

            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchList = new ArrayList<>();

                if(newText.length() > 0){
                    for (int i = 0; i <cuisineList.size() ; i++){
                        if (cuisineList.get(i).getName().toUpperCase().contains(newText.toUpperCase()) || cuisineList.get(i).getAddress().toUpperCase().contains(newText.toUpperCase())){

                            Cuisine_Model cuisine_model = new Cuisine_Model();
                            cuisine_model.setName(cuisineList.get(i).getName());
                            cuisine_model.setAddress(cuisineList.get(i).getAddress());
                            cuisine_model.setImage(cuisineList.get(i).getImage());
                            searchList.add(cuisine_model);
                        }
                    }
                    RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Cuisine_Activity.this);
                    recyclerView.setLayoutManager(layoutManager);

                    Cuisine_Adapter cuisine_adapter = new Cuisine_Adapter(Cuisine_Activity.this,searchList);
                    recyclerView.setAdapter(cuisine_adapter);

                }
                else{
                    RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Cuisine_Activity.this);
                    recyclerView.setLayoutManager(layoutManager);

                    Cuisine_Adapter cuisine_adapter = new Cuisine_Adapter(Cuisine_Activity.this,cuisineList);
                    recyclerView.setAdapter(cuisine_adapter);
                }

                return false;

            }

        });


        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent home = new Intent(Cuisine_Activity.this,MainActivity.class);
                startActivity(home);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent cuisine = new Intent(Cuisine_Activity.this,Cuisine_Activity.class);
                startActivity(cuisine);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent communicate = new Intent(Cuisine_Activity.this,Communicate_Activity.class);
                startActivity(communicate);
            }
        });








    }
}