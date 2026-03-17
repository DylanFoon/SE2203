module lab2.exercise3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens lab2.exercise3 to javafx.fxml;
    exports lab2.exercise3;
}