package com.example.a2hw_3;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity2 extends AppCompatActivity {

    private Spinner spinner;
    private MaterialButton materialButton;
    private ImageButton SetColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        TextView textResult = findViewById(R.id.textResult);
        String result = getIntent().getStringExtra("result");
        if (result != null) {
            textResult.setText(result);
        }

        SetColor = findViewById(R.id.SetColor);
        materialButton = findViewById(R.id.materialButton);
        spinner = findViewById(R.id.spinner);

        materialButton.setOnClickListener(v -> spinner.performClick());

        SetColor.setOnClickListener(new View.OnClickListener() {
            private boolean isChanged = false;

            @Override
            public void onClick(View v) {
                if (isChanged) {
                    SetColor.setImageResource(R.drawable.favorite);
                } else {
                    SetColor.setImageResource(R.drawable.ic_heart);
                }
                isChanged = !isChanged;
                SetColor.requestLayout();
            }
        });

        materialButton.setOnClickListener(v -> finishAffinity());

        String[] options = {"Type", "Опция 2", "Опция 3"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                options
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);



    }
}