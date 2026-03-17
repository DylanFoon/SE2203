module lab1.exercise2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens lab1.exercise2 to javafx.fxml;
    exports lab1.exercise2;
}