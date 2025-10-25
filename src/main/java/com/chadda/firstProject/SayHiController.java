package com.chadda.firstProject;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@RestController
public class SayHiController {
    @GetMapping("/hi")
    public String getHi(){
        return "Hi!";
    }
    
    // VULNERABILITY 1: SQL Injection - using string concatenation for SQL queries
    @GetMapping("/user")
    public String getUserInfo(@RequestParam String userId) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "user", "password");
            Statement stmt = conn.createStatement();
            // SQL Injection vulnerability - user input directly concatenated into query
            String query = "SELECT * FROM users WHERE id = '" + userId + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                return "User found: " + rs.getString("name");
            } else {
                return "User not found";
            }
        } catch (Exception e) {
            return "Database error occurred";
        }
    }
}
