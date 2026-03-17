
package lab1.exercise3;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TitledPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.net.URL;
import java.util.ResourceBundle;

public class BeautifulFlowersController implements Initializable {
    @FXML
    private ImageView flowersImageView;
    @FXML
    private Label flowersNote;
    @FXML
    private RadioButton roseRadioButton;
    @FXML
    private RadioButton callaLilyRadioButton;
    @FXML
    private RadioButton cannaRadioButton;
    @FXML
    private RadioButton bleedingHeartRadioButton;
    @FXML
    private RadioButton cherryBlossomRadioButton;
    @FXML
    private TitledPane aboutMe;
    @FXML
    private Image rose;
    @FXML
    private Image callaLily;
    @FXML
    private Image canna;
    @FXML
    private Image bleedingHeart;
    @FXML
    private Image cherryBlossom;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // ADD LINES FOR TASK #3 HERE
        // Load the image files in the intialize method
        rose = new Image(getClass().getResource("/lab1/exercise3/Rose.gif").toExternalForm());
        callaLily = new Image(getClass().getResource("/lab1/exercise3/Calla Lily.gif").toExternalForm());
        canna = new Image(getClass().getResource("/lab1/exercise3/Canna.gif").toExternalForm());
        bleedingHeart = new Image(getClass().getResource("/lab1/exercise3/Bleeding Heart.gif").toExternalForm());
        cherryBlossom = new Image(getClass().getResource("/lab1/exercise3/Cherry Blossom.gif").toExternalForm());
    }
    @FXML
    public void roseRadioButtonListener() {
        // ADD THE LINES FOR TASK #3 HERE
        // If this radio button is selected,
        // display image and data for Rose.
        if(roseRadioButton.isSelected()) {
            flowersNote.setText("This beautiful flower and symbol of love belongs the genus Rosa. The family name of this " +
                    "flower is Rosaceae and it contains different other species in almost all parts of the world. The " +
                    "flower of rose vary in size from each other depending upon the species to which they belong. " +
                    "A large number of species of this flower are found in different parts of Asia.");
            flowersImageView.setImage(rose);
        }
    }
    @FXML
    void callaLilyRadioButtonListener() {
        if(callaLilyRadioButton.isSelected()) {
            flowersNote.setText("One simple and common name of this beautiful flower is arum lily and this flowering plant " +
                    "belongs to the family known as Araceae. This flowering plant is grown well in areas which " +
                    "have reasonable rainfall and moderate temperatures.");
            flowersImageView.setImage(callaLily);
        }
    }
    @FXML
    void  cannaRadioButtonListener() {
        if(cannaRadioButton.isSelected()) {
            flowersNote.setText("This beautiful flowering plant belongs to a genus that contain around 10 species and its family " +
                    "is known as Cannaceae. This flower plant also provides large quantity of starch which is " +
                    "further used for different purposes. This flower is mostly found in tropical regions of the " +
                    "world. The flowers of this plant have three sepals and three petals.");
            flowersImageView.setImage(canna);
        }
    }
    @FXML
    void bleedingHeartRadioButtonListener() {
        if(bleedingHeartRadioButton.isSelected()) {
            flowersNote.setText("The bleeding heart flower belongs to the family known as Papaveraceae. This heart shaped " +
                    "flower is famous all over the world due to its unique beauty and is found in great numbers in " +
                    "Siberia and China. Blooming season of this flower starts in spring when there spread beautiful " +
                    "pink heart-shaped flowers in gardens. Lady-in-a-bath is also a common name of this flower.");
            flowersImageView.setImage(bleedingHeart);
        }
    }
    @FXML
    void  cherryBlossomRadioButtonListener() {
        if(cherryBlossomRadioButton.isSelected()) {
            flowersNote.setText("Cherry blossom, a beautiful flowering plant is found in different parts of the world including " +
                    "the Northern Hemisphere. It is found in those areas which have moderate climate. All species " +
                    "of this flowering plant do not produce cherries as there are special species of this flower that " +
                    "produce edible cherries");
            flowersImageView.setImage(cherryBlossom);
        }
    }
    // Repeat and modify the above handler for the rest of the other flowers.
}
