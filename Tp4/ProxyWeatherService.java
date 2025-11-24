
import java.util.*;

public class ProxyWeatherService implements WeatherService {
    private WeatherService realService;
   private Map<String, String> cache;

    public ProxyWeatherService(WeatherService realService) {
        this.realService = realService;
        this.cache = new HashMap<String, String>();
    }

    @Override
    public String getWeather(String city) {
        if (cache.containsKey(city)) {
            System.out.println("Returning cached weather data for " + city);
            return cache.get(city);
        }
      
        String weather = realService.getWeather(city);
        cache.put(city, weather);
        return weather;
    }
}