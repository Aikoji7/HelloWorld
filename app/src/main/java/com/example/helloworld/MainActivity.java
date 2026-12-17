package com.example.helloworld;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//Code for revertg

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle SavedInstanceState) {
        super.onCreate(SavedInstanceState);
        setContentView(R.layout.activity_main);

        View MainLayout = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(MainLayout, (CurrentView, WindowInsets) -> {
            Insets SystemBars = WindowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            CurrentView.setPadding(SystemBars.left, SystemBars.top, SystemBars.right, SystemBars.bottom);
            return WindowInsets;
        });

        TextView MessageText = findViewById(R.id.MessageText);
        Button ChangeTextButton = findViewById(R.id.ChangeTextButton);

        ChangeTextButton.setOnClickListener(ClickedView -> MessageText.setText("Button clicked!"));

        Button ChangeColorButton = findViewById(R.id.ChangeColorButton);
        ChangeColorButton.setOnClickListener(ClickedView -> MessageText.setTextColor(Color.RED));
    }
}