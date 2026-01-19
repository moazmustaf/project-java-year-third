package com.mycompany.universitydepartmentsystem;

import javafx.animation.*;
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

public class LoginPage extends Application {

    @Override
    public void start(Stage primaryStage) {

        /* ------------------------  ANIMATION A BACKGROUND  ------------------------ */

        Pane animationLayer = new Pane();
        animationLayer.setPrefSize(800, 600);

        // دائرة 1
        CircleBubble bubble1 = new CircleBubble(180, "#ffffff55", 18, 65);
        // دائرة 2
        CircleBubble bubble2 = new CircleBubble(130, "#ffffff33", 22, 85);
        // دائرة 3
        CircleBubble bubble3 = new CircleBubble(200, "#ffffff22", 15, 55);

        animationLayer.getChildren().addAll(bubble1.circle, bubble2.circle, bubble3.circle);

        bubble1.play();
        bubble2.play();
        bubble3.play();

        /* ------------------------  YOUR ORIGINAL UI  ------------------------ */

        Label title = new Label("Welcome Back 👋");
        title.setFont(Font.font("Poppins", 28));
        title.setTextFill(Color.web("#2c3e50"));

        Label subtitle = new Label("Login to your account");
        subtitle.setTextFill(Color.web("#7f8c8d"));
        subtitle.setFont(Font.font("Poppins", 14));

        VBox titleBox = new VBox(5, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Student", "Professor");
        roleBox.setPromptText("Select Role");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(200);
        loginBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;");
        loginBtn.setOnMouseEntered(e -> loginBtn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;"));
        loginBtn.setOnMouseExited(e -> loginBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 8;"));

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(0, 0, 0, 0.25));
        shadow.setRadius(8);
        loginBtn.setEffect(shadow);

        Label message = new Label("");
        message.setTextFill(Color.web("#e74c3c"));
        message.setFont(Font.font("Poppins", 13));

        VBox loginBox = new VBox(15, titleBox, usernameField, passwordField, roleBox, loginBtn, message);
        loginBox.setPadding(new Insets(30));
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setStyle("-fx-background-color: white; -fx-background-radius: 15;");

        // Animation: login card
        TranslateTransition slideIn = new TranslateTransition(Duration.seconds(1.2), loginBox);
        slideIn.setFromY(-500);
        slideIn.setToY(0);
        slideIn.play();

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.2), loginBox);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        StackPane root = new StackPane(animationLayer, loginBox);
        root.setPadding(new Insets(10));

        Hyperlink registerLink = new Hyperlink("Don't have an account? Register");
        registerLink.setTextFill(Color.web("#2c3e50"));
        registerLink.setOnAction(e -> {
            Platform.runLater(() -> {
                try {
                    new RegisterPage().start(new Stage());
                    primaryStage.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        });
        VBox.setMargin(registerLink, new Insets(10, 0, 0, 0));
        loginBox.getChildren().add(registerLink);

        loginBtn.setOnAction(e -> {
            String user = usernameField.getText().trim();
            String pass = passwordField.getText().trim();
            String role = roleBox.getValue();

            if (user.isEmpty() || pass.isEmpty() || role == null) {
                message.setText("⚠️ Please fill in all fields!");
                return;
            }

            if ("Student".equals(role)) {
                Platform.runLater(() -> {
                    try {
                        new StudentDashboard().start(new Stage());
                        primaryStage.close();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            } else if ("Professor".equals(role)) {
                Platform.runLater(() -> {
                    try {
                        new ProfessorDashboard().start(new Stage());
                        primaryStage.close();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }
        });

        Scene scene = new Scene(root, 450, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login Page - University System");
        primaryStage.show();
    }

    /* ------------------------------------------------------------------------ */
    /* ----------------------  ANIMATION BUBBLE CLASS  ------------------------ */
    /* ------------------------------------------------------------------------ */

    public static class CircleBubble {
        public javafx.scene.shape.Circle circle;
        private double speedX;
        private double speedY;

        public CircleBubble(double size, String color, double speedX, double speedY) {
            this.circle = new javafx.scene.shape.Circle(size, Color.web(color));
            this.speedX = speedX;
            this.speedY = speedY;

            circle.setTranslateX(Math.random() * 600 - 300);
            circle.setTranslateY(Math.random() * 600 - 300);
        }

        public void play() {
            TranslateTransition t1 = new TranslateTransition(Duration.seconds(speedX), circle);
            t1.setByX(300);
            t1.setAutoReverse(true);
            t1.setCycleCount(Animation.INDEFINITE);

            TranslateTransition t2 = new TranslateTransition(Duration.seconds(speedY), circle);
            t2.setByY(300);
            t2.setAutoReverse(true);
            t2.setCycleCount(Animation.INDEFINITE);

            t1.play();
            t2.play();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
