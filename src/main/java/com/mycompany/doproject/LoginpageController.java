package com.mycompany.doproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.*;

public class LoginpageController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel; 
    @FXML
    private void handleLogin(ActionEvent event) {

        String user = usernameField.getText().trim();
        String pass = passwordField.getText().trim();
        messageLabel.setText("");

        if (user.isEmpty() || pass.isEmpty()) {
            messageLabel.setText("Erorr Please fill BOTH fields!");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/tododb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";
        String dbPass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, dbUser, dbPass);

            String sql = "SELECT * FROM logintb WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Parent root = FXMLLoader.load(getClass().getResource("homepage.fxml"));
                
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root));
               root.getStylesheets().add(getClass().getResource("/com/mycompany/doproject/style/style.css").toExternalForm());
                stage.show();

            } else {
                messageLabel.setText("Invalid Username or Password!");
            }  

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setText("Database Error!");
          
        }
    }
    @FXML
    private void handleRegister(ActionEvent event) {

        String user = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        messageLabel.setText("");

        if (user.isEmpty() || pass.isEmpty()) {
            messageLabel.setText("Enter username & password to register!");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/tododb?useSSL=false&serverTimezone=UTC";
        String dbUser = "root";
        String dbPass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
            String checkSQL = "SELECT * FROM logintb WHERE username=?";
            PreparedStatement checkPS = conn.prepareStatement(checkSQL);
            checkPS.setString(1, user);

            ResultSet checkRS = checkPS.executeQuery();

            if (checkRS.next()) {
                messageLabel.setText("User already exists!");
                return;
            }
            String insertSQL = "INSERT INTO logintb(username, password) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertSQL);
            ps.setString(1, user);
            ps.setString(2, pass);

            ps.executeUpdate();
            messageLabel.setText("Registration successful!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setText("Registration Failed!");
        }
    }
    @FXML
    private void handleCancel(ActionEvent event) {
        usernameField.clear();
        passwordField.clear();
        messageLabel.setText("");
    }
}
