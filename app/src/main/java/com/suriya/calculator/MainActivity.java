package com.suriya.calculator;
// Task 3 Completed!


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = 0;
    private boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // Find and bind all buttons to our click listener
        int[] buttonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide,
                R.id.btnC, R.id.btnEquals
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View view) {
        Button button = (Button) view;
        String buttonText = button.getText().toString();

        switch (buttonText) {
            case "C":
                // Clear everything
                currentInput = "";
                operator = "";
                firstValue = 0;
                isOperatorClicked = false;
                tvDisplay.setText("0");
                break;

            case "+":
            case "-":
            case "*":
            case "/":
                // Store the first number and the operation symbol chosen
                if (!currentInput.isEmpty()) {
                    firstValue = Double.parseDouble(currentInput);
                    operator = buttonText;
                    isOperatorClicked = true;
                }
                break;

            case "=":
                // Calculate the final answer
                if (!currentInput.isEmpty() && !operator.isEmpty()) {
                    double secondValue = Double.parseDouble(currentInput);
                    double result = 0;

                    switch (operator) {
                        case "+": result = firstValue + secondValue; break;
                        case "-": result = firstValue - secondValue; break;
                        case "*": result = firstValue * secondValue; break;
                        case "/":
                            if (secondValue != 0) {
                                result = firstValue / secondValue;
                            } else {
                                tvDisplay.setText("Error");
                                return;
                            }
                            break;
                    }

                    // Display result nicely (strip decimal if it's a whole number)
                    if (result % 1 == 0) {
                        tvDisplay.setText(String.valueOf((int) result));
                    } else {
                        tvDisplay.setText(String.valueOf(result));
                    }

                    currentInput = String.valueOf(result);
                    operator = "";
                }
                break;

            default:
                // Number button clicked
                if (isOperatorClicked) {
                    currentInput = ""; // Clear screen for the second number entry
                    isOperatorClicked = false;
                }
                if (currentInput.equals("0")) {
                    currentInput = buttonText;
                } else {
                    currentInput += buttonText;
                }
                tvDisplay.setText(currentInput);
                break;
        }
    }
}