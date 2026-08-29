package com.example.p00115;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.p00115.R;

public class MainActivity extends AppCompatActivity {

    // Переменные для дисплея
    private TextView tvExpression;
    private TextView tvResult;

    // Переменные для логики калькулятора
    private String currentNumber = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isNewOperation = true;
    private boolean hasDecimal = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actiity_laba1);

        // Инициализация элементов интерфейса
        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        // Настройка кнопок цифр
        setupNumberButtons();

        // Настройка кнопок операций
        setupOperatorButtons();

        // Настройка дополнительных кнопок
        setupSpecialButtons();
    }

    // Настройка кнопок цифр (0-9)
    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int i = 0; i < numberButtonIds.length; i++) {
            Button btn = findViewById(numberButtonIds[i]);
            final String number = String.valueOf(i);

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onNumberClick(number);
                }
            });
        }
    }

    // Настройка кнопок операций (+, -, ×, ÷)
    private void setupOperatorButtons() {
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSubtract = findViewById(R.id.btnSubtract);
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDivide = findViewById(R.id.btnDivide);

        btnAdd.setOnClickListener(v -> onOperatorClick("+"));
        btnSubtract.setOnClickListener(v -> onOperatorClick("−"));
        btnMultiply.setOnClickListener(v -> onOperatorClick("×"));
        btnDivide.setOnClickListener(v -> onOperatorClick("÷"));
    }

    // Настройка специальных кнопок
    private void setupSpecialButtons() {
        // Кнопка очистки
        findViewById(R.id.btnClear).setOnClickListener(v -> onClearClick());

        // Кнопка удаления последнего символа
        findViewById(R.id.btnBackspace).setOnClickListener(v -> onBackspaceClick());

        // Кнопка процента
        findViewById(R.id.btnPercent).setOnClickListener(v -> onPercentClick());

        // Кнопка смены знака
        findViewById(R.id.btnPlusMinus).setOnClickListener(v -> onPlusMinusClick());

        // Кнопка десятичной точки
        findViewById(R.id.btnDot).setOnClickListener(v -> onDotClick());

        // Кнопка равно
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEqualsClick());
    }

    // Обработка нажатия цифры
    private void onNumberClick(String number) {
        if (isNewOperation) {
            currentNumber = number;
            isNewOperation = false;
        } else {
            currentNumber += number;
        }

        tvResult.setText(currentNumber);
    }

    // Обработка нажатия операции
    private void onOperatorClick(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) {
                // Если уже есть операция, вычисляем результат
                onEqualsClick();
            } else {
                firstOperand = Double.parseDouble(currentNumber);
            }

            operator = op;
            tvExpression.setText(formatNumber(firstOperand) + " " + operator);
            isNewOperation = true;
            hasDecimal = false;
        }
    }

    // Обработка нажатия кнопки равно
    private void onEqualsClick() {
        if (!operator.isEmpty() && !currentNumber.isEmpty()) {
            double secondOperand = Double.parseDouble(currentNumber);
            double result = calculate(firstOperand, secondOperand, operator);

            // Отображаем полное выражение
            tvExpression.setText(formatNumber(firstOperand) + " " + operator + " " + formatNumber(secondOperand) + " =");

            // Отображаем результат
            tvResult.setText(formatNumber(result));

            // Подготавливаем для следующей операции
            currentNumber = String.valueOf(result);
            firstOperand = result;
            operator = "";
            isNewOperation = true;
            hasDecimal = false;
        }
    }

    // Вычисление результата
    private double calculate(double operand1, double operand2, String operation) {
        switch (operation) {
            case "+":
                return operand1 + operand2;
            case "−":
                return operand1 - operand2;
            case "×":
                return operand1 * operand2;
            case "÷":
                if (operand2 == 0) {
                    return 0; // Обработка деления на ноль
                }
                return operand1 / operand2;
            default:
                return operand2;
        }
    }

    // Форматирование числа (убираем .0 для целых чисел)
    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            return String.valueOf(number);
        }
    }

    // Очистка всех данных
    private void onClearClick() {
        currentNumber = "";
        operator = "";
        firstOperand = 0;
        isNewOperation = true;
        hasDecimal = false;

        tvExpression.setText("");
        tvResult.setText("0");
    }

    // Удаление последнего символа
    private void onBackspaceClick() {
        if (!currentNumber.isEmpty()) {
            currentNumber = currentNumber.substring(0, currentNumber.length() - 1);

            if (currentNumber.isEmpty()) {
                tvResult.setText("0");
            } else {
                tvResult.setText(currentNumber);
            }
        }
    }

    // Процент
    private void onPercentClick() {
        if (!currentNumber.isEmpty()) {
            double number = Double.parseDouble(currentNumber);
            number = number / 100;
            currentNumber = String.valueOf(number);
            tvResult.setText(formatNumber(number));
        }
    }

    // Смена знака (+/-)
    private void onPlusMinusClick() {
        if (!currentNumber.isEmpty()) {
            if (currentNumber.startsWith("-")) {
                currentNumber = currentNumber.substring(1);
            } else {
                currentNumber = "-" + currentNumber;
            }
            tvResult.setText(currentNumber);
        }
    }

    // Десятичная точка
    private void onDotClick() {
        if (isNewOperation) {
            currentNumber = "0.";
            isNewOperation = false;
            hasDecimal = true;
            tvResult.setText(currentNumber);
        } else if (!hasDecimal) {
            currentNumber += ".";
            hasDecimal = true;
            tvResult.setText(currentNumber);
        }
    }
}