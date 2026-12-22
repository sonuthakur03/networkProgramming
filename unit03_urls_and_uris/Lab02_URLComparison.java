// Unit 3 - Lab 02 (Ch 3, Slide 15): URL equality and sameFile() comparison

package unit03_urls_and_uris;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class Lab02_URLComparison {
    public static void main(String[] args) {
        try {
            URL url1 = URI.create("https://www.w3schools.com/html/default.asp").toURL();
            URL url2 = URI.create("https://www.w3schools.com/html/default.asp").toURL();

            // Compare URLs
            if (url1.equals(url2)) {
                System.out.println("URLs are equal.");
            } else {
                System.out.println("URLs are not equal.");
            }

            // Check whether they refer to the same file
            if (url1.sameFile(url2)) {
                System.out.println("Both refer to the same file.");
            } else {
                System.out.println("They do not refer to the same file.");
            }

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}
