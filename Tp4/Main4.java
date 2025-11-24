public class Main4 {
    public static void main(String[] args) {
        WeatherService realService = new RealWeatherService();
        WeatherService weatherService = new ProxyWeatherService(realService);     

        System.out.println(weatherService.getWeather("Sidi Bel Abbes"));
        System.out.println(weatherService.getWeather("Sidi Bel Abbes"));
    System.out.println(weatherService.getWeather("Alger"));
    System.out.println(weatherService.getWeather("Alger"));


    }
}
