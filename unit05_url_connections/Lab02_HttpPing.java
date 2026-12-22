// Unit 5 - Lab 02 (Ch 5, Slide 21): Check website reachability via HTTP HEAD

package unit05_url_connections;

import java.net.HttpURLConnection;
import java.net.URL;

public class Lab02_HttpPing {
    public static void main(String[] args) {

        String website = "https://www.google.com"; // Website to check

        try {
            // Create URL object
            URL url = new URL(website);

            // Open HTTP connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // Set request method (HEAD is faster than GET)
            conn.setRequestMethod("HEAD");

            // Set timeout (5 seconds)
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            // Get response code from server
            int responseCode = conn.getResponseCode();

            // If response code is between 200-399, website is reachable
            if (responseCode >= 200 && responseCode < 400) {
                System.out.println("Website is reachable ");
                System.out.println("Response Code: " + responseCode);
            } else {
                System.out.println("Website is NOT reachable");
                System.out.println("Response Code: " + responseCode);
            }

        } catch (Exception e) {
            System.out.println("Website is NOT reachable");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
