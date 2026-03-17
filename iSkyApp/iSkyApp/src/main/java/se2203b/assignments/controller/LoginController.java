package se2203b.assignments.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;
import se2203b.assignments.domain.Role;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.iSkyApplication;
import se2203b.assignments.service.UserAccountService;
import java.io.IOException;

@Component
public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final UserAccountService userAccountService;

    public LoginController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        UserAccount user = userAccountService.authenticate(username, password);

        if (user == null) {
            errorLabel.setText("Invalid user ID or password.");
            return;
        }

        try {
            if (user.isMustChangePassword()) {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/se2203b/assignments/views/ChangePassword-view.fxml"));
                loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
                Parent root = loader.load();
                ChangePasswordController controller = loader.getController();
                controller.setCurrentUser(user);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Change Password");
            } else if (user.getRole() == Role.MASTER
                    && !userAccountService.allRolesHaveAtLeastOneUser()) {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/se2203b/assignments/views/Provisioning-view.fxml"));
                loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
                Parent root = loader.load();
                ProvisioningController controller = loader.getController();
                controller.setCurrentUser(user);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Initial User Provisioning");
            } else {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/se2203b/assignments/views/Main-view.fxml"));
                loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
                Parent root = loader.load();
                MainController mainController = loader.getController();
                mainController.setCurrentUser(user);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("iSky Portal");
            }
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Failed to load screen.");
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("An error occurred. Please try again.");
        }
    }

    @FXML
    private void handleExit() {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();
    }
}