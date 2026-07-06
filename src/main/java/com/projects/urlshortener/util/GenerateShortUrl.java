package com.projects.urlshortener.util;

import org.springframework.stereotype.Component;

public class GenerateShortUrl {
    public static String generateShortUrl(String longUrl) {
        String s = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder shortUrl = new StringBuilder();
        for(int i=0;i<6;i++) {
            int index = (int) (Math.random() * s.length());
            shortUrl.append(s.charAt(index));
        }

        /* or
         Random random = new Random();
         shortUrl.append(s.charAt(random.nextInt(s.length())));
        */
        return shortUrl.toString();
    }
}
