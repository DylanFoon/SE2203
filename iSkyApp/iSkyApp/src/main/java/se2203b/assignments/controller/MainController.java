package se2203b.assignments.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;
import se2203b.assignments.domain.Role;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.iSkyApplication;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class MainController implements Initializable {

    @FXML private Menu businessManagerMenu;
    @FXML private Menu networkAdminMenu;
    @FXML private Menu lobMenu;
    @FXML private Menu userMenu;
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;

    private UserAccount currentUser;

    public void setCurrentUser(UserAccount user) {
        this.currentUser = user;
        applyRoleVisibility();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Menus hidden by default until setCurrentUser is called
        businessManagerMenu.setVisible(false);
        networkAdminMenu.setVisible(false);
        lobMenu.setVisible(false);
    }

    private void applyRoleVisibility() {
        if (currentUser == null) return;

        welcomeLabel.setText("Welcome, " + currentUser.getUsername() + "!");
        roleLabel.setText("Role: " + currentUser.getRole().toString());

        // Set user menu label to show username
        userMenu.setText("👤 " + currentUser.getUsername());

        // Show only the menu for the user's role
        businessManagerMenu.setVisible(currentUser.getRole() == Role.BUSINESS_MANAGER);
        networkAdminMenu.setVisible(currentUser.getRole() == Role.NETWORK_ADMINISTRATOR);
        lobMenu.setVisible(currentUser.getRole() == Role.LINE_OF_BUSINESS_EXECUTIVE);
    }

    @FXML
    private void handleAboutUs() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About Us");
        alert.setHeaderText("iSky Application");
        alert.setContentText("iSky Portal\nVersion 1.0\n© 2026 Western University. All rights reserved.");
        alert.getButtonTypes().setAll(ButtonType.OK);
        alert.showAndWait();
    }

    @FXML
    private void handleChangePassword() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/ChangePassword-view.fxml"));
            loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
            Parent root = loader.load();
            ChangePasswordController controller = loader.getController();
            controller.setCurrentUser(currentUser);
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Change Password");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/Login-view.fxml"));
            loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
            Parent root = loader.load();
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("iSky Login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleExit() {
        Stage stage = (Stage) welcomeLabel.getScene().getWindow();
        stage.close();
    }
}