package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class holds and manages a list of City objects.
 */
public class CityList {
    /** The internal list of cities */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     * @param city The city to be added.
     * @throws IllegalArgumentException if the city already exists.
     */
    public void add(City city) {
        if (cities.contains(city))
            throw new IllegalArgumentException();
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities by name.
     * @return a sorted list of cities.
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether the given city exists in the list.
     * @param city The city to check for.
     * @return true if the city exists, false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list if it exists.
     * @param city The city to delete.
     * @throws IllegalArgumentException if the city does not exist.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in the list.
     * @return The total number of cities.
     */
    public int countCities() {
        return cities.size();
    }
}
