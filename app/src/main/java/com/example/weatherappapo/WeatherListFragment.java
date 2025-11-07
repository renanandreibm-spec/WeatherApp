package com.example.weatherappapo;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherListFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_weather_list, container, false);
        RecyclerView rv = root.findViewById(R.id.rv_weather);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        WeatherService service = new FakeWeatherClient();
        service.getWeather().enqueue(new Callback<List<Weather>>() {
            @Override
            public void onResponse(Call<List<Weather>> call, Response<List<Weather>> response) {
                if (response.isSuccessful()) {
                    rv.setAdapter(new WeatherAdapter(response.body()));
                }
            }
            @Override public void onFailure(Call<List<Weather>> call, Throwable t) { t.printStackTrace(); }
        });
        return root;
    }
}