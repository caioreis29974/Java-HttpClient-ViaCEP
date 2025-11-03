import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ApiConsumer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o cep para busca: ");
        String cep = scanner.nextLine();
        scanner.close();

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                .build();
        try {
            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString()
            );
            int status = response.statusCode();
            String body = response.body();
            System.out.println("Status Code: " + status);
            System.out.println("Response: \n" + body);
        } catch (Exception e) {
            System.err.println("Error: ");
            e.printStackTrace();
        }
    }
}
