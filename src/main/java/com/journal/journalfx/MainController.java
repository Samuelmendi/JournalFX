package com.journal.journalfx;

import com.journal.database.*;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class MainController {
    private DatabaseConnection db = new DatabaseConnection();
    @FXML
    private TextArea thoughtField;

}
