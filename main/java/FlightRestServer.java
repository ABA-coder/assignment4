package org.example;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.awt.Desktop;
import java.nio.charset.StandardCharsets;

public class FlightRestServer {
    private static final org.example.FlightController controller = new org.example.FlightController();

    public static void main(String[] args) throws IOException {
        int port = 8080;
        String url = "http://localhost:" + port + "/";
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // API для работы с данными
        server.createContext("/api/flights", exchange -> {
            String method = exchange.getRequestMethod();
            try {
                if ("GET".equals(method)) {
                    String response = controller.getAllFlights();
                    sendResponse(exchange, response, 200, "application/json");
                } else if ("POST".equals(method)) {
                    String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                    controller.addFlight(body);
                    sendResponse(exchange, "{\"status\":\"created\"}", 201, "application/json");
                }
            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, "{\"error\":\"" + e.getMessage() + "\"}", 500, "application/json");
            }
        });

        // Главная страница
        server.createContext("/", exchange -> {
            if ("/".equals(exchange.getRequestURI().getPath())) {
                String html = getHtmlPage();
                sendResponse(exchange, html, 200, "text/html");
            }
        });

        System.out.println("Server started at " + url);
        server.start();

        // АВТОМАТИЧЕСКИЙ ПЕРЕХОД В БРАУЗЕР
        openBrowser(url);
    }

    private static void openBrowser(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                String os = System.getProperty("os.name").toLowerCase();
                Runtime rt = Runtime.getRuntime();
                if (os.contains("win")) rt.exec("rundll32 url.dll,FileProtocolHandler " + url);
                else if (os.contains("mac")) rt.exec("open " + url);
                else rt.exec("xdg-open " + url);
            }
        } catch (Exception e) {
            System.out.println("Browser error: " + e.getMessage());
        }
    }

    private static void sendResponse(HttpExchange exchange, String response, int code, String contentType) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType + "; charset=UTF-8");
        exchange.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static String getHtmlPage() {
        return "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Flight Management</title>" +
                "<style>body{font-family:sans-serif;margin:40px;background:#f4f4f9;} " +
                "table{width:100%;border-collapse:collapse;background:white;margin-top:20px;} " +
                "th,td{padding:12px;border:1px solid #ddd;text-align:left;} th{background:#007bff;color:white;}</style></head>" +
                "<body><h2>Flight Management System</h2>" +
                "<div>" +
                "  <input type='text' id='num' placeholder='Flight Number'> " +
                "  <input type='text' id='dest' placeholder='Destination'> " +
                "  <input type='number' id='cap' placeholder='Capacity'> " +
                "  <button onclick='add()'>Add Flight</button>" +
                "</div>" +
                "<table><thead><tr><th>Number</th><th>Destination</th><th>Capacity</th></tr></thead><tbody></tbody></table>" +
                "<script>" +
                "async function load() {" +
                "  const r = await fetch('/api/flights'); const d = await r.json();" +
                "  document.querySelector('tbody').innerHTML = d.map(f => " +
                "    `<tr><td>${f.flightNumber}</td><td>${f.destination}</td><td>${f.capacity}</td></tr>`).join('');" +
                "}" +
                "async function add() {" +
                "  const f = { " +
                "    number: document.getElementById('num').value, " +
                "    destination: document.getElementById('dest').value, " +
                "    capacity: parseInt(document.getElementById('cap').value) " +
                "  };" +
                "  await fetch('/api/flights', { " +
                "    method: 'POST', " +
                "    headers: {'Content-Type': 'application/json'}, " +
                "    body: JSON.stringify(f) " +
                "  });" +
                "  load(); " +
                "  document.getElementById('num').value=''; document.getElementById('dest').value=''; document.getElementById('cap').value='';" +
                "}" +
                "load();" +
                "</script></body></html>";
    }
}