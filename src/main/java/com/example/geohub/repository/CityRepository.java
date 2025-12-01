package com.example.geohub.repository;

import java.util.ArrayList;
import com.example.geohub.model.*;

public interface CityRepository {
    ArrayList<City> getCities();

    City getCityById(int cityId);

    City addCity(City ciyt);

    City updateCity(int cityId, City city);

    void deleteCity(int cityId);

    Country getCityCountry(int cityId);
}
