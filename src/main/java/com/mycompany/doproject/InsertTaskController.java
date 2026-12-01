package com.mycompany.doproject;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class InsertTaskController implements Initializable {

    @FXML private TextField titleField;
    @FXML private TextField locationField;
    @FXML private TextArea notesArea;
    @FXML private DatePicker datePicker;
    @FXML private MenuButton hourMenuButton;
    @FXML private MenuButton minitMenuButton;
    @FXML private MenuButton ampmMenuButton;

    private String selectedHour = "";
    private String selectedMinute = "";
    private String selectedAmPm = "";

    private Task editTask = null; 

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        for (MenuItem item : hourMenuButton.getItems()) {
            item.setOnAction(event -> {
                selectedHour = item.getText();
                hourMenuButton.setText(selectedHour);
            });
        }

        for (MenuItem item : minitMenuButton.getItems()) {
            item.setOnAction(event -> {
                selectedMinute = item.getText();
                minitMenuButton.setText(selectedMinute);
            });
        }

        for (MenuItem item : ampmMenuButton.getItems()) {
            item.setOnAction(event -> {
                selectedAmPm = item.getText();
                ampmMenuButton.setText(selectedAmPm);
            });
        }
    }

    public void loadTask(Task task) {
        this.editTask = task;
        titleField.setText(task.getTitle());
        locationField.setText(task.getLocation());
        notesArea.setText(task.getNotes());
        datePicker.setValue(java.time.LocalDate.parse(task.getTask_date()));
        selectedHour = task.getHour();
        hourMenuButton.setText(selectedHour);
        selectedMinute = task.getMinut();
        minitMenuButton.setText(selectedMinute);
        selectedAmPm = task.getAmPm(); 
        ampmMenuButton.setText(selectedAmPm);
    }

    @FXML
    private void handleDoneAction() {
        if (editTask != null) {
            updateTask();
        } else {
            insertTask();
        }

        goToViewPage();
    }

    private void insertTask() {
        String title = titleField.getText();
        String location = locationField.getText();
        String notes = notesArea.getText();
        String date = datePicker.getValue() != null ? datePicker.getValue().toString() : "";

        if (title.isEmpty() || location.isEmpty() || date.isEmpty() ||
                selectedHour.isEmpty() || selectedMinute.isEmpty() || selectedAmPm.isEmpty()) {
            System.out.println("Please fill all required fields.");
            return;
        }

        String sql = "INSERT INTO tasks(title, location, task_date, notes, hour, minut, ampm) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = databasetodo.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, location);
            pstmt.setString(3, date);
            pstmt.setString(4, notes);
            pstmt.setString(5, selectedHour);
            pstmt.setString(6, selectedMinute);
            pstmt.setString(7, selectedAmPm);

            pstmt.executeUpdate();
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateTask() {
        String sql = "UPDATE tasks SET title=?, location=?, task_date=?, notes=?, hour=?, minut=?, ampm=? WHERE id=?";

        try (Connection conn = databasetodo.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, titleField.getText());
            pstmt.setString(2, locationField.getText());
            pstmt.setString(3, datePicker.getValue().toString());
            pstmt.setString(4, notesArea.getText());
            pstmt.setString(5, selectedHour);
            pstmt.setString(6, selectedMinute);
            pstmt.setString(7, selectedAmPm);
            pstmt.setInt(8, editTask.getId());

            pstmt.executeUpdate();
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void goToViewPage() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Viewtask.fxml"));
            Stage stage = (Stage) titleField.getScene().getWindow();
            stage.setScene(new Scene(root));
             root.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
                stage.show();
          
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        titleField.clear();
        locationField.clear();
        notesArea.clear();
        datePicker.setValue(null);
        hourMenuButton.setText("Hour");
        minitMenuButton.setText("Minute");
        ampmMenuButton.setText("AM/PM");
        selectedHour = selectedMinute = selectedAmPm = "";
        editTask = null;
    }
}
