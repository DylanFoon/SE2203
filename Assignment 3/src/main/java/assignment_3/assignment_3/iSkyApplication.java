package assignment_3.assignment_3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class iSkyApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(iSkyApplication.class.getResource("iSky-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Initialize iSky (one-time)");
        stage.getIcons().add(
                new Image(getClass().getResourceAsStream("/images/WesternLogo.png"))
        );
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}