module com.mycompany.doproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
      requires java.sql;

    opens com.mycompany.doproject to javafx.fxml;
    exports com.mycompany.doproject;
}
