module assignment_2.assignment_2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.management;


    opens assignment_3.assignment_3 to javafx.fxml;
    exports assignment_3.assignment_3;
}