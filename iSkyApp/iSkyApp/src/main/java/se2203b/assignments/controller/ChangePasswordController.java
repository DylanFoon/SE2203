package se2203b.assignments.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.iSkyApplication;
import se2203b.assignments.service.UserAccountService;

@Component
public class ChangePasswordController {

    @FXML private PasswordField currentPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;
    @FXML private Label signedInLabel;

    private final UserAccountService userAccountService;
    private UserAccount currentUser;

    public ChangePasswordController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    public void setCurrentUser(UserAccount user) {
        this.currentUser = user;
        if (signedInLabel != null) {
            signedInLabel.setText("Signed in as: " + user.getUsername() + " (" + user.getRole() + ")");
        }
    }

    @FXML
    private void handleChangePassword() {
        String current = currentPasswordField.getText();
        String newPass = newPasswordField.getText();
        String confirm = confirmPasswordField.getText();

        // Validate fields are not empty
        if (current.isEmpty() || newPass.isEmpty() || confirm.isEmpty()) {
            errorLabel.setText("All fields are required.");
            return;
        }

        // Validate new passwords match
        if (!newPass.equals(confirm)) {
            errorLabel.setText("New passwords do not match.");
            return;
        }

        // Validate new password length
        if (newPass.length() < 12) {
            errorLabel.setText("New password must be at least 12 characters.");
            return;
        }

        // Validate not same as username
        if (newPass.equalsIgnoreCase(currentUser.getUsername())) {
            errorLabel.setText("Password must not match your username.");
            return;
        }

        try {
            // This verifies current password and saves the new one
            userAccountService.changePassword(currentUser.getUsername(), current, newPass);

            // Force user to log in again with new password
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/Login-view.fxml"));
            loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
            Parent root = loader.load();
            Stage stage = (Stage) currentPasswordField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("iSky Login");

        } catch (IllegalArgumentException e) {
            // changePassword throws this if current password is wrong
            errorLabel.setText("Current password is incorrect.");
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("An error occurred. Please try again.");
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/Login-view.fxml"));
            loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
            Parent root = loader.load();
            Stage stage = (Stage) currentPasswordField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("iSky Login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}