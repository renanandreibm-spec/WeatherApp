package com.example.weatherappapo;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface WeatherService {
    @GET("weather")
    Call<List<Weather>> getWeather();
}