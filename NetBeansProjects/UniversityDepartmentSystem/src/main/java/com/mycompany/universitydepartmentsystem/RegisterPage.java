package com.mycompany.universitydepartmentsystem;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RegisterPage extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label title = new Label("Create New Account ✨");
        title.setFont(Font.font("Poppins", 28));
        title.setTextFill(Color.web("#2c3e50"));

        Label subtitle = new Label("Please fill in your details below");
        subtitle.setTextFill(Color.web("#7f8c8d"));
        subtitle.setFont(Font.font("Poppins", 14));

        VBox titleBox = new VBox(5, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Student", "Professor");
        roleBox.setPromptText("Select Role");

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(200);
        registerBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;");
        registerBtn.setOnMouseEntered(e -> registerBtn.setStyle("-fx-background-color: #1e8449; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;"));
        registerBtn.setOnMouseExited(e -> registerBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;"));

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(0, 0, 0, 0.25));
        shadow.setRadius(8);
        registerBtn.setEffect(shadow);

        Label message = new Label("");
        message.setTextFill(Color.web("#e74c3c"));
        message.setFont(Font.font("Poppins", 13));

        VBox registerBox = new VBox(15, titleBox, usernameField, passwordField, confirmPasswordField, roleBox, registerBtn, message);
        registerBox.setPadding(new Insets(30));
        registerBox.setAlignment(Pos.CENTER);
        registerBox.setStyle("-fx-background-color: white; -fx-background-radius: 15;");

        TranslateTransition slideIn = new TranslateTransition(Duration.seconds(1.2), registerBox);
        slideIn.setFromY(500);
        slideIn.setToY(0);
        slideIn.play();

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.2), registerBox);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        StackPane root = new StackPane(registerBox);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #ACB6E5, #74ebd5);");

        Hyperlink backToLogin = new Hyperlink("Already have an account? Login");
        backToLogin.setTextFill(Color.web("#2c3e50"));
        backToLogin.setOnAction(e -> {
            Platform.runLater(() -> {
                try {
                    new LoginPage().start(new Stage());
                    primaryStage.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        });
        VBox.setMargin(backToLogin, new Insets(10, 0, 0, 0));
        registerBox.getChildren().add(backToLogin);

        registerBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            String confirm = confirmPasswordField.getText().trim();
            String role = roleBox.getValue();

            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty() || role == null) {
                message.setText("⚠️ Please fill in all fields!");
                return;
            }

            if (!password.equals(confirm)) {
                message.setText("❌ Passwords do not match!");
                return;
            }

            // محاكاة نجاح التسجيل
            showSuccess(primaryStage, "✅ Account Created Successfully!");
        });

        Scene scene = new Scene(root, 450, 550);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Register - University System");
        primaryStage.show();
    }

    private void showSuccess(Stage stage, String msg) {
        Label success = new Label(msg);
        success.setFont(Font.font("Poppins", 20));
        success.setTextFill(Color.WHITE);

        StackPane box = new StackPane(success);
        box.setStyle("-fx-background-color: #27ae60; -fx-background-radius: 10;");
        box.setPadding(new Insets(20));

        StackPane root = new StackPane(box);
        root.setStyle("-fx-background-color: rgba(0,0,0,0.5);");

        Scene scene = new Scene(root, 400, 200);
        Stage popup = new Stage();
        popup.setScene(scene);
        popup.setTitle("Success");

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.2), box);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        popup.show();

        new Thread(() -> {
            try { Thread.sleep(2500); } catch (InterruptedException ignored) {}
            Platform.runLater(popup::close);
        }).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
