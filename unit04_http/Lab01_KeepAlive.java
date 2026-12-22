// Unit 4 - Lab 01 (Ch 4, Slide 6): HTTP Keep-Alive persistent connection

package unit04_http;

import java.net.*;
import java.io.*;

public class Lab01_KeepAlive {
    public static void main(String[] args) {
        try {
            // Create URL
            URL url = new URL("https://www.w3schools.com/");

            // Open connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Set GET method
            connection.setRequestMethod("GET");

            // Request persistent connection
            connection.setRequestProperty(
                    "Connection",
                    "keep-alive"
            );

            // Get response code
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Read response
            BufferedReader input = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            while ((line = input.readLine()) != null) {
                System.out.println(line);
            }
            input.close();
            connection.disconnect();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}