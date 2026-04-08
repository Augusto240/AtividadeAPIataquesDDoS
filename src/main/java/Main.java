import java.io.InputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {
        String endpoint = "http://localhost:8080/api/processar";
        int totalRequisicoes = 300;
        AtomicInteger sucesso = new AtomicInteger(0);
        AtomicInteger limite429 = new AtomicInteger(0);
        AtomicInteger falha = new AtomicInteger(0);

        IntStream.range(0, totalRequisicoes).parallel().forEach(i -> {
            try {
                HttpURLConnection connection = (HttpURLConnection) new URL(endpoint).openConnection();
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/json");

                String json = "{\"id\":" + i + ",\"origem\":\"simulador\"}";
                try (OutputStream outputStream = connection.getOutputStream()) {
                    outputStream.write(json.getBytes(StandardCharsets.UTF_8));
                }

                int status = connection.getResponseCode();
                if (status == 200) {
                    sucesso.incrementAndGet();
                } else if (status == 429) {
                    limite429.incrementAndGet();
                } else {
                    falha.incrementAndGet();
                }

                try (InputStream inputStream = status >= 400 ? connection.getErrorStream() : connection.getInputStream()) {
                    if (inputStream != null) {
                        String body = readBody(inputStream);
                        System.out.printf("[%d] status=%d body=%s%n", i, status, body);
                    }
                }
            } catch (Exception e) {
                falha.incrementAndGet();
                System.out.printf("[%d] erro=%s%n", i, e.getMessage());
            }
        });

        System.out.println();
        System.out.println("Resumo da simulacao:");
        System.out.println("Total enviado: " + totalRequisicoes);
        System.out.println("Sucesso 200: " + sucesso.get());
        System.out.println("Bloqueado 429: " + limite429.get());
        System.out.println("Outras falhas: " + falha.get());
    }

    private static String readBody(InputStream inputStream) throws Exception {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[1024];
        int n;
        while ((n = inputStream.read(data)) != -1) {
            buffer.write(data, 0, n);
        }
        return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
    }
}
