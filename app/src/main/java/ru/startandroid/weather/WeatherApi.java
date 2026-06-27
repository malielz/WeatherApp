package ru.startandroid.weather;

import retrofit2.Call;
import retrofit2.http.GET;

public interface WeatherApi {
    @GET("data/2.5/weather?q=naberezhnye%20chelny&appid=71942622a79582aa2cd3133322910ef5&units=metric")
    //@GET("data/2.5/weather?q=moscow&appid=71942622a79582aa2cd3133322910ef5&units=metric")
    Call<WeatherResponse> weather();

    @GET("data/2.5/forecast?q=naberezhnye%20chelny&appid=71942622a79582aa2cd3133322910ef5&units=metric")
    Call<ForecastResponse> forecast();



}
