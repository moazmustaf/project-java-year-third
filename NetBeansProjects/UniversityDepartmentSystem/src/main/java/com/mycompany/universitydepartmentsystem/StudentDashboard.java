package com.mycompany.universitydepartmentsystem;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.*;

public class StudentDashboard extends Application {

    private TableView<Lecture> lectureTable;
    private ObservableList<Lecture> lectureList;

    @Override
    public void start(Stage primaryStage) {
        lectureTable = new TableView<>();
        lectureList = FXCollections.observableArrayList();

        TableColumn<Lecture, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cell -> cell.getValue().idProperty().asObject());

        TableColumn<Lecture, String> subjectCol = new TableColumn<>("Subject");
        subjectCol.setCellValueFactory(cell -> cell.getValue().subjectProperty());

        TableColumn<Lecture, String> profCol = new TableColumn<>("Professor");
        profCol.setCellValueFactory(cell -> cell.getValue().professorProperty());

        TableColumn<Lecture, String> dateCol = new TableColumn<>("Upload Date");
        dateCol.setCellValueFactory(cell -> cell.getValue().dateProperty());

        TableColumn<Lecture, String> fileCol = new TableColumn<>("File Name");
        fileCol.setCellValueFactory(cell -> cell.getValue().fileNameProperty());

        lectureTable.getColumns().addAll(idCol, subjectCol, profCol, dateCol, fileCol);
        lectureTable.setItems(lectureList);

        loadLectures();

        Button openBtn = new Button("Open Lecture");
        Button downloadBtn = new Button("Download Lecture");
        Button logoutBtn = new Button("Logout");

        VBox sideButtons = new VBox(10, openBtn, downloadBtn, logoutBtn);
        sideButtons.setPadding(new Insets(10));
        sideButtons.setAlignment(Pos.TOP_CENTER);
        sideButtons.setPrefWidth(150);
        sideButtons.setStyle("-fx-background-color: #34495E;");

        openBtn.setMaxWidth(Double.MAX_VALUE);
        downloadBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setMaxWidth(Double.MAX_VALUE);

        openBtn.setOnAction(e -> openLectureFile());
        downloadBtn.setOnAction(e -> downloadLectureFile());
        logoutBtn.setOnAction(e -> {
            primaryStage.close();
            Platform.runLater(() -> {
                try {
                    new LoginPage().start(new Stage());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        });

        BorderPane root = new BorderPane();
        root.setLeft(sideButtons);
        root.setCenter(lectureTable);

        TranslateTransition slideIn = new TranslateTransition(Duration.seconds(1.2), lectureTable);
        slideIn.setFromX(800);
        slideIn.setToX(0);
        slideIn.play();

        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.2), lectureTable);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Student Dashboard");
        primaryStage.show();
    }

    private void loadLectures() {
        lectureList.clear();
        try (Connection conn = DatabaseConnection.connect()) {
            String sql = "SELECT * FROM lectures";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lectureList.add(new Lecture(
                        rs.getInt("id"),
                        rs.getString("subject_name"),
                        rs.getString("professor_name"),
                        rs.getString("upload_date"),
                        rs.getString("file_name"),
                        rs.getString("file_path")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void openLectureFile() {
        Lecture selected = lectureTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        File file = new File(selected.getFilePath());
        if (file.exists()) {
            try {
                java.awt.Desktop.getDesktop().open(file);
            } catch (IOException ignored) {}
        }
    }

    private void downloadLectureFile() {
        Lecture selected = lectureTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        File file = new File(selected.getFilePath());
        if (!file.exists()) return;

        FileChooser chooser = new FileChooser();
        chooser.setInitialFileName(file.getName());
        File dest = chooser.showSaveDialog(null);
        if (dest != null) {
            try {
                Files.copy(file.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException ignored) {}
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
