package assignment_2.assignment_2;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class iSkyController {
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private TextField passwordTextField;
    @FXML private TextField confirmPasswordTextField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    @FXML private CheckBox showPasswordCheck;
    @FXML private CheckBox showConfirmCheck;

    @FXML private Button createButton;
    @FXML private Button exitButton;

    @FXML private Label ruleLengthLabel;
    @FXML private Label ruleWeakLabel;
    @FXML private Label ruleNotUsernameLabel;
    @FXML private Label ruleSpecialLabel;

    @FXML
    public void initialize() {
        createButton.setDisable(true);

        usernameField.textProperty().addListener((obs, oldVal, newVal) -> validateForm());
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> validateForm());
        confirmPasswordField.textProperty().addListener((obs, oldVal, newVal) -> validateForm());
        //Ensures that the textfield for password and showpassword share the same value
        passwordTextField.textProperty().bindBidirectional(passwordField.textProperty());
        confirmPasswordTextField.textProperty().bindBidirectional(confirmPasswordField.textProperty());
    }

    private void validateForm() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirm = confirmPasswordField.getText();

        boolean lengthOk = password.length() >= 12;
        boolean notWeak = !password.equalsIgnoreCase("password");
        boolean notUsername = !password.equalsIgnoreCase(username);
        boolean confirmMatch = password.equals(confirm);

        // Update rule colors
        ruleLengthLabel.setStyle(lengthOk ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
        ruleWeakLabel.setStyle(notWeak ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
        ruleNotUsernameLabel.setStyle(notUsername ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
        ruleSpecialLabel.setStyle("-fx-text-fill: green;"); // always allowed

        boolean formValid = lengthOk && notWeak && notUsername && confirmMatch && !username.isEmpty();
        createButton.setDisable(!formValid);
    }

    @FXML
    private void handleExit() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void handleCreate() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Master account created");
        alert.setHeaderText("Master account created");
        alert.setContentText("Continue to login to sign in as the master user.");
        alert.showAndWait();

        Stage stage = (Stage) createButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void toggleShowPassword() {
        boolean show = showPasswordCheck.isSelected();
        passwordTextField.setVisible(show);
        passwordTextField.setManaged(show);
        passwordField.setVisible(!show);
        passwordField.setManaged(!show);
    }

    @FXML
    private void toggleShowConfirmPassword() {
        boolean show = showConfirmCheck.isSelected();
        confirmPasswordTextField.setVisible(show);
        confirmPasswordTextField.setManaged(show);
        confirmPasswordField.setVisible(!show);
        confirmPasswordField.setManaged(!show);
    }




}