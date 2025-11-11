package com.example.imageviewer;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {


    private static class ImageEntry {
        final int imageResId;
        final String title;

        ImageEntry(int imageResId, String title) {
            this.imageResId = imageResId;
            this.title = title;
        }
    }

    private ImageSwitcher mainImageSwitcher;
    private ImageButton btnPrevious, btnNext;
    private TextView textIndicator, textTitle;


    private final ImageEntry[] imageEntries = {
            new ImageEntry(R.drawable.image1, "Faraam Knight"),
            new ImageEntry(R.drawable.image2, "Elite Knight"),
            new ImageEntry(R.drawable.image3, "Souls Of Cinder")
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);
        textIndicator = findViewById(R.id.textIndicator);
        textTitle = findViewById(R.id.textTitle);
        mainImageSwitcher = findViewById(R.id.mainImageSwitcher);


        setupImageSwitcher();


        btnNext.setOnClickListener(v -> showNextImage());
        btnPrevious.setOnClickListener(v -> showPreviousImage());


        updateImageAndIndicator();
    }


    private void setupImageSwitcher() {

        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(500);
        Animation fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out);
        fadeOut.setDuration(500);

        mainImageSwitcher.setInAnimation(fadeIn);
        mainImageSwitcher.setOutAnimation(fadeOut);


        mainImageSwitcher.setFactory(new ViewSwitcher.ViewFactory() {
            @Override
            public ImageView makeView() {
                ImageView imageView = new ImageView(getApplicationContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setLayoutParams(new ImageSwitcher.LayoutParams(
                        ImageSwitcher.LayoutParams.MATCH_PARENT,
                        ImageSwitcher.LayoutParams.MATCH_PARENT));
                return imageView;
            }
        });
    }


    private void showNextImage() {

        if (imageEntries.length == 0) return;

        currentIndex = (currentIndex + 1) % imageEntries.length;
        updateImageAndIndicator();
    }


    private void showPreviousImage() {

        if (imageEntries.length == 0) return;

        if (currentIndex == 0) {
            currentIndex = imageEntries.length - 1;
        } else {
            currentIndex = currentIndex - 1;
        }
        updateImageAndIndicator();
    }


    private void updateImageAndIndicator() {

        if (imageEntries.length == 0) {
            textTitle.setText("Không có ảnh");
            textIndicator.setText("0 / 0");

            return;
        }

        ImageEntry currentEntry = imageEntries[currentIndex];


        mainImageSwitcher.setImageResource(currentEntry.imageResId);


        textTitle.setText(currentEntry.title);


        String indicator = (currentIndex + 1) + " / " + imageEntries.length;
        textIndicator.setText(indicator);
    }
}