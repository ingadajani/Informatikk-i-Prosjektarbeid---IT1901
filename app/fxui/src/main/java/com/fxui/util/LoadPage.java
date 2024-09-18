package com.fxui.util;

import java.io.IOException;

import com.fxui.RepsAndRecordsUI;

public class LoadPage {
    
    public static void loadPage(String file) {
        try {
            RepsAndRecordsUI.setRoot(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
