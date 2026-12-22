// Unit 3 - Lab 05 (Ch 3, Slides 30, 43): Resolve a relative URI against a base URI

package unit03_urls_and_uris;

import java.net.URI;
import java.net.URISyntaxException;

public class Lab05_URIResolve {
    public static void main(String[] args) {
        try {
            // Base URI
            URI base = new URI("https://www.w3schools.com/html/default.asp");

            // Relative URI
            URI relative = new URI("notes.html");

            // Resolve relative URI against the base
            URI result = base.resolve(relative);

            System.out.println("Base URI: " + base);
            System.out.println("Relative URI: " + relative);
            System.out.println("Resolved URI: " + result);

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }
}
