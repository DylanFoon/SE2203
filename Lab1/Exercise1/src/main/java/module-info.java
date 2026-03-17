module lab1.exercise1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens lab1.exercise1 to javafx.fxml;
    exports lab1.exercise1;
}