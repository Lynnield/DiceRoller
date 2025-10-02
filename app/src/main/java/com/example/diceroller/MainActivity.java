package com.example.diceroller;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    ImageView dice_Image, dice_Image2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        myButtonListenerMethod();
        dice_Image = findViewById(R.id.diceImage);
        dice_Image2 = findViewById(R.id.diceImage2);
    }
    public void myButtonListenerMethod() {
        Button button = findViewById(R.id.rollButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                int rollResult = rand.nextInt(6) + 1;
                int rollResult2 = rand.nextInt(6) + 1;

                TextView diceResult = findViewById(R.id.diceResult);
                diceResult.setText(Integer.toString(rollResult));

                TextView diceResult2 = findViewById(R.id.diceResult2);
                diceResult2.setText(Integer.toString(rollResult2));

                Animation anim = AnimationUtils.loadAnimation(MainActivity.this, R.anim.rotate);
                dice_Image.startAnimation(anim);

                Animation anim2 = AnimationUtils.loadAnimation(MainActivity.this, R.anim.rotate);
                dice_Image2.startAnimation(anim2);

                FrameLayout diceContainer1 = findViewById(R.id.diceContainer1);
                FrameLayout diceContainer2 = findViewById(R.id.diceContainer2);

                int color = Color.rgb(rand.nextInt(256),rand.nextInt(256),rand.nextInt(256));
                int color2 = Color.rgb(rand.nextInt(256),rand.nextInt(256),rand.nextInt(256));
                diceContainer1.setBackgroundColor(color);
                diceContainer2.setBackgroundColor(color2);

                ImageView img = findViewById(R.id.diceImage);
                switch (rollResult) {
                    case 1:
                        img.setImageResource(R.drawable.dice1);
                        break;
                    case 2:
                        img.setImageResource(R.drawable.dice2);
                        break;
                    case 3:
                        img.setImageResource(R.drawable.dice3);
                        break;
                    case 4:
                        img.setImageResource(R.drawable.dice4);
                        break;
                    case 5:
                        img.setImageResource(R.drawable.dice5);
                        break;
                    case 6:
                        img.setImageResource(R.drawable.dice6);
                        break;
                }

                ImageView img2 = findViewById(R.id.diceImage2);
                switch (rollResult2) {
                    case 1:
                        img2.setImageResource(R.drawable.dice1);
                        break;
                    case 2:
                        img2.setImageResource(R.drawable.dice2);
                        break;
                    case 3:
                        img2.setImageResource(R.drawable.dice3);
                        break;
                    case 4:
                        img2.setImageResource(R.drawable.dice4);
                        break;
                    case 5:
                        img2.setImageResource(R.drawable.dice5);
                        break;
                    case 6:
                        img2.setImageResource(R.drawable.dice6);
                        break;
                }
            }
        });
    }
}
