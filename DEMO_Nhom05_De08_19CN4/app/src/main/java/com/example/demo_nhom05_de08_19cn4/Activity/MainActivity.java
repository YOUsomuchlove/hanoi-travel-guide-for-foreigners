package com.example.demo_nhom05_de08_19cn4.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.demo_nhom05_de08_19cn4.Adapter.Main_Adapter;
import com.example.demo_nhom05_de08_19cn4.Model.Main_Model;
import com.example.demo_nhom05_de08_19cn4.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button button1, button2, button3;


    RecyclerView recyclerView;
    ArrayList<Main_Model> arrayList = new ArrayList<>();

    String[] NameList = new String[]{
            "Hoan Kiem Lake",
            "Ha Noi St. Joseph's Cathedral ",
            "Tran Quoc Pagoda",
            "Ba Dinh Square",
            "Hanoi Opera House",
            "Quoc Tu Giam Temple",
    };
    String[] AddressList = new String[]{
            "Hoan Kiem Lake (Nom: 湖還劍 or 還劍湖) also known as Sword Lake is a natural freshwater lake located in the center of Hanoi city. The lake has an area of about 12 hectares. In the past, the lake was also known as Luc Thuy lake (because the water is blue all year round), Thuy Quan lake (used to review marines), Ta Vong and Huu Vong lake (during the Le Mat dynasty). The name Hoan Kiem appeared in the early 15th century associated with the legend of King Le Loi returning the magic sword to the Turtle. According to legend, once King Le Thai To was walking on a boat, suddenly a golden tortoise surfaced to the surface demanding the king return the sword that Long Vuong lent him to repel the invading Ming army. The king immediately returned the sword to the tortoise and the turtle dived into the water and disappeared. Since then, the lake has been named Hoan Kiem Lake. The name of the lake is also taken to give a central district of Hanoi (Hoan Kiem district) and is the only lake of this district to this day.",

            "Hanoi Cathedral (official name: St. Joseph Cathedral, also known as Hanoi Cathedral) is the cathedral of the Archdiocese of Hanoi, where the throne of the Archbishop is located. This is an ancient church in this city, regularly taking place religious activities of Catholic parishioners of the cathedral parish as well as of the entire archdiocese. The current parish priest is Father Anthony Nguyen Van Thang. Hanoi Cathedral is also one of the typical French colonial architecture in this city. Hanoi Cathedral is the Cathedral of the Archdiocese of Hanoi, one of the centers of Catholic activities in Hanoi and surrounding areas. On weekdays (from Monday to Saturday), the church has 2 Masses, Sunday has 7 Masses. In addition, the church also organizes a procession of the patron saint of the Archdiocese of Hanoi, Saint Joseph, on March 19 every year.",

            "Tran Quoc Pagoda (鎮國寺) is located on an island east of West Lake (Tay Ho District), the temple has a history of nearly 1500 years, is considered the oldest in Thang Long - Hanoi. The architecture of the pagoda has a harmonious combination of majesty, ancientness with elegant landscape amidst the quiet background of an immense lake. It was the Buddhist center of Thang Long citadel in the Ly and Tran dynasties. With historical and architectural values, Tran Quoc Pagoda is famous for being the sacred Buddha's door, attracting many Buddhist followers and tourists in and out of Vietnam. In 2016, the Daily Mail newspaper in the UK ranked the pagoda among the 16 most beautiful temples in the world. In 2017, the travel website wanderlust.co.uk ranked third in the top 10 ",

            "Ba Dinh Square is the largest square in Vietnam, located on Hung Vuong Street, Ba Dinh District and where Ho Chi Minh Mausoleum was built. This square is also the place to record many important imprints in Vietnamese history, especially, on September 2, 1945, President of the Provisional Revolutionary Government of the Democratic Republic of Vietnam Ho Chi Minh read the The Declaration of Independence gave birth to the Democratic Republic of Vietnam. The Flag Raising and Lowering Ceremony at Ba Dinh Square is a national ceremony of Vietnam, the idea of \u200B\u200Bimplementing the ceremony on the square was proposed by the Ho Chi Minh Mausoleum Protection Command and approved by the Government. Vietnam approved it in 2001, on the occasion of the 111th birthday of Uncle Ho.",

            "Hanoi Opera House is an architectural work in Hanoi city, Vietnam, serving art performances. The theater is located on August Revolution Square, located at 1A Trang Tien Street, Trang Tien Ward, Hoan Kiem District, Hanoi, not far from Hoan Kiem Lake and Vietnam History Museum, next to the hotel. Hilton Hanoi Opera, overlooking the flower gardens of the Opera House and the flower garden of August 19. The construction was started by the French in 1901 and completed in 1911, following the model of the Opéra Garnier Theater in Paris but with a smaller stature and using materials suitable for local climatic conditions. The work of architects Harlay and Broyer brings many colors and architectural lines of theaters in the South of France, with a way of organizing premises, performance spaces, stairs, entrance halls... similar to the theaters in Europe in the early 20th century. Although it is an eclectic architectural work, mixed with many styles, the Hanoi Opera House still has a bold French neoclassical look, especially distinctive in the architectural structure, the two-panel roof with black stone tiles and the decorative motifs inside. Born later than theaters in Ho Chi Minh City and Hai Phong, but Hanoi Opera House has the most complete architecture and has become a familiar and characteristic image of Hanoi city.",

            "Temple of Literature - Quoc Tu Giam is the leading complex of diverse relics of Hanoi city, located in the south of Thang Long citadel. The architectural complex of Van Mieu - Quoc Tu Giam includes: Van lake, Van Mieu - Quoc Tu Giam area and Giam garden, with the main architecture being the Temple of Literature (Chinese: 文廟) - the place to worship Confucius, and Quoc Tu . Giam (Chinese: 國子監) - the first university in Vietnam. The Temple of Literature - Quoc Tu Giam is surrounded by brick walls, the interior is divided into 5 layers of space with different architectures. Each layer of space is limited by brick walls with 3 connecting doors (including the middle door and two side doors). From outside to inside, there are gates respectively: Van Mieu, Dai Trung, Khue Van Cac, Dai Thanh and Thai Hoc gates. With more than 700 years of operation, thousands of talents have been trained for the country. Today, the Temple of Literature - Quoc Tu Giam is a place to visit for domestic and foreign tourists, as well as a place of commendation for excellent students and also a place to organize an annual poetry festival on the full moon day of January. In particular, this is also the place where today's students come &quot;for good luck&quot; before each important exam."
    };
    int[] imgList = new int[]{R.drawable.hoankiem,
            R.drawable.nhatho,
            R.drawable.tranquoc,
            R.drawable.badinh,
            R.drawable.nhahat,
            R.drawable.quoctugiam

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        button1 = findViewById(R.id.bnt1);
        button2 = findViewById(R.id.bnt2);
        button3 = findViewById(R.id.bnt3);
        recyclerView = findViewById(R.id.recyclerview);




        for (int i = 0 ; i < NameList.length ; i++){
            Main_Model main_model = new Main_Model();
            main_model.setName(NameList[i]);
            main_model.setTitle(AddressList[i]);
            main_model.setImage(imgList[i]);
            arrayList.add(main_model);
        }

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(MainActivity.this);
        recyclerView.setLayoutManager(layoutManager);

        Main_Adapter main_adapter = new Main_Adapter(MainActivity.this,arrayList);
        recyclerView.setAdapter(main_adapter);




        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent home = new Intent(MainActivity.this,MainActivity.class);
                startActivity(home);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent cuisine = new Intent(MainActivity.this,Cuisine_Activity.class);
                startActivity(cuisine);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent communicate = new Intent(MainActivity.this,Communicate_Activity.class);
                startActivity(communicate);
            }
        });









    }
}