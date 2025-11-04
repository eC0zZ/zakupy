package com.example.myapplication3;

import android.graphics.Color;
import android.graphics.Paint;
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

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Produkt> products;
    private ArrayAdapter<Produkt> arrayAdapter;
    private String currentProduct;

    private EditText produkt;
    private double suma;

    private TextView sumaCen;

    public double obliczSume(ArrayList<Produkt> produkty){
        suma = 0;
        for(int i = 0; i<produkty.size(); i++){
            if(!produkty.get(i).isJestSkreslone()){

                suma += produkty.get(i).getCena();
            }


        }
        return suma;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sumaCen = findViewById(R.id.sumaCen);


        products = new ArrayList<>();
        products.add(new Produkt("mleko", 3.5));
        products.add(new Produkt("mąka", 5.3));
        products.add(new Produkt("jajko", 4.2));
        ListView productList = findViewById(R.id.list);
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, products);
        productList.setAdapter(arrayAdapter);
        productList.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        // products.remove(position);
                        // view.setBackgroundColor(Color.GREEN);

                        if(products.get(position).isJestSkreslone()){
                            products.get(position).setJestSkreslone(false);
                        }
                        else{
                            products.get(position).setJestSkreslone(true);
                        }


                        TextView textView = (TextView)view;
                        if(textView.getPaintFlags() == Paint.STRIKE_THRU_TEXT_FLAG){
                            textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
                        }
                        else{
                            textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                        }
                        arrayAdapter.notifyDataSetChanged();
                        sumaCen.setText("Cena wszystkiego: " + obliczSume(products));
                    }
                }
        );

        Button addButton = findViewById(R.id.addButton);
        EditText editTextCena = findViewById(R.id.editTextNumberDecimal);
        addButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        EditText productName = findViewById(R.id.productName);
                        String produkt = productName.getText().toString();
                        double cena = Double.parseDouble(editTextCena.getText().toString());
                        // products.add(productName.getText().toString());
                        products.add(new Produkt(produkt, cena));
                        arrayAdapter.notifyDataSetChanged();
                        sumaCen.setText("Cena wszystkiego: " + obliczSume(products));
                    }
                }
        );

        sumaCen.setText("Cena wszystkiego: " + obliczSume(products));
    }
}