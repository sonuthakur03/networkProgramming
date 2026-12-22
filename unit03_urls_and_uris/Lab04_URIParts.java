// Unit 3 - Lab 04 (Ch 3, Slide 28): Extract parts of a URI

package unit03_urls_and_uris;

import java.net.URI;
import java.net.URISyntaxException;

public class Lab04_URIParts {
    public static void main(String[] args) {
        try {
            // Create URI
            URI uri = new URI("https://www.w3schools.com/html/default.asp");

            // Display URI parts
            System.out.println("URI: " + uri);
            System.out.println("Scheme: " + uri.getScheme());
            System.out.println("Host: " + uri.getHost());
            System.out.println("Port: " + (uri.getPort() == -1 ? "not specified" : uri.getPort()));
            System.out.println("Path: " + uri.getPath());
            System.out.println("Query: " + (uri.getQuery() == null ? "none" : uri.getQuery()));
            System.out.println("Fragment: " + (uri.getFragment() == null ? "none" : uri.getFragment()));
            System.out.println("Authority: " + uri.getAuthority());

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }
}
