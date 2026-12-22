// Unit 5 - Lab 01 (Ch 5, Slide 11): Read data / download web page via URLConnection

package unit05_url_connections;

//Write a program to download a web page of a given web address.

import java.io.*;
import java.net.*;
public class Lab01_ReadDataURL {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        try {
            URL url = new URL("https://www.youtube.com/");
            URLConnection urlcon = url.openConnection();//connection to website
            // url information read
            InputStream stream = urlcon.getInputStream(); //data read from url
            // website first character to last , all data will be displayed.
            int i;
            while((i=stream.read())!=-1) {
                System.out.print((char)i);
            }
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
}