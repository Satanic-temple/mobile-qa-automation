package APIUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

public class WalletEncryptionUtil {

    private static final String CASHBACK_KEY = "82a02cd760fba014847e5b942a9f7cb0ec9f5ebe5a7707cc2c3d6096d13408bc";

    /**
     * Encrypts loyalty_id and customer_id using AES-256-CBC
     * Equivalent to JavaScript walletEncryption function
     *
     * @param loyaltyId  The loyalty ID
     * @param customerId The customer ID
     * @return Map containing request_iv and request_key
     */
    public static Map<String, String> walletEncryption(String loyaltyId, String customerId) throws Exception {
        return walletEncryption(loyaltyId, customerId, CASHBACK_KEY);
    }

    /**
     * Encrypts loyalty_id and customer_id using AES-256-CBC with custom key
     *
     * @param loyaltyId     The loyalty ID
     * @param customerId    The customer ID
     * @param encryptionKey The encryption key in hex format
     * @return Map containing request_iv and request_key
     */
    public static Map<String, String> walletEncryption(String loyaltyId, String customerId, String encryptionKey) throws Exception {
        // Generate random 16-byte IV
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        // Convert hex key to bytes
        byte[] keyBytes = hexStringToByteArray(encryptionKey);

        // Combine sources with delimiter
        String combinedData = loyaltyId + "|" + customerId;

        // Create cipher
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

        // Encrypt
        byte[] encryptedBytes = cipher.doFinal(combinedData.getBytes("UTF-8"));

        // Convert to hex strings
        String requestIv = byteArrayToHexString(iv);
        String requestKey = byteArrayToHexString(encryptedBytes);

        Map<String, String> result = new HashMap<>();
        result.put("request_iv", requestIv);
        result.put("request_key", requestKey);

        return result;
    }

    private static byte[] hexStringToByteArray(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        }
        return data;
    }

    private static String byteArrayToHexString(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
