package z2;

import javax.crypto.SecretKey;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Szyfrowany Komunikator ===");

        SecretKey key = KeyGenExample.generateKey();

        System.out.print("Wpisz wiadomość: ");
        String message = scanner.nextLine();

        byte[] iv = CryptoAES.generateIV();

        byte[] encrypted = CryptoAES.encrypt(message, key, iv);

        FileManager.saveToFile("notatka.enc", encrypted);

        System.out.println("Zapisano zaszyfrowaną wiadomość.");

        byte[] readData = FileManager.readFromFile("notatka.enc");

        String decrypted = CryptoAES.decrypt(readData, key, iv);

        System.out.println("Odszyfrowano: " + decrypted);

        System.out.print("Podaj regex do wyszukania: ");
        String regex = scanner.nextLine();

        SearchUtil.search(decrypted, regex);
    }
}