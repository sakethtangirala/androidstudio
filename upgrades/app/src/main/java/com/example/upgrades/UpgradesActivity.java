package com.example.upgrades;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpgradesActivity extends AppCompatActivity {
    int score, value, remaining; TextView display, t; Button passive, times2, first; boolean doubleClicked, passiveClicked;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_upgrades);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        display = findViewById(R.id.textView4);
        passive = findViewById(R.id.button3);
        times2 = findViewById(R.id.button4);
        first = findViewById(R.id.button5);
        t = findViewById(R.id.textView3);
        getValues();
        display.setText("Score: "+score);
        verify(); verifyPassive();
        passive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(score>=20){
                    score-=20;
                    display.setText("Score: "+score);
                    passiveClicked = true;
                    new CountDownTimer(45000, 3000){
                        @Override
                        public void onTick(long millisUntilFinished) {
                            score+=value;
                            display.setText("Score: "+score);
                            remaining = (int) millisUntilFinished;
                        }
                        @Override
                        public void onFinish() {
                            passiveClicked = false;
                        }
                    }.start();
                }
            }
        });
        times2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(score>=50){
                    score-=50;
                    display.setText("Score: "+score);
                    value*=2;
                    doubleClicked = true;
                    verify();
                }
            }
        });
        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callFirstActivity(v);
            }
        });
    }
    public void getValues(){
        Bundle extras = getIntent().getExtras();
        score = extras.getInt("score");
        value = extras.getInt("value");
        doubleClicked = extras.getBoolean("double");
        passiveClicked = extras.getBoolean("passive");
        remaining = extras.getInt("remaining");
    }
    public void verify(){
        if(doubleClicked){
            times2.setEnabled(false);
            t.setText("");
        }
    }
    public void callFirstActivity(View view){
        Intent sendBack = new Intent();
        sendBack.putExtra("score", score);
        sendBack.putExtra("double", doubleClicked);
        sendBack.putExtra("value", value);
        sendBack.putExtra("passive", passiveClicked);
        sendBack.putExtra("remaining", remaining);
        setResult(RESULT_OK, sendBack);
        finish();
    }
    public void verifyPassive(){
        new CountDownTimer(remaining, 3000){
            @Override
            public void onTick(long millisUntilFinished) {
                score+=value;
                display.setText("Score: "+score);
                remaining = (int) millisUntilFinished;
            }
            @Override
            public void onFinish() {
                passiveClicked = false;
            }
        }.start();
    }
}