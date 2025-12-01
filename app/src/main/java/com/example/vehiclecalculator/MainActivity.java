package com.example.vehiclecalculator;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText inVehiclePrice, inDownPayment, inLoanPeriod, inInterestRate;
    TextView ouLoanAmount, ouTotalInterest, ouTotalPayment, ouMonthlyPayment;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Connect UI elements
        inVehiclePrice = findViewById(R.id.inVehiclePrice);
        inDownPayment = findViewById(R.id.inDownPayment);
        inLoanPeriod = findViewById(R.id.inLoanPeriod);
        inInterestRate = findViewById(R.id.inInterestRate);

        ouLoanAmount = findViewById(R.id.ouLoanAmount);
        ouTotalInterest = findViewById(R.id.ouTotalInterest);
        ouTotalPayment = findViewById(R.id.ouTotalPayment);
        ouMonthlyPayment = findViewById(R.id.ouMonthlyPayment);

        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            try {
                double price = Double.parseDouble(inVehiclePrice.getText().toString());
                double down = Double.parseDouble(inDownPayment.getText().toString());
                double period = Double.parseDouble(inLoanPeriod.getText().toString());
                double rate = Double.parseDouble(inInterestRate.getText().toString());

                double loanAmount = price - down;
                double totalInterest = loanAmount * (rate / 100) * period;
                double totalPayment = loanAmount + totalInterest;
                double monthlyPayment = totalPayment / (period * 12);

                ouLoanAmount.setText("Loan Amount: RM" + String.format("%.2f", loanAmount));
                ouTotalInterest.setText("Total Interest: RM" + String.format("%.2f", totalInterest));
                ouTotalPayment.setText("Total Payment: RM" + String.format("%.2f", totalPayment));
                ouMonthlyPayment.setText("Monthly Payment: RM" + String.format("%.2f", monthlyPayment));
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Please enter all values correctly!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_home) {
            Toast.makeText(this, "You are on Home Page", Toast.LENGTH_SHORT).show();
            return true;
        } else if (item.getItemId() == R.id.menu_about) {
            startActivity(new Intent(MainActivity.this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
