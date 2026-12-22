// Unit 3 - Lab 03 (Ch 3, Slides 18, 38): Create and display a URI

package unit03_urls_and_uris;

import java.net.URI;
import java.net.URISyntaxException;

public class Lab03_URIDemo {
    public static void main(String[] args) {
        try {
            // Create URI object
            URI uri = new URI("https://www.w3schools.com/html/default.asp");

            // Display URI
            System.out.println("URI: " + uri);

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }
}
