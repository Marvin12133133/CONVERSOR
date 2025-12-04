package conversor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiClient {

    private static final String API_KEY = "a64b84d9d900fd08e1490f06";

    public static JsonObject obtenerTasas(String base) {
        String urlString = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + base;

        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.connect();

            int responseCode = connection.getResponseCode();

            if (responseCode != 200) {
                throw new RuntimeException("Error en la petición: " + responseCode);
            }

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(connection.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            return JsonParser.parseString(response.toString()).getAsJsonObject();

        } catch (Exception e) {
            System.out.println("Error al obtener datos de la API: " + e.getMessage());
            return null;
        }
    }
}
