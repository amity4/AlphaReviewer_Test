package com.alphareviewer.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.FileInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service with fixed issues for testing AlphaReviewer resolution tracking.
 */
public class VulnerableService {

    private static final Logger LOGGER = Logger.getLogger(VulnerableService.class.getName());

    public void processData(String userInput) {
        // Fix: Use try-with-resources for automatic resource closing
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "");
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM users WHERE name = ?");
             FileInputStream fis = new FileInputStream("config.txt")) {

            // Fix: Use PreparedStatement to prevent SQL Injection
            pstmt.setString(1, userInput);
            try (ResultSet rs = pstmt.executeQuery()) {
                // Process ResultSet
            }

            // Fix: Proper resource handling for FileInputStream
            int data = fis.read();

            // Fix: Efficient use of Boolean and proper variable naming
            boolean status = true;

            // Fix: Improved logging instead of e.printStackTrace()
            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info("Data processed successfully: " + status);
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error processing data", e);
        }
    }
}
