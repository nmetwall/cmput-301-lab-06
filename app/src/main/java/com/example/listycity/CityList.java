package com.example.listycity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CityList {

    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a city object to the citiies list
     * @param city
     *          This is a City object we want to add to the list
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city))
            throw new IllegalArgumentException();
        cities.add(city);
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    /**
     * This method sorts the list of cities
     * @return a sorted list
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This method checks if a given city belongs in the list
     * @param c
     *      This is the city object that we are checking if it belongs in the list
     * @return a boolean True or False, if a city belongs in the city list or not respectively
     */
    public Boolean hasCity(City c){
        Boolean cityExists = Boolean.FALSE;
        if(cities.contains(c)) cityExists = Boolean.TRUE;
        else {
            for (City city : cities) {
                if(city.compareTo(c) == 0) cityExists = Boolean.TRUE;
            }
        }
        return cityExists;
    }

    /**
     * This methods deletes a given city from the city list
     * @param c
     *      The city to be deleted from the city list
     * @throws IllegalArgumentException if the city is not in the city list
     */
    public void delete(City c){
        if(!hasCity(c)) throw new IllegalArgumentException();
        this.getCities().remove(c);
    }

    /**
     * This method gets the number of cities in the list
      * @return number of cities in the list
     */
    public int countCities(){
        return this.getCities().size();
    }
}
