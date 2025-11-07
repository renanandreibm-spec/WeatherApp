package com.example.weatherappapo;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WeatherAdapter extends RecyclerView.Adapter<WeatherAdapter.VH> {
    private List<Weather> items;
    public WeatherAdapter(List<Weather> items) { this.items = items; }

    @Override
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_weather_item, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH h, int pos) {
        Weather w = items.get(pos);
        h.city.setText(w.city);
        h.temp.setText(w.temperature + "°C");
        h.desc.setText(w.description);
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView city, temp, desc;
        VH(View v) {
            super(v);
            city = v.findViewById(R.id.tv_city);
            temp = v.findViewById(R.id.tv_temp);
            desc = v.findViewById(R.id.tv_desc);
        }
    }
}