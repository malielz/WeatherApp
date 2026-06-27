package ru.startandroid.weather;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class WeatherFragment extends Fragment {
    TextView cityField;
    TextView updatedField;
    TextView detailsField;
    TextView currentTemperatureField;
    ImageView weatherIcon , windIcon;

    private RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_main, container, false);
        cityField = rootView.findViewById(R.id.city_field);
        updatedField = rootView.findViewById(R.id.updated_field);
        detailsField = rootView.findViewById(R.id.details_field);
        currentTemperatureField = rootView.findViewById(R.id.current_temperature_field);
        weatherIcon = rootView.findViewById(R.id.weather_icon);
        windIcon = rootView.findViewById(R.id.wind_icon);

        recyclerView = rootView.findViewById(R.id.forecast_list);

        return rootView;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        updateWeatherData("Moscow");
    }

    private void updateWeatherData(final String city) {
        RemoteFetch.getApi().weather().enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                renderWeather(response.body());
                updateForecastData();
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                Log.e("AAA", "onFailure : " + t);
            }

        });
    }


    private void updateForecastData() {
        RemoteFetch.getApi().forecast().enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                renderForecast(response.body());
            }
            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                Log.e("FFF", "onFailure : " + t);
            }

        });
    }


    private void renderWeather(WeatherResponse weatherResponse) {
        try {
            cityField.setText(weatherResponse.name.toUpperCase(Locale.US) + ", " + weatherResponse.sys.country);

            currentTemperatureField.setText(
                    String.format("%.2f", weatherResponse.main.temp) + " ℃");

            detailsField.setText(weatherResponse.weather[0].description.toUpperCase(Locale.US) +
                    "\n" + "Humidity: " + weatherResponse.main.humidity + "%" +
                    "\n" + "Pressure: " + weatherResponse.main.pressure + " hPa" +
                    "\n" + "Wind: " + weatherResponse.wind.speed + " m/c");

            DateFormat df = DateFormat.getDateTimeInstance();
            String updateOn = df.format(new Date(weatherResponse.dt * 1000));
            updatedField.setText("Last update: " + updateOn);

            setWeatherIcon(weatherResponse.weather[0].id, weatherResponse.sys.sunrise * 1000,
                    weatherResponse.sys.sunset * 1000);

            setWindIcon(weatherResponse.wind.deg);

        } catch (Exception e) {
            Log.e("SimpleWeather", "One or more fields not found in the JSON data");
        }
    }


    private void renderForecast(ForecastResponse forecastResponse) {
        try {
            MyAdapter adapter = new MyAdapter(forecastResponse.list);

            RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);  // Или другой LayoutManager (GridLayoutManager, StaggeredGridLayoutManager)
            recyclerView.setLayoutManager(layoutManager);
            recyclerView.setAdapter(adapter);

        }  catch (Exception e) {
            Log.e("SimpleForecast", "One or more fields not found in the JSON data");
        }
    }



    private void setWeatherIcon(int actualId, long sunrise, long sunset) {
        int id = actualId / 100;
        Drawable icon = null;
        if (actualId == 800) {
            long currentTime = new Date().getTime();
            if (currentTime >= sunrise && currentTime < sunset) {
                icon = getActivity().getDrawable(R.drawable.weather_sunny);
            } else {
                icon = getActivity().getDrawable(R.drawable.weather_clear_night);
            }
        } else {
            switch (id) {
                case 2:
                    icon = getActivity().getDrawable(R.drawable.weather_thunder);
                    break;
                case 3:
                    icon = getActivity().getDrawable(R.drawable.weather_drizzle);
                    break;
                case 7:
                    icon = getActivity().getDrawable(R.drawable.weather_foggy);
                    break;
                case 8:
                    icon = getActivity().getDrawable(R.drawable.weather_cloudy);
                    break;
                case 6:
                    icon = getActivity().getDrawable(R.drawable.weather_snowy);
                    break;
                case 5:
                    icon = getActivity().getDrawable(R.drawable.weather_rainy);
                    break;
            }
        }
        weatherIcon.setImageDrawable(icon);
    }

    public void setWindIcon(double deg) {
        Log.v("AAA", "deg" + deg);
        if (deg < 22.5 || deg >= 337.5) {
            windIcon.setImageResource(R.drawable.wind_north);
        } else if (deg >= 22.5 && deg <67.5) {
            windIcon.setImageResource(R.drawable.wind_north_east);
        } else if (deg >= 67.5 && deg <112.5) {
            windIcon.setImageResource(R.drawable.wind_east);
        } else if (deg >= 112.5 && deg <157.5) {
            windIcon.setImageResource(R.drawable.wind_south_east);
        }else if (deg >= 157.5 && deg <202.5) {
            windIcon.setImageResource(R.drawable.wind_south);
        }else if (deg >= 202.5 && deg <247.5) {
            windIcon.setImageResource(R.drawable.wind_south_west);
        }else if (deg >= 247.5 && deg <292.5) {
            windIcon.setImageResource(R.drawable.wind_west);
        }else if (deg >= 292.5 && deg <337.5) {
            Log.v("AAA","ggggg");
            windIcon.setImageResource(R.drawable.wind_north_west);
        }
    }

    public void changeCity(String city) {
        updateWeatherData(city);
    }

}
