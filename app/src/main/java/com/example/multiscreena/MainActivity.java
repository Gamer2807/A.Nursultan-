package com.example.multiscreena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] items = {
            "Окно 2 (SecondActivity)",
            "Окно 3",
            "Окно 4",
            "Окно 5",
            "Диалог + фон (AlertDialog)",
            "Tabs + Swipe"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Class<?> target;

            switch (position) {
                case 0: target = SecondActivity.class; break;
                case 1: target = ThirdActivity.class; break;
                case 2: target = FourthActivity.class; break;
                case 3: target = FifthActivity.class; break;
                case 4: target = DialogActivity.class; break;
                default: target = TabsActivity.class; break;
            }

            Toast.makeText(this, "Вы выбрали: " + items[position], Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, target));
        });
    }
}