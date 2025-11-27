package com.example.a29pzkasheutoks22241;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

public class MainActivity extends Activity {

    private GridView gridView;
    private MemoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);

        // Массив с ID картинок (каждая картинка по 2 раза)
        int[] cardImages = {
                R.drawable.card1, R.drawable.card1,
                R.drawable.card2, R.drawable.card2,
                R.drawable.card3, R.drawable.card3,
                R.drawable.card4, R.drawable.card4,
                R.drawable.card5, R.drawable.card5,
                R.drawable.card6, R.drawable.card6,
                R.drawable.card7, R.drawable.card7,
                R.drawable.card8, R.drawable.card8
        };

        adapter = new MemoryAdapter(this, cardImages);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                adapter.cardClicked(position);
            }
        });
    }
}
