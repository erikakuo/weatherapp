import service.WeatherService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WeatherService weatherService = new WeatherService();

        System.out.print("Digite a cidade: ");
        String city = scanner.nextLine();

        if (city.isEmpty()) {
            System.out.println("Cidade inválida.");
            return;
        }

        weatherService.getWeatherByCity(city);
    }
}