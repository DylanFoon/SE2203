package se2203b.assignments.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;
import se2203b.assignments.domain.Role;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.iSkyApplication;
import se2203b.assignments.service.UserAccountService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class ProvisioningController implements Initializable {

    @FXML private Label bmStatusLabel;
    @FXML private Label naStatusLabel;
    @FXML private Label lobStatusLabel;
    @FXML private TextField bmUsernameField;
    @FXML private PasswordField bmPasswordField;
    @FXML private TextField naUsernameField;
    @FXML private PasswordField naPasswordField;
    @FXML private TextField lobUsernameField;
    @FXML private PasswordField lobPasswordField;
    @FXML private Label errorLabel;
    @FXML private Button proceedButton;
    @FXML private Label signedInLabel;

    private final UserAccountService userAccountService;
    private UserAccount currentUser;

    public ProvisioningController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    public void setCurrentUser(UserAccount user) {
        this.currentUser = user;
        if (signedInLabel != null) {
            signedInLabel.setText("You are signed in as: " + user.getUsername() + " (" + user.getRole() + ")");
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        refreshStatus();
    }

    private void refreshStatus() {
        int bm = userAccountService.businessManagersCount();
        int na = userAccountService.networkAdministratorsCount();
        int lob = userAccountService.lineOfBusinessesCount();
        setStatusLabel(bmStatusLabel, bm);
        setStatusLabel(naStatusLabel, na);
        setStatusLabel(lobStatusLabel, lob);
        proceedButton.setDisable(!(bm > 0 && na > 0 && lob > 0));
        if (bm > 0 && na > 0 && lob > 0) {
            errorLabel.setText("");
        } else {
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("At least one role is still missing an account.");
        }
    }

    private void setStatusLabel(Label label, int count) {
        if (count > 0) {
            label.setText("Exists (" + count + ")");
            label.setStyle("-fx-text-fill: green;");
        } else {
            label.setText("Missing");
            label.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleCreateBM() {
        createUser(bmUsernameField, bmPasswordField, Role.BUSINESS_MANAGER);
    }

    @FXML
    private void handleCreateNA() {
        createUser(naUsernameField, naPasswordField, Role.NETWORK_ADMINISTRATOR);
    }

    @FXML
    private void handleCreateLOB() {
        createUser(lobUsernameField, lobPasswordField, Role.LINE_OF_BUSINESS_EXECUTIVE);
    }

    private void createUser(TextField usernameField, PasswordField passwordField, Role role) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("Username and password are required.");
            return;
        }
        if (password.length() < 12) {
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("Password must be at least 12 characters.");
            return;
        }
        if (password.equalsIgnoreCase(username)) {
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("Password must not match the username.");
            return;
        }

        try {
            userAccountService.createUser(username, password, role);
            errorLabel.setStyle("-fx-text-fill: green;");
            errorLabel.setText("Account created successfully.");
            usernameField.clear();
            passwordField.clear();
            refreshStatus();
        } catch (IllegalStateException e) {
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText(e.getMessage().equals("Username exists")
                    ? "That username is already taken." : e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("An error occurred. Please try again.");
        }
    }

    @FXML
    private void handleProceed() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/se2203b/assignments/views/Main-view.fxml"));
            loader.setControllerFactory(iSkyApplication.getSpringContext()::getBean);
            Parent root = loader.load();
            MainController mainController = loader.getController();
            mainController.setCurrentUser(currentUser);
            Stage stage = (Stage) proceedButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("iSky Portal");
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("An error occurred navigating to the portal.");
        }
    }
}