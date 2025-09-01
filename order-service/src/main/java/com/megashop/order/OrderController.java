package com.megashop.order;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class OrderController {
  @PostMapping("/order")
  public Map<String,Object> newOrder(@RequestParam String sku){
    return Map.of("orderId", UUID.randomUUID().toString(), "sku", sku, "status","CREATED");
  }
  @GetMapping("/healthz")
  public Map<String,String> health(){ return Map.of("status","UP"); }
}
