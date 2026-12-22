// Unit 3 - Lab 09 (Ch 3, Slide 73): Encode x-www-form-urlencoded form data

package unit03_urls_and_uris;

import java.net.*;

public class Lab09_FormData {
    public static void main(String[] args) {
        try {
            // Form data
            String name = "Gyanendra Yadav";
            String course = "BCA";

            // Encode individual values
            String encodedName = URLEncoder.encode(name, "UTF-8");
            String encodedCourse = URLEncoder.encode(course, "UTF-8");

            // Create form-urlencoded data
            String formData = "name=" + encodedName + "&course=" + encodedCourse;

            // Display result
            System.out.println("Form Data: ");
            System.out.println(formData);
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
