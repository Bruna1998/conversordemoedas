import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class conversorTaxa {

    private static final String API_KEY = "8c1ac2f512e01e42bd641138";

        public static double obterTaxaConversao(String moedaOrigem) {
            try {
                String url = String.format("https://v6.exchangerate-api.com/v6/%s/latest/%s", API_KEY, moedaOrigem);
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

                if (!json.has("conversion_rates")) {
                    System.out.println("Resposta da API inválida.");
                    return -1;
                }

                JsonObject rates = json.getAsJsonObject("conversion_rates");

                if (!rates.has("BRL")) {
                    System.out.println("Taxa de conversão para BRL não encontrada.");
                    return -1;
                }

                return rates.get("BRL").getAsDouble();

            } catch (Exception e) {
                System.out.println("Erro ao acessar a API: " + e.getMessage());
                return -1;
            }
        }
}
