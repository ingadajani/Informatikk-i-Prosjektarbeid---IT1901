package com.core;

/**
 * Validates the eMail according to the EMAIL_PATTERN.
 */
public class EmailValidation {

  private static final String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

  /*
   * PASSWORD REQUIREMENTS:
   * At least 8 characters long
   * Contains at least one uppercase letter
   * Contains at least one lowercase letter
   * Contains at least one digit
   * Contains at least one special character
   */

  public static boolean validateEmail(String eMail) {
    return eMail
        .matches(EMAIL_PATTERN);
  }
}
