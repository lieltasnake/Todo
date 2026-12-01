package com.mycompany.doproject;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class NotesController implements Initializable {

    @FXML private TextArea notesTextArea;
    @FXML private Button backButton;
    @FXML private Button saveButton;

    private Task task;

    public void setTask(Task task) {
        this.task = task;
        notesTextArea.setText(task.getNotes());
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        backButton.setOnAction(e -> {
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.close();
        });
        if (saveButton != null) {
            saveButton.setOnAction(e -> saveNotes());
        }
    }

    private void saveNotes() {
        if (task == null) return;

        String updatedNotes = notesTextArea.getText();
        String sql = "UPDATE tasks SET notes=? WHERE id=?";
        try (Connection conn = databasetodo.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, updatedNotes);
            ps.setInt(2, task.getId());
            ps.executeUpdate();
            task.setNotes(updatedNotes);
            showAlert("Success", "Notes updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String msg) {
        javafx.scene.control.Alert a = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
