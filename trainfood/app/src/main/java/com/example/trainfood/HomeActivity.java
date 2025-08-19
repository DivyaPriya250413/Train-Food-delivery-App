package com.example.trainfood;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    EditText editTextSearch;
    LinearLayout foodListLayout;

    // Sample food data (image + name)
    int[] foodImages = {R.drawable.biriyani, R.drawable.pizza, R.drawable.burger, R.drawable.samosa};
    String[] foodNames = {"Biryani", "Pizza", "Burger", "Samosa"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        editTextSearch = findViewById(R.id.editTextSearch);
        foodListLayout = findViewById(R.id.foodListLayout);

        loadFoodItems("");

        // Search functionality
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadFoodItems(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadFoodItems(String query) {
        foodListLayout.removeAllViews();

        for (int i = 0; i < foodNames.length; i++) {
            final String foodName = foodNames[i]; // Store as final
            final int foodImage = foodImages[i]; // Store as final

            if (foodName.toLowerCase().contains(query.toLowerCase())) {
                View foodView = getLayoutInflater().inflate(R.layout.food_item, foodListLayout, false);
                ImageView foodImageView = foodView.findViewById(R.id.foodImage);
                TextView foodNameView = foodView.findViewById(R.id.foodName);

                foodImageView.setImageResource(foodImage);
                foodNameView.setText(foodName);

                // Click on food item to open details
                foodView.setOnClickListener(v -> {
                    Intent intent = new Intent(HomeActivity.this, FoodDetailsActivity.class);
                    intent.putExtra("foodName", foodName);
                    intent.putExtra("foodImage", foodImage);
                    startActivity(intent);
                });

                foodListLayout.addView(foodView);
            }
        }
    }
}
