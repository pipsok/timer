package com.example.timerstartstop;

import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private int sekundy = 0;
    private TextView textView;
    private boolean czyDziala = false;
    private Button start;
    private Button stop;
    private Button reset;
    private Button zapisz;
    ArrayList<String> arrayListCzasy = new ArrayList<>();
    ArrayAdapter<String> arrayAdapter;
    ListView listView;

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
        textView = findViewById(R.id.textViewCzas);
        start = findViewById(R.id.buttonStart);
        stop = findViewById(R.id.buttonStop);
        reset = findViewById(R.id.buttonReset);
        zapisz = findViewById(R.id.buttonZapisz);
        listView = findViewById(R.id.listViewCzas);
        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, arrayListCzasy);
        listView.setAdapter(arrayAdapter);
        Handler handler = new Handler();
        handler.post(new Runnable() {
            @Override
            public void run() {
                if (czyDziala) {
                    sekundy++;
                    textView.setText(wyswietlCzas(sekundy));
                }

                handler.postDelayed(this,1000);
            }
        });
        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                czyDziala = true;
            }
        });
        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                czyDziala = false;
            }
        });
        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sekundy = 0;
                textView.setText(wyswietlCzas(sekundy));

            }
        });
        zapisz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                arrayListCzasy.add(wyswietlCzas(sekundy));
                arrayAdapter.notifyDataSetChanged();
            }
        });

    }
    private String wyswietlCzas (int ile){
        int sekundy = ile%60;
        int minuty = (ile/60)%60;
        int godziny = ile/3600;
        return String.format("%02d:%02d:%02d", godziny, minuty, sekundy);
    }
}