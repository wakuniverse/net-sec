// JAVASNOWFLOWSUPPORT
test1>snow -C -m "Can I meet you tommorow night at the River side" -p "1234" TG1057.txt Help.txt
Compressed by 43.09%
Message exceeded available space by approximately 1088.89%.
An extra 7 lines were added.

test1>snow -C -p "1234" Help.txt
Can I meet you tommorow night at the River side
test1>
//ended
//JAVAATBASHSUPPORT
public class Test1 {
    public static String atbash(String txt) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < txt.length(); i++) {
            char ch = txt.charAt(i);
            if (Character.isUpperCase(ch)) {
                stringBuilder.append((char) ('Z' - (ch - 'A')));
            } else if (Character.isLowerCase(ch)) {
                stringBuilder.append((char) ('z' - (ch - 'a')));
            } else {
                stringBuilder.append(ch);
            }
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        String text = "Can I meet u";
        System.out.println("Original text: " + text);
        System.out.println("Encrypted text: " + atbash(text));
        System.out.println("Decrypted text: " + atbash(atbash(text)));
    }
}
//ended
//JAVACAESERSUPPORT
public class Test1 {
    public static void main(String[] args) {
        String text = "Namal";
        int key = 3;
        String out = encrypt(text, key);
        System.out.println("Original: "+text);
        System.out.println("Encrypt: "+out);
        System.out.println("Decrypt: "+encrypt(out, 26-key));
    }

    private static String encrypt(String text, int key) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i=0; i<text.length(); i++){
            char ch = text.charAt(i);
            if(Character.isLowerCase(ch)){
                stringBuilder.append((char) (((ch - 'a' + key) % 26) + 'a'));
            } else if (Character.isUpperCase(ch)) {
                stringBuilder.append((char) (((ch - 'A' + key) % 26 ) + 'A'));
            }else {
                stringBuilder.append(ch);
            }
        }
        return stringBuilder.toString();
    }
}
//ended
//JAVAROT13
public class ROT13Cipher {
    public static String rot13(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                result.append((char) (((ch - 'a' + 13) % 26) + 'a'));
            } else if (ch >= 'A' && ch <= 'Z') {
                result.append((char) (((ch - 'A' + 13) % 26) + 'A'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String text = "Hello World!";
        String encryptedText = rot13(text);
        System.out.println("Encrypted/Decrypted Text: " + encryptedText);
    }
}
//ended.
//JAVARAILFENCECIPHER
public class RailFenceCipher { 
    // Encrypt text using the Rail Fence Cipher 
    public static String encrypt(String text, int key) { 
        char[][] rail = new char[key][text.length()]; 
        boolean down = false; 
        int row = 0, col = 0; 
        for (int i = 0; i < text.length(); i++) { 
            if (row == 0 || row == key - 1) { 
                down = !down;  
            } 
            rail[row][col++] = text.charAt(i);
            row += down ? 1 : -1; 
        } 
        StringBuilder result = new StringBuilder(); 
        for (int i = 0; i < key; i++) { 
            for (int j = 0; j < text.length(); j++) { 
                if (rail[i][j] != 0) { 
                    result.append(rail[i][j]); 
                } 
            } 
        } 
        return result.toString(); 
    } 
    public static void main(String[] args) { 
        String text = "HelloWorld"; 
        int key = 3; 
        String encryptedText = encrypt(text, key); 
        System.out.println("Encrypted Text: " + encryptedText); 
    } 
}
//.ended
//JAVAVIGENERECIPHER
public class VigenereCipher { 
    public static String encrypt(String text, String key) { 
        StringBuilder result = new StringBuilder(); 
        key = key.toLowerCase(); 
 
        for (int i = 0, j = 0; i < text.length(); i++) { 
            char ch = text.charAt(i); 
            if (Character.isLetter(ch)) { 
                char base = Character.isUpperCase(ch) ? 'A' : 'a'; 
                ch = (char) ((ch - base + (key.charAt(j % key.length()) - 'a')) % 26 + base); 
                j++;
            } 
            result.append(ch); 
        } 
        return result.toString(); 
    } 
    public static String decrypt(String text, String key) { 
        StringBuilder result = new StringBuilder(); 
        key = key.toLowerCase(); 
 
        for (int i = 0, j = 0; i < text.length(); i++) { 
            char ch = text.charAt(i); 
            if (Character.isLetter(ch)) { 
                char base = Character.isUpperCase(ch) ? 'A' : 'a'; 
                ch = (char) ((ch - base - (key.charAt(j % key.length()) - 'a') + 26) % 26 + base); 
                j++;
            } 
            result.append(ch); 
        } 
        return result.toString(); 
    } 
 
    public static void main(String[] args) { 
        String text = "Hello World!"; 
        String key = "key"; 
 
        String encryptedText = encrypt(text, key); 
        System.out.println("Encrypted Text: " + encryptedText); 
 
        String decryptedText = decrypt(encryptedText, key); 
        System.out.println("Decrypted Text: " + decryptedText); 
    } 
} 
//ended.
//XSSSUPPORT
@RestController
public class XSSController {
    @GetMapping("/xss")
    public String vulnerable(@RequestParam String text) {
        return "<h2>You entered: " + text + "</h2>";
    }
}
//http://localhost:8080/xss?text=<script>alert('XSS')</script>

@RestController
public class SafeXSSController {

    @GetMapping("/safe")
    public String safe(@RequestParam String text) {

        String safeText = text
                .replace("<", "&lt;")
                .replace(">", "&gt;");

        return "<h2>You entered: " + safeText + "</h2>";
    }
}
//http://localhost:8080/xss?text=<script>alert('XSS')</script>
//ended.
//SYMMETRICKEYENCRYPT
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;

public final class AESGCM {
    private static final String CIPHER = "AES/GCM/NoPadding";
    private static final int AES_KEY_BITS = 256;
    private static final int GCM_IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;
    private static final SecureRandom RNG = new SecureRandom();

    public static SecretKey generateKey() throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("AES");
        kg.init(AES_KEY_BITS, RNG);
        return kg.generateKey();
    }
    public static String encrypt(SecretKey key, byte[] plaintext) throws Exception {
        byte[] iv = new byte[GCM_IV_BYTES];
        RNG.nextBytes(iv);
        GCMParameterSpec spec = new GCMParameterSpec(GCM_TAG_BITS, iv);
        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.ENCRYPT_MODE, key, spec);
        byte[] ciphertext = cipher.doFinal(plaintext);

        // prepend IV for transport: IV || ciphertext
        byte[] out = new byte[iv.length + ciphertext.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(ciphertext, 0, out, iv.length, ciphertext.length);
        return Base64.getEncoder().encodeToString(out);
    }
    public static byte[] decrypt(SecretKey key, String b64IvAndCiphertext) throws Exception {
        byte[] ivAndCipher = Base64.getDecoder().decode(b64IvAndCiphertext);
        byte[] iv = new byte[GCM_IV_BYTES];
        System.arraycopy(ivAndCipher, 0, iv, 0, GCM_IV_BYTES);
        byte[] ciphertext = new byte[ivAndCipher.length - GCM_IV_BYTES];
        System.arraycopy(ivAndCipher, GCM_IV_BYTES, ciphertext, 0, ciphertext.length);

        GCMParameterSpec spec = new GCMParameterSpec(GCM_TAG_BITS, iv);
        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.DECRYPT_MODE, key, spec);
        return cipher.doFinal(ciphertext);
    }
    // Example usage
    public static void main(String[] args) throws Exception {
        SecretKey key = generateKey();
        String ciphertext = encrypt(key, "A".getBytes("UTF-8"));
        System.out.println("Ciphertext: " + ciphertext);
        byte[] plaintext = decrypt(key, ciphertext);
        System.out.println("Plaintext: " + new String(plaintext, "UTF-8"));
    }
}
//ended
//ASYMMETRICKEYENCRYPT
import java.security.*;
import javax.crypto.Cipher;
import java.util.Base64;
public final class RSAOAEP {
    private static final String RSA_ALG = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";

