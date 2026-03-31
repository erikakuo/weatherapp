import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WeatherApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome da cidade: ");
        String city = scanner.nextLine().trim();

        if (city.isEmpty()) {
            System.out.println("Erro: informe uma cidade válida.");
            return;
        }

        try {
            double[] coordinates = getCoordinates(city);

            if (coordinates == null) {
                System.out.println("Cidade não encontrada.");
                return;
            }

            double latitude = coordinates[0];
            double longitude = coordinates[1];

            String weatherData = getWeather(latitude, longitude);

            double temperature = extractDouble(weatherData, "\"temperature\":([-0-9.]+)");
            double windSpeed = extractDouble(weatherData, "\"windspeed\":([-0-9.]+)");
            int weatherCode = (int) extractDouble(weatherData, "\"weathercode\":([0-9]+)");

            System.out.println("\nClima atual:");
            System.out.println("Cidade: " + city);
            System.out.println("Latitude: " + latitude);
            System.out.println("Longitude: " + longitude);
            System.out.println("Temperatura: " + temperature + "°C");
            System.out.println("Velocidade do vento: " + windSpeed + " km/h");
            System.out.println("Código do clima: " + weatherCode);

        } catch (Exception e) {
            System.out.println("Erro ao buscar dados: " + e.getMessage());
        }
    }

    public static double[] getCoordinates(String city) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + encodedCity + "&count=1&language=pt&format=json";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(geoUrl))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();

        if (!body.contains("\"results\"")) {
            return null;
        }

        double latitude = extractDouble(body, "\"latitude\":([-0-9.]+)");
        double longitude = extractDouble(body, "\"longitude\":([-0-9.]+)");

        return new double[]{latitude, longitude};
    }

    public static String getWeather(double latitude, double longitude) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current_weather=true";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(weatherUrl))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public static double extractDouble(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        throw new IllegalArgumentException("Não foi possível extrair dado da resposta.");
    }
}