package com.mycompany.doproject;

import java.net.URL;
import java.sql.*;
import java.util.*;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ViewtaskController implements Initializable {

    @FXML private ListView<Task> taskListView;

    @FXML private Button notesButton;
    @FXML private Button completeButton;
    @FXML private Button editButton;

    @FXML private MenuItem timeMenuItem;
    @FXML private MenuItem titleMenuItem;
    @FXML private MenuItem locationMenuItem;

    @FXML private MenuItem ascMenuItem;
    @FXML private MenuItem descMenuItem;

    @FXML private MenuButton sortMenuButton;
    @FXML private MenuButton orderMenuButton;

    private ObservableList<Task> tasksList = FXCollections.observableArrayList();

    private String currentSortField = "time";
    private String currentOrder = "ASC";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadTasksFromDB();
        setupButtons();
        setupSorting();
    }

    private void loadTasksFromDB() {
        tasksList.clear();

        String sql = "SELECT id, title, location, task_date, notes, hour, minut, ampm FROM tasks";

        try (Connection conn = databasetodo.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Task t = new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("location"),
                        rs.getString("task_date"),
                        rs.getString("notes"),
                        rs.getString("hour"),
                        rs.getString("minut"),
                        rs.getString("ampm")
                );
                tasksList.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        taskListView.setItems(tasksList);
    }
    private void setupButtons() {
        notesButton.setOnAction(event -> {
            Task selected = taskListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("No Task Selected", "Please select a task.");
                return;
            }

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Notes.fxml"));
                Parent root = loader.load();
                NotesController controller = loader.getController();
                controller.setTask(selected);

                Stage stage = new Stage();
                stage.setTitle("Task Notes");
                stage.setScene(new Scene(root));
                 root.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
                stage.show();
             

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

       
        completeButton.setOnAction(event -> {
            Task selected = taskListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("No Task Selected", "Please select a task to delete.");
                return;
            }
            deleteTask(selected.getId());
            loadTasksFromDB();
        });
        editButton.setOnAction(event -> {
            Task selected = taskListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert("No Task Selected", "Please select a task to edit.");
                return;
            }
            openEditTask(selected);
        });
    }
    private void openEditTask(Task task) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Inserttask.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Edit Task");
            stage.setScene(new Scene(root));
            InsertTaskController controller = loader.getController();
            controller.loadTask(task);
 root.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
               
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";

        try (Connection conn = databasetodo.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupSorting() {
        timeMenuItem.setOnAction(e -> { currentSortField = "time"; applySort(); });
        titleMenuItem.setOnAction(e -> { currentSortField = "title"; applySort(); });
        locationMenuItem.setOnAction(e -> { currentSortField = "location"; applySort(); });
        ascMenuItem.setOnAction(e -> { currentOrder = "ASC"; applySort(); });
        descMenuItem.setOnAction(e -> { currentOrder = "DESC"; applySort(); });
    }

    private void applySort() {
        Comparator<Task> comparator = null;

        switch (currentSortField) {
            case "title":
                comparator = Comparator.comparing(Task::getTitle);
                break;
            case "location":
                comparator = Comparator.comparing(Task::getLocation);
                break;
            case "time":
                comparator = Comparator.comparing(t -> t.getHour() + ":" + t.getMinut() + " " + t.getAmPm());
                break;
        }

        if ("DESC".equals(currentOrder)) {
            comparator = comparator.reversed();
        }

        FXCollections.sort(tasksList, comparator);
        taskListView.setItems(tasksList);
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
