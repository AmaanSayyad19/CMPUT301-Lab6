package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city with a name and province.
 */
public class City implements Comparable<City> {

    /** The name of the city */
    private String city;

    /** The province the city belongs to */
    private String province;

    /**
     * Constructs a City object with given name and province.
     * @param city the name of the city
     * @param province the name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city.
     * @return the city name
     */
    public String getCity() {
        return city;
    }

    /**
     * Gets the province name.
     * @return the province name
     */
    public String getProvince() {
        return province;
    }

    /**
     * Compares this city to another city based on their city names.
     * @param o the other City object to compare to
     * @return a negative integer, zero, or a positive integer as this city
     *         name is less than, equal to, or greater than the other city
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCity());
    }

    /**
     * Checks if two City objects are equal based on both city and province names.
     * @param obj the object to compare
     * @return true if both city and province are the same, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city1 = (City) obj;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Generates a hash code for the City object.
     * @return the hash code based on city and province
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
