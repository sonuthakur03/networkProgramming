// Unit 3 - Lab 11 (Ch 3, Slide 80): HTTP GET with URL-encoded query parameters

package unit03_urls_and_uris;

import java.net.*;

public class Lab11_GetEncoded {
    public static void main(String[] args) {
        try {
            // Original data
            String name = "Gyanendra Yadav";

            // Encode data
            String encodedName = URLEncoder.encode(name, "UTF-8");

            // Create URL
            String address = "https://example.com/student" + "?name=" + encodedName;

            // Create URL object
            URL url = new URL(address);

            // Open connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Set GET method
            connection.setRequestMethod("GET");

            // Display request URL
            System.out.println("Request URL: " + url);

            // Get response code
            System.out.println("Response Code: " + connection.getResponseCode());

            connection.disconnect();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}