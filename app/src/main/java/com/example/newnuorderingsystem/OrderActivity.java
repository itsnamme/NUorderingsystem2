
package com.example.newnuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    LinearLayout orderItems;
    TextView totalPrice;
    Button shareOrder, backToMenu;

    ArrayList<String> drinks;
    int total;

    final int PRICE = 25;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        orderItems = findViewById(R.id.orderItems);
        totalPrice = findViewById(R.id.totalPrice);
        shareOrder = findViewById(R.id.shareOrder);
        backToMenu = findViewById(R.id.backToMenu);

        drinks = getIntent().getStringArrayListExtra("selectedDrinks");
        total = getIntent().getIntExtra("totalPrice", 0);

        if (drinks != null) {
            for (String drink : drinks) {
                addOrderItem(drink);
            }
        }

        totalPrice.setText("Total: ₱" + total);

        shareOrder.setOnClickListener(v -> shareOrderDetails());

        backToMenu.setOnClickListener(v -> {
            finish();
        });
    }

    private void addOrderItem(String drinkInfo) {

        String[] parts = drinkInfo.split(" x ");

        String drinkName = parts[0];
        int quantity = Integer.parseInt(parts[1]);

        int imageResource;

        switch (drinkName) {

            case "Coke":
                imageResource = R.drawable.cokelogo;
                break;

            case "Royal":
                imageResource = R.drawable.royallogo;
                break;

            case "Sprite":
                imageResource = R.drawable.spritelogo;
                break;

            case "Pepsi":
                imageResource = R.drawable.pepsilogo;
                break;

            default:
                return;
        }

        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.HORIZONTAL);
        itemLayout.setGravity(Gravity.CENTER_VERTICAL);
        itemLayout.setPadding(10, 10, 10, 10);

        LinearLayout.LayoutParams itemParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        itemParams.bottomMargin = dpToPx(12);
        itemLayout.setLayoutParams(itemParams);

        ImageView drinkImage = new ImageView(this);
        drinkImage.setImageResource(imageResource);
        drinkImage.setScaleType(ImageView.ScaleType.FIT_CENTER);

        LinearLayout.LayoutParams imageParams =
                new LinearLayout.LayoutParams(
                        dpToPx(110),
                        dpToPx(110)
                );

        drinkImage.setLayoutParams(imageParams);

        TextView drinkText = new TextView(this);

        drinkText.setText(
                drinkName + " x " + quantity +
                        "\nPrice: ₱" + PRICE
        );

        drinkText.setTextSize(18);
        drinkText.setTextColor(
                android.graphics.Color.BLACK
        );

        drinkText.setPadding(dpToPx(20), 0, 0, 0);

        itemLayout.addView(drinkImage);
        itemLayout.addView(drinkText);

        orderItems.addView(itemLayout);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density);
    }

    // Share order
    private void shareOrderDetails() {

        StringBuilder message = new StringBuilder();

        message.append("NU ORDERING SYSTEM\n");
        message.append("Customer: Student\n\n");
        message.append("ORDER SUMMARY\n\n");

        if (drinks != null) {

            for (String drink : drinks) {

                String[] parts = drink.split(" x ");

                String name = parts[0];
                int quantity = Integer.parseInt(parts[1]);

                message.append(name)
                        .append(" x ")
                        .append(quantity)
                        .append("\nPrice: ₱")
                        .append(PRICE)
                        .append("\n\n");
            }
        }

        message.append("Total: ₱").append(total);

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message.toString());

        startActivity(
                Intent.createChooser(shareIntent, "Share Order")
        );
    }
}
