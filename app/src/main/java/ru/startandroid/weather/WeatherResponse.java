package ru.startandroid.weather;

import com.google.gson.annotations.SerializedName;

public class WeatherResponse {
    public ResponseMain main;
    public String name;
    public ResponseSys sys;
    public ResponseWeather[] weather;
    public ResponseWind wind;
    public long dt;
}