    public static KeyPair generateKeyPair(int keySize) throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(keySize, new SecureRandom());
        return kpg.generateKeyPair();
    }
    public static String encrypt(PublicKey publicKey, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(RSA_ALG);
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] cipherBytes = cipher.doFinal(plaintext);
        return Base64.getEncoder().encodeToString(cipherBytes);
    }
    public static byte[] decrypt(PrivateKey privateKey, String b64Ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(RSA_ALG);
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] cipherBytes = Base64.getDecoder().decode(b64Ciphertext);
        return cipher.doFinal(cipherBytes);
    }
    // Example usage
    public static void main(String[] args) throws Exception {
        KeyPair kp = generateKeyPair(2048);
        String c = encrypt(kp.getPublic(), "A".getBytes("UTF-8"));
        System.out.println("RSA cipher: " + c);
        System.out.println("RSA plain: " + new String(decrypt(kp.getPrivate(), c), "UTF-8"));
    }
}
//ended
//SHASUPPORT
import java.security.MessageDigest;
import java.util.Base64;
public final class Hashing {
    public static String sha256Base64(byte[] input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(input);
        return Base64.getEncoder().encodeToString(digest);
    }
    public static String sha512Hex(byte[] input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-512");
        byte[] d = md.digest(input);
        StringBuilder sb = new StringBuilder(d.length * 2);
        for (byte b : d) sb.append(String.format("%02x", b));
        return sb.toString();
    }
    public static void main(String[] args) throws Exception {
        String s = "A";
        System.out.println("SHA-256 (Base64): " + sha256Base64(s.getBytes("UTF-8")));
        System.out.println("SHA-512 (hex): " + sha512Hex(s.getBytes("UTF-8")));
    }
}
//ended
//Nmap –F –n –Pn 






































