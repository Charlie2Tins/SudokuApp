module com.example.sudokuapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sudokuapp to javafx.fxml;
    exports com.example.sudokuapp;
}