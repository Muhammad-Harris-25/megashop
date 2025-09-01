package com.megashop.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import java.util.*;

@RestController
public class AuthController {
  @Value("${spring.datasource.url}") private String url;
  @Value("${spring.datasource.username}") private String user;
  @Value("${spring.datasource.password}") private String pass;

  @GetMapping("/login")
  public Map<String,Object> login(@RequestParam String user) throws Exception {
    try (Connection c = DriverManager.getConnection(url, this.user, pass)) {
      try (PreparedStatement ps = c.prepareStatement("select ? as username")) {
        ps.setString(1, user);
        try (ResultSet rs = ps.executeQuery()) {
          rs.next();
          return Map.of("user", rs.getString("username"), "token", UUID.randomUUID().toString());
        }
      }
    }
  }

  @GetMapping("/healthz")
  public Map<String,String> health(){ return Map.of("status","UP"); }
}
