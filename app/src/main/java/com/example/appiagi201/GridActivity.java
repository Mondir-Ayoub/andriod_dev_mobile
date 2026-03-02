package com.example.appiagi201;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashMap;


public class GridActivity extends AppCompatActivity {

    GridView gridView;
    Button btn;

    String[] countries = {
            "France","Germany","Italy","Spain","USA",
            "Canada","China","Japan","India","Morocco",
            "Egypt","Turkey","Brazil","Australia","Russia",
            "France","Germany","Italy","Spain","USA",
            "Canada","China","Japan","India","Morocco",
            "Egypt","Turkey","Brazil","Australia","Russia"
    };

    int[] images = {
            R.drawable.i0,
            R.drawable.i1,
            R.drawable.i2,
            R.drawable.i3,
            R.drawable.i4,
            R.drawable.i5,
            R.drawable.i6,
            R.drawable.i7,
            R.drawable.i8,
            R.drawable.i9,
            R.drawable.i0,
            R.drawable.i1,
            R.drawable.i2,
            R.drawable.i3,
            R.drawable.i4,
            R.drawable.i0,
            R.drawable.i1,
            R.drawable.i2,
            R.drawable.i3,
            R.drawable.i4,
            R.drawable.i5,
            R.drawable.i6,
            R.drawable.i7,
            R.drawable.i8,
            R.drawable.i9,
            R.drawable.i0,
            R.drawable.i1,
            R.drawable.i2,
            R.drawable.i3,
            R.drawable.i4
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        gridView = findViewById(R.id.gridViewCountries);

        ArrayList<HashMap<String,Object>> list = new ArrayList<>();

        for(int i = 0; i < countries.length; i++){
            HashMap<String,Object> map = new HashMap<>();
            map.put("name", countries[i]);
            map.put("image", images[i]);
            list.add(map);
        }

        SimpleAdapter adapter = new SimpleAdapter(
                this,
                list,
                R.layout.item_country,
                new String[]{"name","image"},
                new int[]{R.id.textCountry, R.id.imageCountry}
        );

        btn=findViewById(R.id.btn__back);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(this,
                    "Pays sélectionné : " + countries[position],
                    Toast.LENGTH_SHORT).show();
        });
    }
}