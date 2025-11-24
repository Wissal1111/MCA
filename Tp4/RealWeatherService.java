public class RealWeatherService implements WeatherService {
   
     public void simulateNetworkDelay() {
        try {
              Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        }
        public String fetchfromAPI(String city) {
            return "Sunny 25°C";
        }

         @Override
    public String getWeather(String city) {
         simulateNetworkDelay();

        System.out.println("Fetching real weather data for " + city);
        return fetchfromAPI(city);
    }
}
