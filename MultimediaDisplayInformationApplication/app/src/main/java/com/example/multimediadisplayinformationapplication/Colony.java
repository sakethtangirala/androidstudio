package com.example.multimediadisplayinformationapplication;

public class Colony{
    private String name;
    private int foundYear;
    private float rating;
    private String type;
    private String economyDesc;
    private int image;
    private String region;
    public Colony(String n, int f, float r, String t, String e, int i, String re){
        name = n;
        foundYear = f;
        type = t;
        economyDesc = e;
        image = i;
        rating = r;
        region = re;
    }
    public int getImage(){
        return image;
    }
    public int getFoundYear(){
        return foundYear;
    }
    public String getName(){
        return name;
    }
    public String getType(){
        return type;
    }
    public float getRat(){
        return rating;
    }
    public String getEconomyDesc(){
        return economyDesc;
    }
    public String getRegion(){
        return region;
    }
}
