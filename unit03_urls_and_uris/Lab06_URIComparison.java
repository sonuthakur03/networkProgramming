// Unit 3 - Lab 06 (Ch 3, Slide 32): URI equals() and compareTo()

package unit03_urls_and_uris;

import java.net.URI;
import java.net.URISyntaxException;

public class Lab06_URIComparison {
    public static void main(String[] args) {
        try {
            URI uri1 = new URI("https://www.w3schools.com/html/default.asp");
            URI uri2 = new URI("https://www.w3schools.com/html/default.asp");

            // Check equality
            if (uri1.equals(uri2)) {
                System.out.println("Both URIs are equal.");
            } else {
                System.out.println("URIs are different.");
            }

            // Compare URIs
            int result = uri1.compareTo(uri2);

            if (result == 0) {
                System.out.println("Comparison: Both are same.");
            } else if (result < 0) {
                System.out.println("URI1 comes before URI2.");
            } else {
                System.out.println("URI1 comes after URI2.");
            }

        } catch (URISyntaxException e) {
            System.out.println("Invalid URI: " + e.getMessage());
        }
    }
}
