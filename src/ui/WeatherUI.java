package ui;

import service.WeatherService;

import javax.swing.*;
import java.awt.*;
public class WeatherUI extends JFrame {

    private JTextField cityField;
    private JTextArea resultArea;
    private WeatherService service;

    public WeatherUI() {
        service = new WeatherService();

        setTitle("App de Clima 🌤️");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Topo
        JPanel topPanel = new JPanel();
        cityField = new JTextField(15);
        JButton button = new JButton("Buscar");

        topPanel.add(new JLabel("Cidade:"));
        topPanel.add(cityField);
        topPanel.add(button);

        // Área de resultado
        resultArea = new JTextArea();
        resultArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // Ação do botão
        button.addActionListener(e -> buscarClima());

        setVisible(true);
    }

    private void buscarClima() {
        String city = cityField.getText();

        if (city.isEmpty()) {
            resultArea.setText("Digite uma cidade.");
            return;
        }

        try {
            String result = service.getWeatherText(city);
            resultArea.setText(result);
        } catch (Exception e) {
            resultArea.setText("Erro ao buscar dados.");
        }
    }
}