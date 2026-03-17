module assignment_2.assignment_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens assignment_2.assignment_2 to javafx.fxml;
    exports assignment_2.assignment_2;
}