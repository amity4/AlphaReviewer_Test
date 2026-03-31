package com.alphareviewer.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.io.FileInputStream;
import java.util.ArrayList;

/**
 * Service with multiple vulnerabilities for testing AlphaReviewer.
 */
public class VulnerableService {

    // Critical: Hardcoded credentials
    private static final String API_KEY = "sk-abcdef1234567890";

    public void processData(String userInput) {
        try {
            // Critical: SQL Injection
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "");
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM users WHERE name = '" + userInput + "'";
            ResultSet rs = stmt.executeQuery(sql);

            // High: Resource Leak (FileInputStream not closed)
            FileInputStream fis = new FileInputStream("config.txt");
            int data = fis.read();

            // Medium: Inefficient use of Boolean.valueOf
            Boolean status = new Boolean(true);

            // Low: Unused variable
            int dummy = 0;

            // Low: Poor naming convention
            String MY_Variable = "BadName";

        } catch (Exception e) {
            // Medium: Swallowing exceptions
            e.printStackTrace();
        }
    }
}
