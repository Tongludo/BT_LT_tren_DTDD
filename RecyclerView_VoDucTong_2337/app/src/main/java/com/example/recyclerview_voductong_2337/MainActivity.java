package com.example.recyclerview_voductong_2337;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<MyItem> items;
    MyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        items = new ArrayList<>();
        items.add(new MyItem("Bánh mì thịt", "Món ăn sáng phổ biến ở Việt Nam", R.drawable.banhmi));
        items.add(new MyItem("Phở bò", "Món ăn truyền thống thơm ngon", R.drawable.phobo));
        items.add(new MyItem("Cơm tấm", "Món ăn đặc trưng miền Nam", R.drawable.comtam));
        items.add(new MyItem("Bún chả", "Đặc sản Hà Nội nổi tiếng", R.drawable.buncha));

        adapter = new MyAdapter(this, items);
        recyclerView.setAdapter(adapter);
    }
}
