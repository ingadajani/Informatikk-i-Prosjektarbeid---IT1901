package com.fxui.util;

import com.fxui.RepsAndRecordsUi;
import java.io.IOException;

/**
 * Class for reduction of code.
 */
public class LoadPage {

  /**
   * Sets the scene to a new FXML scene.

   * @param file the fxml document to load.
   */
  public static void loadPage(String file) {
    try {
      RepsAndRecordsUi.setRoot(file);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
