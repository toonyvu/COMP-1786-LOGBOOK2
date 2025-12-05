package com.example.imageselector;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    //STORING THE IMAGES IN A RESOURCE ARRAY.
    int[] images = {R.drawable.bf6e296386c67b027cd3d234e3c6efa4, R.drawable.c04117088d438fb71c328fc68086ade9,
    R.drawable.bruh, R.drawable.g85a0ea2510d8c86db1669c415bc88a2a};
    //DEFAULT STARTING IMAGE IS THE FIRST IN THE ARRAY.
    int currentIndex = 0;


    //DEFINING THE ELEMENTS IN THE LAYOUT
    ImageView imageView;
    Button btnNext, btnPrev;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //FIND THE ELEMENTS USING FINDVIEWBYID
        imageView = findViewById(R.id.imageView);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);

        //SET THE IMAGE IMAGEVIEW TO THE CURRENT IMAGE INDEX OF THE ARRAY.
        imageView.setImageResource(images[currentIndex]);

        // IF NEXT BUTTON IS CLICKED, ADD ONE TO THE INDEX AND SET THE IMAGE TO THE NEW IMAGE.
        // IF INDEX IS OUT OF BOUNDS (4 > 3), MODULO BY THE LENGTH OF THE ARRAY TO WRAP AROUND.
        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImageResource(images[currentIndex]);
        });

        // IF PREVIOUS BUTTON IS CLICKED, SUBTRACT ONE FROM THE INDEX AND SET THE IMAGE TO THE NEW IMAGE.
        // If INDEX IS OUT OF BOUNDS (-1 < 0), ADD LENGTH OF ARRAY (VALUE ALWAYS 1 SMALLER THAN LENGTH, MODULO WILL WRAP TO LAST ELEMENT).
        btnPrev.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + images.length) % images.length;
            imageView.setImageResource(images[currentIndex]);
        });
    }
}
