package com.rest;

import java.io.IOException;
import com.gruppe25.Bruker;


public interface FileSavingAPI {
    void saveAllUsers(String fileName) throws IOException;
    void loadAllUsers(String fileName) throws IOException;
    void saveUser(Bruker bruker, String fileName) throws IOException;
    void loadUser(String username, String fileName) throws IOException;
}
