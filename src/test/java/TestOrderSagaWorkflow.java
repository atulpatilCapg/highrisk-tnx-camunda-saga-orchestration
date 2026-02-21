import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

public class TestOrderSagaWorkflow {
    private static final String URL = "http://localhost:8086/api/saga/orders/create";
    private static final RestTemplate restTemplate = new RestTemplate();

    public static void main(String[] args) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // Create a sample payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("productId", "12345");
        payload.put("quantity", 10);
        HttpEntity<Map<String,Object>> requestEntity = new HttpEntity<>(payload, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                URL,
                HttpMethod.POST,
                requestEntity,
                String.class
        );


        System.out.println(response);
    }


}
