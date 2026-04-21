package system.democode;

import org.mindrot.jbcrypt.BCrypt;

public class EncryptorFinal {

    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public boolean checkPassword(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }

    public static void main (String[] args){
        String password1 = "password";
        String encrypted = hashPassword(password1);
//        System.out.println(encrypted);
//        System.out.println("Encrypted password: " + encryptString(password));
        System.out.println(BCrypt.checkpw(password1, encrypted));
    }
}
