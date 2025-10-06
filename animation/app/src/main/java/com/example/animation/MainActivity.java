package com.example.animation;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;


public class MainActivity extends AppCompatActivity {
    Button b; ConstraintLayout l;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        b = findViewById(R.id.button);
        l = findViewById(R.id.main);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                animate(1);
            }
        });
    }
    public void animate(int value){
        TextView t = new TextView(MainActivity.this);
        Random random = new Random();
        t.setX(400+random.nextInt(200));
        t.setY(700+random.nextInt(200));
        t.setText("+"+value);
        ConstraintLayout.LayoutParams textViewParams = new ConstraintLayout.LayoutParams(ConstraintLayout.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        t.setLayoutParams(textViewParams);
        l.addView(t);
        Thread one = new Thread("e"){
            public void run(){
                t.animate().translationY(200).setDuration(500).setStartDelay(0);
            }
        };
        one.start();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                ((ViewGroup) t.getParent()).removeView(t);
            }
        };
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(runnable, 600);
    }
}