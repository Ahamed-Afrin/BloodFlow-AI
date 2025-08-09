package net.blood.jsp.jdbc.util;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

public class PasswordUtil {
    private static final int ITERATIONS = 10000;
    private static final int KEY_LENGTH = 256;
    private static final SecureRandom RANDOM = new SecureRandom();
    
    public static String generateSalt() {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    public static String hashPassword(String password, String salt2) throws InvalidKeySpecException {
        try {
            byte[] salt = null ;
			byte[] saltBytes = Base64.getDecoder().decode(salt);
            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(), 
                saltBytes, 
                ITERATIONS, 
                KEY_LENGTH
            );
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = skf.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error while hashing password", e);
        }
    }
    
    public static boolean verifyPassword(String password, String hashedPassword, String salt) throws InvalidKeySpecException {
        String newHash = hashPassword(password, salt);
        return newHash.equals(hashedPassword);
    }

	public static String hashPassword(String password) {
		// TODO Auto-generated method stub
		return null;
	}

	
}
