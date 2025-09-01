package com.megashop.catalog;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class ProductController {
  @GetMapping("/products")
  public List<Map<String,Object>> products(){
    return List.of(
      Map.of("sku","SKU-1","name","T-Shirt","price",19.99),
      Map.of("sku","SKU-2","name","Jeans","price",49.99)
    );
  }
  @GetMapping("/healthz")
  public Map<String,String> health(){ return Map.of("status","UP"); }
}
