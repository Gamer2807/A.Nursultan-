package com.example.multiscreena;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DialogActivity extends AppCompatActivity {

    private RelativeLayout rootLayout;

    private final String[] colors = {"Красный", "Зелёный", "Синий", "Белый"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialog);

        rootLayout = findViewById(R.id.rootLayout);
        Button btnPick = findViewById(R.id.btnPick);

        btnPick.setOnClickListener(v -> showDialog());
    }

    private void showDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Выберите цвет");

        builder.setItems(colors, (dialog, which) -> {
            switch (which) {
                case 0:
                    rootLayout.setBackgroundColor(0xFFFF0000);
                    Toast.makeText(this, "Красный", Toast.LENGTH_SHORT).show();
                    break;
                case 1:
                    rootLayout.setBackgroundColor(0xFF00FF00);
                    Toast.makeText(this, "Зелёный", Toast.LENGTH_SHORT).show();
                    break;
                case 2:
                    rootLayout.setBackgroundColor(0xFF0000FF);
                    Toast.makeText(this, "Синий", Toast.LENGTH_SHORT).show();
                    break;
                default:
                    rootLayout.setBackgroundColor(0xFFFFFFFF);
                    Toast.makeText(this, "Белый", Toast.LENGTH_SHORT).show();
                    break;
            }
        });

        builder.setNegativeButton("Отмена", (d, w) -> d.dismiss());
        builder.show();
    }
}