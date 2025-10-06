package com.example.multimediadisplayinformationapplication;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    ListView listView; ListView listView2; TextView tvp, tv;
    ArrayList<String> states; ArrayList<String> copy; ArrayList<String> ratings; ArrayList<String> copy2;
    ColonyDeclarer Colonies = new ColonyDeclarer();
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState){
        super.onSaveInstanceState(outState);
        outState.putStringArrayList("key", states);
        outState.putStringArrayList("key2", ratings);
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState){
        super.onRestoreInstanceState(savedInstanceState);
    }
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if(savedInstanceState != null){
            copy = savedInstanceState.getStringArrayList("key");
            copy2 = savedInstanceState.getStringArrayList("key2");
        } else {
            copy = null;
            copy2 = null;
        }
        listInitialize();
        listView = findViewById(R.id.list_id);
        listView2 = findViewById(R.id.list_id2);
        tv = findViewById(R.id.textView3);
        tvp = findViewById(R.id.textView2);
        CustomAdapter adapter = new CustomAdapter(this, R.layout.adapter_layout, states, ratings);
        if(getResources().getConfiguration().orientation == Configuration.ORIENTATION_PORTRAIT){
            listView.setAdapter(adapter);
            listView.setOnItemClickListener(new PortListener());
        }
        else {
            listView2.setAdapter(adapter);
            listView2.setOnItemClickListener(new LandListener());
        }
    }
    public void listInitialize(){
        if(copy != null){
            states = new ArrayList<>();
            states.addAll(copy);
        } else {
            states = new ArrayList<>();
            states.add("New Hampshire"); states.add("Massachusetts");
            states.add("Rhode Island"); states.add("Connecticut"); states.add("New York");
            states.add("New Jersey"); states.add("Pennsylvania"); states.add("Delaware");
            states.add("Maryland"); states.add("Virginia"); states.add("North Carolina");
            states.add("South Carolina"); states.add("Georgia");
        }
        if(copy2!=null){
            ratings = new ArrayList<>();
            ratings.addAll(copy2);
        } else {
            ratings = new ArrayList<>();
            for(String nam : states){
                ratings.add(String.valueOf(Colonies.getColony(nam).getRat()));
            }
        }
    }
    public class PortListener implements AdapterView.OnItemClickListener {
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            Toast.makeText(MainActivity.this, Colonies.getColony(String.valueOf(states.get(position))).getRegion(), Toast.LENGTH_SHORT).show();
        }
    }
    public class LandListener implements AdapterView.OnItemClickListener {
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            tvp.setText(Colonies.getColony(states.get(position)).getName());
            tv.setText("Year of Establishment: " + Colonies.getColony(states.get(position)).getFoundYear()
                    + "\n\nType: " + Colonies.getColony(states.get(position)).getType()
                    + "\n\nRegion: " + Colonies.getColony(states.get(position)).getRegion()
                    + "\n\nEconomy Description: " + Colonies.getColony(states.get(position)).getEconomyDesc());
        }
    }
}
