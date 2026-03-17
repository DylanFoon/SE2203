module lab1.exercise2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens lab2.exercise2 to javafx.fxml;
    exports lab2.exercise2;
}