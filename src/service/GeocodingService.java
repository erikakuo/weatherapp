package service;

import client.OpenMeteoClient;

public class GeocodingService {

    private final OpenMeteoClient client = new OpenMeteoClient();

    public double[] getCoordinates(String city) {
        String response = client.getCoordinates(city);

        if (!response.contains("latitude")) {
            return null;
        }

        double lat = extract(response, "\"latitude\":([-0-9.]+)");
        double lon = extract(response, "\"longitude\":([-0-9.]+)");

        return new double[]{lat, lon};
    }

    private double extract(String text, String regex) {
        return Double.parseDouble(text.replaceAll(".*" + regex + ".*", "$1"));
    }
}