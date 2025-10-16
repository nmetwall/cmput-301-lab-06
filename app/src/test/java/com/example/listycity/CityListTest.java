package com.example.listycity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CityListTest {

    public City mockCity() {
        return new City("Edmonton", "AB");
    }

    public CityList mockCityList(){
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    @Test
    void testAdd(){
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City c = new City("Regina", "SK");
        cityList.add(c);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(c));

    }

    @Test
    void testGetCities(){
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City c = new City("CharlotteTown", "PEI");
        cityList.add(c);
        assertEquals(0, c.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "NWT");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testHasCity(){
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(mockCity()));

        City city = new City("Halifax", "NS");
        cityList.add(city);
        assertTrue(cityList.hasCity(city));

    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();

        City city = new City("Montreal", "QC");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());

        cityList.delete(city);
        assertFalse(cityList.hasCity(city));
        assertEquals(1, cityList.getCities().size());
    }

    @Test
    void testDeleteException(){
        CityList cityList = mockCityList();
        City city = new City("Whitehorse", "YT");
        cityList.add(city);
        cityList.delete(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        City city = new City("Vancouver", "BC");
        cityList.add(city);
        assertEquals(2, cityList.countCities());
    }
}
