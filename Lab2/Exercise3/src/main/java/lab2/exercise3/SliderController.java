package lab2.exercise3;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ResourceBundle;


public class SliderController implements Initializable {
    @FXML
    private Slider tempSlider;

    @FXML
    private Label fahrenheitLabel;

    @FXML
    private Label celsiusLabel;

    @Override
    public void initialize(URL u, ResourceBundle r){
        tempSlider.setValue(0.0);

        celsiusLabel.setText("0.0");
        fahrenheitLabel.setText("32.0");
    }

    @FXML
    private void handleSliderChange() {
        double celsius = tempSlider.getValue();

        celsiusLabel.setText(String.format("%.1f", celsius));

        double fahrenheit = (9.0 / 5.0) * celsius + 32;

        fahrenheitLabel.setText(String.format("%.1f", fahrenheit));
    }

}
