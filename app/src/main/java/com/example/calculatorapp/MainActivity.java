package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText number1, number2;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов интерфейса
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        result = findViewById(R.id.result);

        // Настройка обработчиков нажатий кнопок
        findViewById(R.id.addButton).setOnClickListener(v -> performOperation(Operation.ADD));
        findViewById(R.id.subtractButton).setOnClickListener(v -> performOperation(Operation.SUBTRACT));
        findViewById(R.id.multiplyButton).setOnClickListener(v -> performOperation(Operation.MULTIPLY));
        findViewById(R.id.divideButton).setOnClickListener(v -> performOperation(Operation.DIVIDE));
    }

    // Перечисление операций
    private enum Operation { ADD, SUBTRACT, MULTIPLY, DIVIDE }

    private void performOperation(Operation operation) {
        // Проверка ввода
        if (!validateInput()) {
            return;
        }

        double num1 = Double.parseDouble(number1.getText().toString());
        double num2 = Double.parseDouble(number2.getText().toString());
        double res;

        try {
            switch (operation) {
                case ADD:
                    res = num1 + num2;
                    break;
                case SUBTRACT:
                    res = num1 - num2;
                    break;
                case MULTIPLY:
                    res = num1 * num2;
                    break;
                case DIVIDE:
                    if (num2 == 0) {
                        showError("Cannot divide by zero");
                        return;
                    }
                    res = num1 / num2;
                    break;
                default:
                    return;
            }

            // Форматирование результата до 2 знаков после запятой
            String formattedResult = String.format("Result: %.2f", res);
            result.setText(formattedResult);
        } catch (Exception e) {
            showError("Calculation error: " + e.getMessage());
        }
    }

    // Валидация ввода
    private boolean validateInput() {
        String input1 = number1.getText().toString().trim();
        String input2 = number2.getText().toString().trim();

        if (input1.isEmpty() || input2.isEmpty()) {
            showError("Please enter both numbers");
            return false;
        }

        try {
            Double.parseDouble(input1);
            Double.parseDouble(input2);
            return true;
        } catch (NumberFormatException e) {
            showError("Please enter valid numbers");
            return false;
        }
    }

    // Вывод ошибок
    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        result.setText("Result: Error");
    }
}
