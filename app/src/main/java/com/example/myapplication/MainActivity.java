package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView result;
    private TextView firstParameter;
    private TextView secondParameter;
    private TextView operator;
    private Button plusButton;
    private Button minusButton;
    private Button divisionButton;
    private Button multiplicationButton;
    private Button clearButton;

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

        plusButton = findViewById(R.id.plusButton);
        minusButton = findViewById(R.id.minusButton);
        divisionButton = findViewById(R.id.divisionButton);
        multiplicationButton = findViewById(R.id.multiplicationButton);
        clearButton = findViewById(R.id.clearButton);
        result = findViewById(R.id.result);
        firstParameter = findViewById(R.id.firstParameter);
        secondParameter = findViewById(R.id.secondParameter);
        operator = findViewById(R.id.operator);

        plusButton.setOnClickListener(v -> calculate("+"));
        minusButton.setOnClickListener(v -> calculate("-"));
        multiplicationButton.setOnClickListener(v -> calculate("*"));
        divisionButton.setOnClickListener(v -> calculate("/"));
        clearButton.setOnClickListener(v -> clearFields());
    }

    private void calculate(String op) {
        String firstText = firstParameter.getText().toString();
        String secondText = secondParameter.getText().toString();


        if (firstText.isEmpty() || secondText.isEmpty()) {
            result.setText("Введите оба числа");
            return;
        }

        try {
            double a = Double.parseDouble(firstText);
            double b = Double.parseDouble(secondText);
            double res = 0;

            switch (op) {
                case "+":
                    res = a + b;
                    break;
                case "-":
                    res = a - b;
                    break;
                case "*":
                    res = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        result.setText("Деление на 0!");
                        return;
                    }
                    res = a / b;
                    break;
            }
            operator.setText(op);
            result.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            result.setText("Ошибка ввода");
        }

    }

    private void clearFields() {
        firstParameter.setText("");
        secondParameter.setText("");
        result.setText("");
    }
}