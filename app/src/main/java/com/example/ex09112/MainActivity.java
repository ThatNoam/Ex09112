package com.example.ex09112;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.ex09112.Menus.MainMenu;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MainMenu.inflate(getMenuInflater(), menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        String op = MainMenu.getOperation(item);
        if (op == null) {
            return super.onOptionsItemSelected(item);
        }

        if (op.equals("C")) {
            etNum1.setText("");
            etNum2.setText("");
            tvResult.setText("");
            return true;
        }

        String text1 = etNum1.getText().toString().trim();
        String text2 = etNum2.getText().toString().trim();
        if (text1.isEmpty() || text2.isEmpty()) {
            Toast.makeText(this, "fill both fields", Toast.LENGTH_SHORT).show();
            return true;
        }

        double a, b;
        try {
            a = Double.parseDouble(text1);
            b = Double.parseDouble(text2);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "enter numbers only", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (Double.isNaN(a) || Double.isInfinite(a) || Double.isNaN(b) || Double.isInfinite(b)) {
            Toast.makeText(this, "enter numbers only", Toast.LENGTH_SHORT).show();
            return true;
        }

        double result;
        if (op.equals("+")) {
            result = a + b;
        } else if (op.equals("-")) {
            result = a - b;
        } else if (op.equals("*")) {
            result = a * b;
        } else {
            if (b == 0) {
                Toast.makeText(this, "cannot divide by 0", Toast.LENGTH_SHORT).show();
                return true;
            }
            result = a / b;
        }

        if (Double.isNaN(result) || Double.isInfinite(result)) {
            Toast.makeText(this, "result is out of range", Toast.LENGTH_SHORT).show();
            return true;
        }

        tvResult.setText(text1 + " " + op + " " + text2 + " = " + formatResult(result));
        return true;
    }

    String formatResult(double r) {
        if (r == Math.floor(r) && Math.abs(r) < 1e15) {
            return String.valueOf((long) r);
        }
        return String.valueOf(r);
    }
}