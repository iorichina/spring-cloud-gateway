package iorichina.springcloudgateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ConfigRefreshScheduler {
    @Value("${server.port:10010}")
    private int port;

    private final RestTemplate restTemplate = new RestTemplate();

    // 每10秒自动刷新配置
    @Scheduled(fixedDelay = 10000)
    public void refreshConfig() {
        String url = "http://localhost:" + port + "/actuator/refresh";
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, null, String.class);
            System.out.println("[ConfigRefreshScheduler] Refreshed config: " + response.getBody());
        } catch (Exception e) {
            System.err.println("[ConfigRefreshScheduler] Failed to refresh config: " + e.getMessage());
        }
    }
}

