# 🌤️ Weather App - Java

![Java](https://img.shields.io/badge/Java-11+-orange)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![API](https://img.shields.io/badge/API-Open--Meteo-blue)
![UI](https://img.shields.io/badge/UI-Swing-green)

Aplicativo de previsão do tempo desenvolvido em **Java no IntelliJ**, que consome a API do Open-Meteo e exibe os dados em uma interface gráfica simples e amigável.

---

## ✨ Funcionalidades

✅ Busca de cidade pelo usuário  
✅ Conversão de cidade → latitude/longitude (Geocoding)  
✅ Consulta de clima em tempo real  
✅ Interface gráfica com Java Swing  
✅ Tratamento básico de erros  

---

## 🖥️ Preview

```text
Digite a cidade: Tokyo

Cidade: Tokyo
Temperatura: 18.2°C
Vento: 9.4 km/h

🛠️ Tecnologias
☕ Java 11+
💻 IntelliJ IDEA
🌐 API Open-Meteo
🎨 Java Swing
🔗 HttpClient

📁 Estrutura do Projeto
src/main/java/com/example/weatherapp/
├── Main.java
├── ui/
│   └── WeatherUI.java
├── service/
│   ├── WeatherService.java
│   └── GeocodingService.java
└── client/

⚙️ Como executar
git clone https://github.com/erikakuo/weatherapp.git
cd weather-app

Abra no IntelliJ
Execute a classe Main.java
▶️ Como usar
Digite o nome de uma cidade
Clique em Buscar
Veja o clima em tempo real 🌍


❗ Tratamento de erros
Cidade inválida → mensagem de erro
Campo vazio → validação
Falha na API → mensagem genérica


🔗 API utilizada
🌐 https://open-meteo.com/
📍 Geocoding API
☁️ Weather API
🚀 Melhorias futuras
📊 Mostrar mais dados (umidade, previsão)
🎨 Melhorar UI
📦 Usar Jackson/Gson
⚡ Loading e feedback visual
