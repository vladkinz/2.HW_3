package com.example.a2hw_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageButton setting;
    private TextView resultTextView;
    private String currentInput = "";
    private String previousInput = "";
    private String currentOperation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);
        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        Button button4 = findViewById(R.id.button4);
        Button button5 = findViewById(R.id.button5);
        Button button6 = findViewById(R.id.button6);
        Button button7 = findViewById(R.id.button7);
        Button button8 = findViewById(R.id.button8);
        Button button9 = findViewById(R.id.button9);
        Button button0 = findViewById(R.id.button0);
        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMult);
        Button buttonDivision = findViewById(R.id.buttonDiv);
        Button buttonEquals = findViewById(R.id.buttonEquals);
        Button buttonAC = findViewById(R.id.buttonAC);
        Button buttonPlusMinus = findViewById(R.id.buttonPlusMinus);
        Button buttonPercent = findViewById(R.id.buttonPercent);
        Button buttonDot = findViewById(R.id.buttonDot);

        setting = findViewById(R.id.setting);
        setting.setVisibility(View.GONE);

        button1.setOnClickListener(v -> appendToInput("1"));
        button2.setOnClickListener(v -> appendToInput("2"));
        button3.setOnClickListener(v -> appendToInput("3"));
        button4.setOnClickListener(v -> appendToInput("4"));
        button5.setOnClickListener(v -> appendToInput("5"));
        button6.setOnClickListener(v -> appendToInput("6"));
        button7.setOnClickListener(v -> appendToInput("7"));
        button8.setOnClickListener(v -> appendToInput("8"));
        button9.setOnClickListener(v -> appendToInput("9"));
        button0.setOnClickListener(v -> appendToInput("0"));
        buttonPlus.setOnClickListener(v -> setOperation("+"));
        buttonMinus.setOnClickListener(v -> setOperation("-"));
        buttonMultiply.setOnClickListener(v -> setOperation("×"));
        buttonDivision.setOnClickListener(v -> setOperation("÷"));
        buttonEquals.setOnClickListener(v -> {
            setting.setVisibility(View.VISIBLE);
            calculateResult(); // просто вычисляем, не возвращаем
        });
        buttonAC.setOnClickListener(v -> clear());
        buttonPlusMinus.setOnClickListener(v -> plusNaMinus());
        buttonPercent.setOnClickListener(v -> calculatePercent());
        buttonDot.setOnClickListener(v -> dot());

        // 🟢 Открываем второе активити только при нажатии на кнопку setting
        setting.setOnClickListener(v -> {
            String result = resultTextView.getText().toString(); // берём текст прямо из поля результата
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("result", result);
            startActivity(intent);
        });
    }

    private void appendToInput(String value) {
        currentInput += value;
        resultTextView.setText(currentInput);
    }

    private void setOperation(String operation) {
        if (!currentInput.isEmpty()) {
            previousInput = currentInput;
            currentInput = "";
            currentOperation = operation;
        }
    }

    // 🧮 метод теперь возвращает строку результата
    private void calculateResult() {
        if (!previousInput.isEmpty() && !currentInput.isEmpty()) {
            double num1 = Double.parseDouble(previousInput);
            double num2 = Double.parseDouble(currentInput);
            double result = 0;

            switch (currentOperation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                case "÷":
                    if (num2 != 0) result = num1 / num2;
                    break;
            }

            resultTextView.setText(String.valueOf(result));
            currentInput = String.valueOf(result);
            previousInput = "";
            currentOperation = "";
        }
    }

    private void clear() {
        currentInput = "";
        previousInput = "";
        currentOperation = "";
        resultTextView.setText("0");
        setting.setVisibility(View.GONE); // прячем кнопку при очистке
    }

    private void plusNaMinus() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = -value;
            currentInput = String.valueOf(value);
            resultTextView.setText(currentInput);
        }
    }

    private void calculatePercent() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100;
            currentInput = String.valueOf(value);
            resultTextView.setText(currentInput);
        }
    }

    private void dot() {
        if (!currentInput.contains(".")) {
            currentInput += ".";
            resultTextView.setText(currentInput);
        }
    }
}
