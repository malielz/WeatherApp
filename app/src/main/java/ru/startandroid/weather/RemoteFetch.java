package ru.startandroid.weather;

import android.content.Context;
import android.util.Log;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RemoteFetch {
    private static final String OPEN_WEATHER_MAP_API =
            "https://api.openweathermap.org/data/2.5/weather?q=naberezhnye%20chelny&appid=71942622a79582aa2cd3133322910ef5&units=metric";
            //"https://api.openweathermap.org/data/3.0/onecall?lat=55.42&lon=52.20&appid=71942622a79582aa2cd3133322910ef5";
            //"https://api.openweathermap.org/data/2.5/weather?q=moscow&appid=71942622a79582aa2cd3133322910ef5&units=metric";

    public static JSONObject getJSON (Context context, String city) {
        try {
//          URL url = new URL(String.format(OPEN_WEATHER_MAP_API, city));
            URL url = new URL(OPEN_WEATHER_MAP_API);
            HttpURLConnection connection = (HttpURLConnection)url.openConnection();

//            connection.addRequestProperty("x-api-key" , context.getString(R.string.open_weather_maps_app_id));

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            StringBuffer json = new StringBuffer(1024);
            String tmp = "";
            while ((tmp = reader.readLine()) != null)
                json.append(tmp).append("\n");
            reader.close();

            JSONObject data = new JSONObject(json.toString());
            Log.v("AAA" , "data : " + data);
            if(data.getInt("cod") != 200){
                return null;
            }
            return data;
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public static WeatherApi getApi() {
        return new Retrofit.Builder()
                .baseUrl("https://api.openweathermap.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build().create(WeatherApi.class);
    }

}
