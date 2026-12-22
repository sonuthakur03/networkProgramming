// Unit 5 - Lab 03 (Ch 5, Slides 32, 36): Read HTTP header fields via HttpURLConnection

package unit05_url_connections;

import java.io.*;
import java.net.*;

public class Lab03_HttpUrlConnectionEx {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        try {
            URL url = new URL("https://www.youtube.com/watch?v=rJEB-0yCjKw");
            //httpconnection
            HttpURLConnection urlcon = (HttpURLConnection)url.openConnection();//connection to website
            // url information read
            InputStream stream = urlcon.getInputStream(); //data read from url
            for(int i = 1; i <= 8; i++) {
                System.out.println(urlcon.getHeaderFieldKey(i) + " - " + urlcon.getHeaderField(i));
            }

            urlcon.disconnect();
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
}