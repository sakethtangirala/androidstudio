package com.example.multimediadisplayinformationapplication;

import java.util.HashMap;

public class ColonyDeclarer {
    HashMap<String, Colony> colonies;
    Colony NewHampshire, Massachusetts, RhodeIsland, Connecticut, NewYork, NewJersey, Pennsylvania, Delaware, Maryland, Virginia, NorthCarolina, SouthCarolina, Georgia;
    public ColonyDeclarer(){
        colonies = new HashMap<>();
        NewHampshire = new Colony("New Hampshire: The Mother of Rivers", 1623, (float)(5.0/12.0+2), "Royal", "Agriculture, fishing, timber, and fur.", R.drawable.nh, "New England");
        Massachusetts = new Colony("Massachusetts: The Cradle of Liberty", 1620, (float)(5.0), "Royal Charter", "Agriculture, fishing, whaling, timber, fur, manufacturing, trade, and shipbuilding.", R.drawable.ma, "New England");
        RhodeIsland = new Colony("Rhode Island: The Ocean's Playground", 1636, (float)(5.0/8.0+2), "Charter", "Agriculture, timber, manufacturing, and trade.", R.drawable.ri, "New England");
        Connecticut = new Colony("Connecticut: The Land of Steady Habits", 1636, (float)(5.0/7.0+2), "Charter", "Agriculture, timber, manufacturing, and trade.", R.drawable.ct, "New England");
        NewYork = new Colony("New York: The Breadbasket Colony", 1664, (float)(1.0)+2, "Royal", "Agriculture, mining, timber, fur, manufacturing, trade, and shipbuilding.", R.drawable.ny, "Mid-Atlantic");
        NewJersey = new Colony("New Jersey: The Crossroads of the Revolution", 1664, (float)(5.0/11.0)+2, "Royal", "Agriculture, mining, timber, manufacturing, trade, and shipbuilding.", R.drawable.nj, "Mid-Atlantic");
        Pennsylvania = new Colony("Pennsylvania: The Quaker Colony", 1681, (float)(5.0/2.0)+2, "Proprietary", "Agriculture, mining, manufacturing, trade, and shipbuilding.", R.drawable.pa, "Mid-Atlantic");
        Delaware = new Colony("Delaware: The Small Wonder", 1638, (float)(5.0/10.0)+2, "Proprietary", "Agriculture, manufacturing, trade, slave labor and trade.", R.drawable.de, "Mid-Atlantic");
        Maryland = new Colony("Maryland: The Miniature America", 1632, (float)(5.0/6.0)+2, "Proprietary", "Agriculture, manufacturing, trade, slave labor and trade.", R.drawable.md, "Mid-Atlantic");
        Virginia = new Colony("Virginia: The Mother of Presidents", 1607, (float)(5.0/3.0)+2, "Royal", "Agriculture, trade, slave labor and trade.", R.drawable.va, "Southern");
        NorthCarolina = new Colony("North Carolina: The Land of the Sky", 1710, (float)(5.0/13.0)+2, "Royal", "Agriculture, trade, naval supplies, slave labor and trade.", R.drawable.nc, "Southern");
        SouthCarolina = new Colony("South Carolina: The Keystone of the South-Atlantic Seaboard", 1663, (float)(5.0/4.0)+2, "Royal", "Agriculture, trade, naval supplies, slave labor and trade.", R.drawable.sc, "Southern");
        Georgia = new Colony("Georgia: The Yankee State of The South", 1732, (float)(5.0/9.0)+2, "Royal", "Agriculture, trade, slave labor and trade.", R.drawable.ga, "Southern");
        mapInitialize();
    }
    public void mapInitialize(){
        colonies.put("New Hampshire", NewHampshire); colonies.put("Massachusetts", Massachusetts); colonies.put("Rhode Island", RhodeIsland);
        colonies.put("Connecticut", Connecticut); colonies.put("New York", NewYork); colonies.put("New Jersey", NewJersey);
        colonies.put("Pennsylvania", Pennsylvania); colonies.put("Delaware", Delaware); colonies.put("Maryland", Maryland);
        colonies.put("Virginia", Virginia); colonies.put("North Carolina", NorthCarolina); colonies.put("South Carolina", SouthCarolina);
        colonies.put("Georgia", Georgia);
    }
    public Colony getColony(String name){
        return colonies.get(name);
    }
}
