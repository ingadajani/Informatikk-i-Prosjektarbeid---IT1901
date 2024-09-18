package com.core;

public class PasswordValidation {
    
    private static final String PASSWORD_PATTERN = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
    
    /*
     * PASSWORD REQUIREMENTS:
     * At least 8 characters long
     * Contains at least one uppercase letter
     * Contains at least one lowercase letter
     * Contains at least one digit
     * Contains at least one special character
     */

    public static boolean validatePassword(String password) {
        return password.matches(PASSWORD_PATTERN); //TRUE så er passordet ok, FALSE passordet er ikke OK
    }
}
