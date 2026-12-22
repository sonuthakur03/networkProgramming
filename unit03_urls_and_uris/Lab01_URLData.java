// Unit 3 - Lab 01 (Ch 3, Slides 6-7): Demonstrate URL class methods

package unit03_urls_and_uris;

//Write a program to demonstrate URL Class.

import java.net.*;

public class Lab01_URLData {

    public static void main(String[] args) {

        try {
            URL url = new URL("https://www.youtube.com/watch?v=cbQ3H9i4tew");

            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host Name: " + url.getHost());
            System.out.println("Port Number: " + url.getPort());
            System.out.println("File Name: " + url.getFile());
            System.out.println("Query is: " + url.getQuery());
            System.out.println("Default port is: " + url.getDefaultPort());
            System.out.println("String is " + url.toString());
            System.out.println("Path: " + url.getPath());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}