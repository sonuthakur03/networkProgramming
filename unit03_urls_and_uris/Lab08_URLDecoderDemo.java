// Unit 3 - Lab 08 (Ch 3, Slides 64, 70): Decode text using URLDecoder

package unit03_urls_and_uris;

import java.net.*;

public class Lab08_URLDecoderDemo {
    public static void main(String[] args) {
        try {
            // Encoded text
            String encoded = "Hello+World+%26+Java";

            // Decode the text
            String decoded = URLDecoder.decode(encoded, "UTF-8");

            // Display encoded and decoded text
            System.out.println("Encoded Text: " + encoded);
            System.out.println("Decoded Text: " + decoded);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
