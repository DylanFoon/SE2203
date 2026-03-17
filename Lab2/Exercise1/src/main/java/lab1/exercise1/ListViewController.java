package lab1.exercise1;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.fxml.Initializable;
import javafx.scene.control.SelectionMode;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ListViewController implements Initializable{
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private ListView<String> lvItem;
    @FXML
    private ArrayList<String> lvList = new ArrayList<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        lvList.add("Poodle");
        lvList.add("Great Dane");
        lvList.add("Labrador");
        lvList.add("Terrier");

        //adding to listView
        lvItem.getItems().addAll(lvList);


        lvItem.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    private Button listViewBtn;
    @FXML
    private Label selectedItem;
    @FXML
    void displaySelectedItem() {
        ObservableList<String> selectedItems = lvItem.getSelectionModel().getSelectedItems();
        ObservableList<Integer> selectedIndices = lvItem.getSelectionModel().getSelectedIndices();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < selectedItems.size(); i++) {
            sb.append(selectedIndices.get(i)).append("-").append(selectedItems.get(i)).append("\n");
        }
        selectedItem.setText(sb.toString());
    }

}
