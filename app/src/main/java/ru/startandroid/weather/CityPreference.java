package ru.startandroid.weather;

import android.app.Activity;
import android.content.SharedPreferences;

public class CityPreference {
    SharedPreferences prefs;

    public CityPreference(Activity activity) {
        prefs = activity.getPreferences(activity.MODE_PRIVATE);
    }

    public String getCity() {
        return prefs.getString("city" , "Sidney, AU");
    }

    public void setCity(String city) {
        prefs.edit().putString("city" , city).commit();
    }
}
