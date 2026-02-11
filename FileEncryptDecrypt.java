import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Scanner;

public class FileEncryptDecrypt {

    private static SecretKey getKey(String password) throws Exception {
        byte[] key = password.getBytes("UTF-8");
        MessageDigest sha = MessageDigest.getInstance("SHA-1");
        key = sha.digest(key);
        key = Arrays.copyOf(key, 16); // 128 bit AES
        return new SecretKeySpec(key, "AES");
    }

    private static void processFile(int cipherMode, String key,
                                    File inputFile, File outputFile) throws Exception {

        SecretKey secretKey = getKey(key);
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(cipherMode, secretKey);

        FileInputStream fis = new FileInputStream(inputFile);
        byte[] inputBytes = new byte[(int) inputFile.length()];
        fis.read(inputBytes);

        byte[] outputBytes = cipher.doFinal(inputBytes);

        FileOutputStream fos = new FileOutputStream(outputFile);
        fos.write(outputBytes);

        fis.close();
        fos.close();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Encrypt File");
            System.out.println("2. Decrypt File");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter file path: ");
            String path = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            File inputFile = new File(path);

            if (choice == 1) {
                File encryptedFile = new File("encrypted.dat");
                processFile(Cipher.ENCRYPT_MODE, password, inputFile, encryptedFile);
                System.out.println("File Encrypted -> encrypted.dat");
            } else {
                File decryptedFile = new File("decrypted_output");
                processFile(Cipher.DECRYPT_MODE, password, inputFile, decryptedFile);
                System.out.println("File Decrypted -> decrypted_output");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
