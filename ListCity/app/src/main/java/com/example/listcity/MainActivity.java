package com.example.listcity;

import android.os.Bundle;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView cityList;
    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> dataList;

    private Button btnAdd, btnDelete, btnConfirm;
    private EditText etCity;

    private int selectedPos = -1;

    // Only allow CONFIRM to add after ADD CITY is pressed
    private boolean addMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ "Other fix": stop edge-to-edge from pushing content off-screen / under system bars
        // (If your project had edge-to-edge enabled, this helps make layouts show normally.)
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        setContentView(R.layout.activity_main);

        // IDs MUST match your XML
        cityList = findViewById(R.id.city_list);
        btnAdd = findViewById(R.id.btnAdd);
        btnDelete = findViewById(R.id.btnDelete);
        btnConfirm = findViewById(R.id.btnConfirm);
        etCity = findViewById(R.id.etCity);

        // 🔥 If any of these are null, your XML IDs don’t match -> app will appear broken
        if (cityList == null || btnAdd == null || btnDelete == null || btnConfirm == null || etCity == null) {
            Toast.makeText(this, "XML IDs don't match MainActivity (check ids)", Toast.LENGTH_LONG).show();
            return; // prevents null crashes
        }

        // Start with input disabled until ADD CITY is pressed
        etCity.setEnabled(false);

        // Data + adapter
        dataList = new ArrayList<>();
        dataList.add("Islamabad");
        dataList.add("Rawalpindi");

        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        cityList.setAdapter(cityAdapter);

        // Tap to select
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPos = position;
            Toast.makeText(this, "Selected: " + dataList.get(position), Toast.LENGTH_SHORT).show();
        });

        // ADD CITY: enter add mode
        btnAdd.setOnClickListener(v -> {
            addMode = true;
            etCity.setEnabled(true);
            etCity.requestFocus();
            Toast.makeText(this, "Type a city name, then press CONFIRM", Toast.LENGTH_SHORT).show();
        });

        // CONFIRM: only adds if ADD CITY was pressed
        btnConfirm.setOnClickListener(v -> {
            if (!addMode) {
                Toast.makeText(this, "Press ADD CITY first", Toast.LENGTH_SHORT).show();
                return;
            }

            String newCity = etCity.getText().toString().trim();
            if (newCity.isEmpty()) {
                etCity.setError("Enter a city name");
                return;
            }

            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();

            etCity.setText("");
            etCity.setEnabled(false);
            addMode = false;
        });

        // DELETE CITY: remove selected
        btnDelete.setOnClickListener(v -> {
            if (selectedPos == -1) {
                Toast.makeText(this, "Tap a city first to select it", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedPos);
            cityAdapter.notifyDataSetChanged();
            selectedPos = -1;
        });
    }
}
