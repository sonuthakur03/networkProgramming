// Unit 3 - Lab 07 (Ch 3, Slides 59, 68): Encode text using URLEncoder

package unit03_urls_and_uris;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Lab07_URLEncoderDemo {
    public static void main(String[] args) {
        // Original text
        String text = "Hello World & Java";

        // Encode the text
        String encoded = URLEncoder.encode(text, StandardCharsets.UTF_8);

        // Display original and encoded text
        System.out.println("Original Text: " + text);
        System.out.println("Encoded Text: " + encoded);
    }
}
