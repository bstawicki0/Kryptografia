package z2;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class KeyGenExample {

    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        return keyGen.generateKey();
    }

    public static void main(String[] args) throws Exception {
        SecretKey key = generateKey();
        System.out.println("Klucz: " + key);
    }
}