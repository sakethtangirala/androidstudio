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

public class MainActivity extends AppCompatActivity {
    int score = 0; int value = 1; int remaining = 0;
    TextView display; Button clicker, upgrades; boolean doubleClicked, passiveClicked = false;
    ActivityResultLauncher launcher;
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
        clicker = findViewById(R.id.button);
        upgrades = findViewById(R.id.button2);
        display = findViewById(R.id.textView);
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                if(o.getResultCode() == RESULT_OK){
                    Intent data = o.getData();
                    score = data.getIntExtra("score", score);
                    value = data.getIntExtra("value", value);
                    doubleClicked = data.getBooleanExtra("double", doubleClicked);
                    passiveClicked = data.getBooleanExtra("passive", passiveClicked);
                    remaining = data.getIntExtra("remaining", remaining);
                    display.setText("Score: "+score);
                    verifyPassive();
                }
            }
        });
        clicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score+=value;
                display.setText("Score: "+score);
            }
        });
        upgrades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callSecondActivity(v);
            }
        });
    }
    public void callSecondActivity(View view){
        Intent load = new Intent(MainActivity.this, UpgradesActivity.class);
        load.putExtra("score", score);
        load.putExtra("double", doubleClicked);
        load.putExtra("value", value);
        load.putExtra("remaining", remaining);
        load.putExtra("passive", passiveClicked);
        launcher.launch(load);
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