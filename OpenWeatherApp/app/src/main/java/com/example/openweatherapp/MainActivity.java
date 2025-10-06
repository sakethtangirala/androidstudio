package com.example.openweatherapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.AsyncTask;
import android.os.Bundle;
import android.renderscript.ScriptGroup;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

import javax.xml.transform.Result;

public class MainActivity extends AppCompatActivity {
    EditText zip; TextView day1, day2, day3, day4, day5, high1, high2, high3, high4, high5, low1, low2, low3, low4, low5, quote, tempMain;
    ImageView imageMain, image1, image2, image3, image4, image5; String zipCode; Button button;
    String key = "78bac89d08e332407ab30ca9229755ae"; String info; String info2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        zip = findViewById(R.id.zip); day1 = findViewById(R.id.day1); day2 = findViewById(R.id.day2); day3 = findViewById(R.id.day3); day4 = findViewById(R.id.day4);
        day5 = findViewById(R.id.day5); high1 = findViewById(R.id.high1); high2 = findViewById(R.id.high2); high3 = findViewById(R.id.high3); high4 = findViewById(R.id.high4);
        high5 = findViewById(R.id.high5); low1 = findViewById(R.id.low1); low2 = findViewById(R.id.low2); low3 = findViewById(R.id.low3); low4 = findViewById(R.id.low4);
        low5 = findViewById(R.id.low5); imageMain = findViewById(R.id.imageMain); image1 = findViewById(R.id.imageView1); image2 = findViewById(R.id.imageView2);
        image3 = findViewById(R.id.imageView3); image4 = findViewById(R.id.imageView4); image5 = findViewById(R.id.imageView5); button = findViewById(R.id.button);
        button.setOnClickListener(new Listener()); quote = findViewById(R.id.quote); tempMain = findViewById(R.id.tempMain);
        if(zipCode!=null){
            AsyncThread task = new AsyncThread();
            //task.execute();
        }
    }
    public class AsyncThread extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            // This is where you will download your data.
            // You will need to override another method to update the UI elements
            Thread getLatLong = new Thread("getting precise location..."){
                public void run(){
                    try {
                        URL url = new URL("http://api.openweathermap.org/geo/1.0/zip?zip="+zipCode+"&appid="+key);
                        URLConnection connection = url.openConnection();
                        InputStream stream = connection.getInputStream();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
                        info = reader.readLine();
                        reader.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            getLatLong.start();
            String latitude = info.split(",")[2].substring(6);
            String longitude = info.split(",")[3].substring(6);
            Thread getWeatherData = new Thread("getting latest weather data..."){
                public void run(){
                    try {
                        URL url = new URL("https://api.openweathermap.org/data/2.5/forecast?lat="+latitude+"&lon="+longitude+"&appid="+key);
                        URLConnection connection = url.openConnection();
                        InputStream stream = connection.getInputStream();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
                        while(reader.readLine() != null){
                            info2 += reader.readLine();
                        }
                        reader.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            Log.d("TAG","Thread ");
            return null;
        }
    }
    public class Listener implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            zipCode = zip.getText().toString();
            quote.setText(zipCode);
        }
    }
}
