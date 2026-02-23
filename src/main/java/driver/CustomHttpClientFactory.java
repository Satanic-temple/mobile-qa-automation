package driver;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.openqa.selenium.remote.http.*;
import org.openqa.selenium.remote.http.HttpClient.Factory;

import java.net.URL;
public class CustomHttpClientFactory implements Factory {
    private final CloseableHttpClient httpClient;
    public CustomHttpClientFactory() {
        PoolingHttpClientConnectionManager cm = new PoolingHttpClientConnectionManager();
        // Set the maximum number of total open connections.
        cm.setMaxTotal(500);
        // Set the maximum number of concurrent connections per route, which is defined by the host and port.
        cm.setDefaultMaxPerRoute(50);
        this.httpClient = HttpClients.custom()
                .setConnectionManager(cm)
                .build();
    }
    @Override
    public HttpClient createClient(URL url) {
        return new HttpClient() {
            @Override
            public HttpResponse execute(HttpRequest request) {
                return new HttpResponse(); // Placeholder
            }
            @Override
            public WebSocket openSocket(HttpRequest request, WebSocket.Listener listener) {
                return null;
            }
            @Override
            public void close() {
                // The underlying HttpClient's connection manager will handle closing connections.
            }
        };
    }
    @Override
    public HttpClient createClient(ClientConfig config) {
        return null;
    }
    @Override
    public void cleanupIdleClients() {
        // You can implement logic here to close idle connections in the pool.
    }
}
