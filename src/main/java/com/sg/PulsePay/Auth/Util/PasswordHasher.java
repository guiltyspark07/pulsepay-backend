package com.sg.PulsePay.Auth.Util;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class PasswordHasher {

        public static String hashPass(String rawPassword){
            return BCrypt.hashpw(rawPassword, BCrypt.gensalt());
        }

        public static boolean matchPass(String password, String hashedPassword){
            return BCrypt.checkpw(password, hashedPassword);
        }
}
