package se2203b.assignments;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import se2203b.assignments.controller.InitializeISkyController;
import se2203b.assignments.domain.Role;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.repo.UserAccountRepository;
import se2203b.assignments.service.UserAccountService;


import java.util.Arrays;
import java.util.List;

public class iSkyApplication extends Application {
    private static ConfigurableApplicationContext springContext;

    @Override
    public void init() {
        // Start Spring here and keep the context in the static field
        springContext =
                new SpringApplicationBuilder(JavaFXSpringApplication.class)
                        .run(getParameters().getRaw().toArray(new String[0]));
    }

    public static ConfigurableApplicationContext getSpringContext() {
        return springContext;
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader;
        Scene scene;
        Parent root;

        UserAccountService userAccountService = springContext.getBean(UserAccountService.class);

        if (userAccountService.isInitialized()) {
            // Already set up — go straight to login
            loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/Login-view.fxml"));
        } else {
            // First time — show setup screen
            loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/InitializeISky-view.fxml"));
        }

        loader.setControllerFactory(springContext::getBean);
        root = loader.load();

        scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle(userAccountService.isInitialized() ? "iSky - Authentication" : "Initialize iSky (one-time)");
        stage.getIcons().add(new Image(
                getClass().getResourceAsStream("/se2203b/assignments/images/WesternLogo.png")));
        stage.show();
    }

    @Override
    public void stop() {
        springContext.close();
    }
}
