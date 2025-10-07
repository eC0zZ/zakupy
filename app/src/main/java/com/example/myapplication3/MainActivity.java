package com.example.myapplication3;

import android.graphics.pdf.models.ListItem;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication3.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> products;
    private ArrayAdapter<String> arrayAdapter;
    private String currentProduct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        products = new ArrayList<>();
        products.add("Mleko");
        products.add("Mąka");
        products.add("Jajo");
        ListView productList = findViewById(R.id.list);
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, products);
        productList.setAdapter(arrayAdapter);
        productList.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        // products.remove(position);
                        // arrayAdapter.notifyDataSetChanged();
                        // i zawiera indeks elementu z listy

                    }
                }
        );

        Button addButton = findViewById(R.id.addButton);
        addButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        EditText productName = findViewById(R.id.productName);
                        if (!productName.getText().toString().isEmpty()) {

                            products.add(productName.getText().toString());
                            arrayAdapter.notifyDataSetChanged();
                        }
                    }
                }
        );
    }
}