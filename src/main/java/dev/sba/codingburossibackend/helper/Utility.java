package dev.sba.codingburossibackend.helper;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

public class Utility {
    public static byte[] getHash(String data)  {
        MessageDigest digest = null;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        byte[] encodedhash = digest.digest(data.getBytes(StandardCharsets.UTF_8));
        return encodedhash;

    }
}
