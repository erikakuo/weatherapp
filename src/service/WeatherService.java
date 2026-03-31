package service;

import client.OpenMeteoClient;

public class WeatherService {

    private final GeocodingService geoService = new GeocodingService();
    private final OpenMeteoClient client = new OpenMeteoClient();

    public void getWeatherByCity(String city) {
        try {
            String result = getWeatherText(city);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Erro ao buscar clima.");
        }
    }

    public String getWeatherText(String city) {
        double[] coords = geoService.getCoordinates(city);

        if (coords == null) {
            return "Cidade não encontrada.";
        }

        String response = client.getWeather(coords[0], coords[1]);

        double temp = extract(response, "\"temperature\":([-0-9.]+)");
        double wind = extract(response, "\"windspeed\":([-0-9.]+)");

        return "Cidade: " + city +
                "\nTemperatura: " + temp + "°C" +
                "\nVento: " + wind + " km/h";
    }

    private double extract(String text, String regex) {
        return Double.parseDouble(text.replaceAll(".*" + regex + ".*", "$1"));
    }
}