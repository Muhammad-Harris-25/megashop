package com.megashop.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class GatewayApplication {
  public static void main(String[] args) { SpringApplication.run(GatewayApplication.class, args); }

  private final RestTemplate http = new RestTemplate();

  @Value("${AUTH_URL:http://auth-service.megashop.svc.cluster.local:8080}")
  private String authUrl;
  @Value("${CATALOG_URL:http://catalog-service.megashop.svc.cluster.local:8080}")
  private String catalogUrl;
  @Value("${ORDER_URL:http://order-service.megashop.svc.cluster.local:8080}")
  private String orderUrl;

  @GetMapping("/healthz")
  public ResponseEntity<String> health() { return ResponseEntity.ok("OK"); }

  @GetMapping("/login")
  public Object login(@RequestParam(defaultValue="guest") String user) {
    return http.getForObject(authUrl + "/login?user=" + user, Object.class);
  }

  @GetMapping("/products")
  public Object products() { return http.getForObject(catalogUrl + "/products", Object.class); }

  @PostMapping("/order")
  public Object order(@RequestParam String sku) {
    return http.postForObject(orderUrl + "/order?sku=" + sku, null, Object.class);
  }
}
