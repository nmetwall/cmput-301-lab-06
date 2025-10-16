package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    String getCity(){
        return this.city;
    }
    String getProvince(){
        return this.province;
    }

    /**
     *
     * This method compares City objects based on their city name field
     * @param c the object to be compared.
     * @return 0, <1 or >1 if two values are equal, x>y or y<x
     */
    @Override
    public int compareTo(City c) {
        return this.city.compareTo(c.getCity());
    }
}
