package com.mycompany.doproject;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class HomepageController implements Initializable {

    @FXML
    private void handleInsertTask(ActionEvent event) throws IOException {
        Parent ggg = FXMLLoader.load(getClass().getResource("insertTask.fxml"));
        Scene scene = new Scene(ggg);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
         ggg.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
                
        stage.show();
    }

    @FXML
    private void handleViewTask(ActionEvent event) throws IOException {
        Parent fff = FXMLLoader.load(getClass().getResource("Viewtask.fxml"));
        Scene scene = new Scene(fff);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
                 fff.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
}
