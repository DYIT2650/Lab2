package com.profo.kennel;

public class Owner {

    private String name;
    private String streetAddress;
    private String city;
    private String state;

    //Add a constructor method that assigns values to all properties

    public Owner(String name, String streetAddress, String city, String state){
        this.name = name;
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
    }
    
    public String getName() {
        return name;
    }

    public String getFullAddress(){
        return String.format("%s %s, %s", streetAddress, city, state);
    }
    

}
