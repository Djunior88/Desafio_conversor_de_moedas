package br.com.conversor.service;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {

    public void converter(String moedaOrigem, String moedaDestino, double valor) {

        try {

            String API_KEY = "9407801fa5539dbd7188228d";

            String url = "https://v6.exchangerate-api.com/v6/"
                    + API_KEY + "/pair/"
                    + moedaOrigem + "/"
                    + moedaDestino;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(response.body());
            JsonObject json = elemento.getAsJsonObject();

            double taxa = json.get("conversion_rate").getAsDouble();

            double resultado = valor * taxa;

            System.out.println(valor + " " + moedaOrigem +
                    " = " + resultado + " " + moedaDestino);

        } catch (Exception e) {

            System.out.println("Erro ao consultar API");

        }

    }

}
