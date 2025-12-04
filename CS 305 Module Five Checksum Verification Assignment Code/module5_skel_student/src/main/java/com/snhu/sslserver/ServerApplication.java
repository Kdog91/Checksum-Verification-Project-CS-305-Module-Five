package com.snhu.sslserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@SpringBootApplication
@RestController
public class ServerApplication {  // Or ChecksumApplication if you renamed it

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

    @RequestMapping("/checksum")
    public String getChecksum() throws NoSuchAlgorithmException {
        String uniqueData = "Kevin Simmons";
        String algorithm = "SHA-256";
        
        MessageDigest md = MessageDigest.getInstance(algorithm);
        byte[] hash = md.digest(uniqueData.getBytes());
        String checksum = bytesToHex(hash);
        
        return "Data: " + uniqueData + 
               "<br/>Algorithm: " + algorithm + 
               "<br/>Checksum: " + checksum;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
}