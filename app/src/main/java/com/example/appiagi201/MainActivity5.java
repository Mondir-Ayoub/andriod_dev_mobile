package com.example.appiagi201;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {
    ImageView img1;
    ImageView img2;
    MediaPlayer media=  new MediaPlayer();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        img1=findViewById(R.id.img_view_cat);
        img2=findViewById(R.id.img_view_dog);
        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(media.isPlaying()){media.stop();};
                MediaPlayer media= MediaPlayer.create(getApplicationContext(),R.raw.chat);
                media.start();
                Toast.makeText(getApplicationContext(),"cc chat ",Toast.LENGTH_LONG).show();

            }
        });

        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(media.isPlaying()){media.stop();};
                MediaPlayer media= MediaPlayer.create(getApplicationContext(),R.raw.chien);
                media.start();
                Toast.makeText(getApplicationContext(),"cc chien ",Toast.LENGTH_LONG).show();

            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}