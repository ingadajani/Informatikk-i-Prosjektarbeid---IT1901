package com.rest;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.core.Bruker;


public interface FileSavingAPI {
    void saveToFile(Bruker bruker) throws IOException;
    Map<String, List<String>> loadExistingData() throws IOException;
}
