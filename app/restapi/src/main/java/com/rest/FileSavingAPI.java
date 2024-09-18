package com.rest;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.core.User;


public interface FileSavingAPI {
    void saveToFile(User bruker) throws IOException;
    Map<String, List<String>> loadExistingData() throws IOException;
}
