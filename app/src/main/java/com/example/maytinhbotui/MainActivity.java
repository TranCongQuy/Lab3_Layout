package com.example.maytinhbotui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private TextView tvHistory; // Khai báo thêm dòng lịch sử
    private String currentInput = "0";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isNewInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        tvHistory = findViewById(R.id.tvHistory); // Ánh xạ dòng lịch sử
    }

    public void onNumberClick(View view) {
        Button button = (Button) view;
        String numberStr = button.getText().toString();

        if (isNewInput) {
            currentInput = numberStr;
            isNewInput = false;
        } else {
            if (currentInput.equals("0") && !numberStr.equals(".")) {
                currentInput = numberStr;
            } else {
                currentInput += numberStr;
            }
        }
        tvDisplay.setText(currentInput);
    }

    public void onOperatorClick(View view) {
        Button button = (Button) view;
        operator = button.getText().toString();
        firstOperand = Double.parseDouble(currentInput);
        isNewInput = true;

        // Hiện phép tính lên dòng lịch sử (VD: 150 +)
        tvHistory.setText(formatNumber(firstOperand) + " " + operator);
    }

    public void onEqualClick(View view) {
        if (operator.isEmpty()) return;

        double secondOperand = Double.parseDouble(currentInput);
        double result = 0;

        // Lưu lại chuỗi lịch sử hoàn chỉnh trước khi tính (VD: 150 + 50)
        String historyStr = formatNumber(firstOperand) + " " + operator + " " + formatNumber(secondOperand);

        switch (operator) {
            case "+": result = firstOperand + secondOperand; break;
            case "-":
            case "−": result = firstOperand - secondOperand; break;
            case "*":
            case "×": result = firstOperand * secondOperand; break;
            case "/":
            case "÷":
                if (secondOperand == 0) {
                    tvDisplay.setText("Lỗi");
                    tvHistory.setText(historyStr + " =");
                    isNewInput = true;
                    return;
                }
                result = firstOperand / secondOperand;
                break;
        }

        currentInput = formatNumber(result);

        tvDisplay.setText(currentInput);
        tvHistory.setText(historyStr + " ="); // Cập nhật dòng lịch sử
        operator = "";
        isNewInput = true;
    }

    public void onClearClick(View view) {
        currentInput = "0";
        operator = "";
        firstOperand = 0;
        isNewInput = true;
        tvDisplay.setText("0");
        tvHistory.setText(""); // Xóa luôn lịch sử
    }

    public void onToggleSignClick(View view) {
        if (!currentInput.equals("0") && !currentInput.isEmpty()) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            tvDisplay.setText(currentInput);
        }
    }

    public void onPercentClick(View view) {
        if (!currentInput.equals("0") && !currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100;
            currentInput = String.valueOf(value);
            tvDisplay.setText(currentInput);
            isNewInput = true;
        }
    }

    // Hàm phụ trợ để xóa đuôi ".0" nếu là số nguyên (Giúp hiển thị 150 thay vì 150.0)
    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            return String.valueOf(number);
        }
    }
}