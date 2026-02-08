package com.aegetunc.basiccalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText number1Text;
    private EditText number2Text;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        number1Text = findViewById(R.id.inputNum1);
        number2Text = findViewById(R.id.inputNum2);
        resultText = findViewById(R.id.resulttxtview);
    }

    public boolean isInputEmpty() {
        if (number1Text.getText().toString().matches("") || number2Text.getText().toString().matches("")) {
            resultText.setText("Please enter number in required fields");
            return true;
        }
        return false;
    }

    public void sum(View view) {
        if (isInputEmpty()) return;
        int number1 = Integer.parseInt(number1Text.getText().toString());
        int number2 = Integer.parseInt(number2Text.getText().toString());
        int result = number1 + number2;
        resultText.setText("Result: " + result);
    }

    public void substract(View view) {
        if (isInputEmpty()) return;
        int number1 = Integer.parseInt(number1Text.getText().toString());
        int number2 = Integer.parseInt(number2Text.getText().toString());
        int result = number1 - number2;
        resultText.setText("Result: " + result);
    }

    public void multiply(View view) {
        if (isInputEmpty()) return;
        int number1 = Integer.parseInt(number1Text.getText().toString());
        int number2 = Integer.parseInt(number2Text.getText().toString());
        int result = number1 * number2;
        resultText.setText("Result: " + result);
    }

    public void divide(View view) {
        if (isInputEmpty()) return;
        int number1 = Integer.parseInt(number1Text.getText().toString());
        int number2 = Integer.parseInt(number2Text.getText().toString());
        if (number2 == 0) {
            resultText.setText("Divisor cannot be zero");
        } else {
            int result = number1 / number2;
            resultText.setText("Result: " + result);
        }
    }
}