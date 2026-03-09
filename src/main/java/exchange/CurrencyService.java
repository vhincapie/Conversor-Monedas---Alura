package exchange;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CurrencyService {

    public static ExchangeResponse obtenerTasas() {

        String apiKey = "edcc0d11c567d9e28fb807db";
        String monedaBase = "USD";
        String urlConsulta = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + monedaBase;

        HttpClient clienteHttp = HttpClient.newHttpClient();

        try {
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(urlConsulta))
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );

            Gson convertidorJson = new Gson();

            return convertidorJson.fromJson(respuesta.body(), ExchangeResponse.class);

        } catch (IOException errorIO) {
            throw new RuntimeException(errorIO);
        } catch (InterruptedException errorInterrupcion) {
            throw new RuntimeException(errorInterrupcion);
        }
    }
}