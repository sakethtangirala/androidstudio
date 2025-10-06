package com.example.multimediadisplayinformationapplication;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.HashMap;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<String> {
    Context context; int xmlResource; List<String> list; List<String> rats;
    ColonyDeclarer Colonies = new ColonyDeclarer();
    public CustomAdapter(@NonNull Context context, int resource, @NonNull List<String> objects, @NonNull List<String> objects2) {
        super(context, resource, objects);
        xmlResource = resource;
        list = objects;
        rats = objects2;
        this.context = context;
    }
    public View getView(int position, View convertView, ViewGroup parent){
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);
        View adapterLayout = layoutInflater.inflate(xmlResource, null);
        TextView name = adapterLayout.findViewById(R.id.textView);
        ImageView image = adapterLayout.findViewById(R.id.imageView);
        RatingBar ratingBar = adapterLayout.findViewById(R.id.ratingBar);
        Button remove = adapterLayout.findViewById(R.id.button);
        remove.setText("REMOVE");
        remove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                list.remove(position);
                rats.remove(position);
                notifyDataSetChanged();
            }
        });
        name.setText(String.valueOf(list.get(position)));
        image.setImageResource(Colonies.getColony(String.valueOf(list.get(position))).getImage());
        ratingBar.setRating(Float.valueOf(rats.get(position)));
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                rats.set(position, String.valueOf(rating));
            }
        });
        return adapterLayout;
    }
}







