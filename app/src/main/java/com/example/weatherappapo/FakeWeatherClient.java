package com.example.weatherappapo;

import java.util.*;
import retrofit2.Call;
import retrofit2.mock.Calls;

public class FakeWeatherClient implements WeatherService {
    @Override
    public Call<List<Weather>> getWeather() {
        List<Weather> mock = new ArrayList<>();
        mock.add(new Weather("São Paulo", "26", "Parcialmente nublado"));
        mock.add(new Weather("Rio de Janeiro", "28", "Ensolarado"));
        mock.add(new Weather("Curitiba", "20", "Chuva leve"));
        return Calls.response(mock);
    }
}