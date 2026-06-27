package ru.startandroid.weather;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

    private final WeatherResponse[] items;

    public MyAdapter(WeatherResponse[] items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items[position]);
    }

    @Override
    public int getItemCount() {
        return items.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        private final ImageView imageView;
        
        private final Context context;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textViewItem);
            imageView = itemView.findViewById(R.id.imageViewItem);
            context = itemView.getContext();
        }

        public void bind(WeatherResponse item) {
            DateFormat df = DateFormat.getDateTimeInstance();
            String updateOn = df.format(new Date(item.dt * 1000));
            textView.setText("Time: " + updateOn);

            setWeatherIcon(item.weather[0].id, item.sys.sunrise * 1000,
                    item.sys.sunset * 1000);
        }

        private void setWeatherIcon(int actualId, long sunrise, long sunset) {
            int id = actualId / 100;
            Drawable icon = null;
            if (actualId == 800) {
                long currentTime = new Date().getTime();
                if (currentTime >= sunrise && currentTime < sunset) {
                    icon = context.getDrawable(R.drawable.weather_sunny);
                } else {
                    icon = context.getDrawable(R.drawable.weather_clear_night);
                }
            } else {
                switch (id) {
                    case 2:
                        icon = context.getDrawable(R.drawable.weather_thunder);
                        break;
                    case 3:
                        icon = context.getDrawable(R.drawable.weather_drizzle);
                        break;
                    case 7:
                        icon = context.getDrawable(R.drawable.weather_foggy);
                        break;
                    case 8:
                        icon = context.getDrawable(R.drawable.weather_cloudy);
                        break;
                    case 6:
                        icon = context.getDrawable(R.drawable.weather_snowy);
                        break;
                    case 5:
                        icon = context.getDrawable(R.drawable.weather_rainy);
                        break;
                }
            }
            imageView.setImageDrawable(icon);
        } 
        
    }
}