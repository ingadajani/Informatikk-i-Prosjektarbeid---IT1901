package com.fxui;

public class UserManagerAccessProvider {

  private static UserManagerAccess instance;

  private UserManagerAccessProvider() {
    // Private constructor to prevent instantiation
  }

  public static UserManagerAccess getInstance() {
    if (instance == null) {
      throw new IllegalStateException("UserManagerAccess instance has not been set.");
    }
    return instance;
  }

  public static void setInstance(UserManagerAccess userManagerAccess) {
    instance = userManagerAccess;
  }
}
