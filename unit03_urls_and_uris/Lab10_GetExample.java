// Unit 3 - Lab 10 (Ch 3, Slide 76): HTTP GET request to a server-side page

package unit03_urls_and_uris;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class Lab10_GetExample {
    public static void main(String[] args) {
        try {
            // Create URL
            URL url = URI.create("https://www.w3schools.com/").toURL();

            // Open HTTP connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Set request method to GET
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // Get response code
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Read server response
            try (BufferedReader input = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {
                String line;
                int count = 0;
                while ((line = input.readLine()) != null && count < 10) {
                    System.out.println(line);
                    count++;
                }
            }

            connection.disconnect();

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}
