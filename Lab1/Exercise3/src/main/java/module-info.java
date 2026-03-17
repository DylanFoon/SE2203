module lab1.exercise3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens lab1.exercise3 to javafx.fxml;
    exports lab1.exercise3;
}