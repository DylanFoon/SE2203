package lab2.exercise2;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ComboBoxController implements Initializable{
    @FXML
    private Label name;

    @FXML
    private ComboBox<String> comboBox;

    @Override
    public void initialize(URL location, ResourceBundle resources){
        comboBox.getItems().addAll("Will","Megan","Amanda","Tyler");


    }

    @FXML
    void displaySelectedName() {
        name.setText(comboBox.getSelectionModel().getSelectedItem() + "!");
    }


}
