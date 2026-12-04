
package com.example.newnuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class DashboardActivity extends AppCompatActivity {

    Button cokeBtn, royalBtn, spriteBtn, pepsiBtn, viewOrderBtn;

    LinkedHashMap<String, Integer> selectedDrinks =
            new LinkedHashMap<>();

    final int PRICE = 25;

    final int DEFAULT_COLOR = Color.rgb(83, 100, 189);
    final int SELECTED_COLOR = Color.rgb(35, 150, 90);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        cokeBtn = findViewById(R.id.cokebttn);
        royalBtn = findViewById(R.id.royalbttn);
        spriteBtn = findViewById(R.id.spritebttn);
        pepsiBtn = findViewById(R.id.pepsibttn);
        viewOrderBtn = findViewById(R.id.vieworderbttn);

        cokeBtn.setOnClickListener(v ->
                toggleDrink("Coke", cokeBtn));

        royalBtn.setOnClickListener(v ->
                toggleDrink("Royal", royalBtn));

        spriteBtn.setOnClickListener(v ->
                toggleDrink("Sprite", spriteBtn));

        pepsiBtn.setOnClickListener(v ->
                toggleDrink("Pepsi", pepsiBtn));

        viewOrderBtn.setOnClickListener(v -> viewOrder());
    }

    private void toggleDrink(String drink, Button button) {

        if (selectedDrinks.containsKey(drink)) {

            selectedDrinks.remove(drink);

            button.setText(drink + " - ₱25");

            button.setBackgroundTintList(
                    ColorStateList.valueOf(DEFAULT_COLOR));

            Toast.makeText(this,
                    drink + " removed from order",
                    Toast.LENGTH_SHORT).show();

        } else {

            selectedDrinks.put(drink, 1);

            button.setText("✓ " + drink + " - ₱25");

            button.setBackgroundTintList(
                    ColorStateList.valueOf(SELECTED_COLOR));

            Toast.makeText(this,
                    drink + " added to order",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void viewOrder() {

        if (selectedDrinks.isEmpty()) {

            Toast.makeText(this,
                    "Please select at least one drink!",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        ArrayList<String> drinkList = new ArrayList<>();

        int total = 0;

        for (String drink : selectedDrinks.keySet()) {

            int quantity = selectedDrinks.get(drink);

            drinkList.add(drink + " x " + quantity);

            total += quantity * PRICE;
        }

        Intent intent = new Intent(
                DashboardActivity.this,
                OrderActivity.class
        );

        intent.putStringArrayListExtra("selectedDrinks", drinkList);
        intent.putExtra("totalPrice", total);

        startActivity(intent);
    }
}
