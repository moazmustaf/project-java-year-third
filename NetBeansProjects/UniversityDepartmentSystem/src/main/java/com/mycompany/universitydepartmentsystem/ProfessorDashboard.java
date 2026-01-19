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
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.sql.*;

public class ProfessorDashboard extends Application {

    private TableView<Lecture> lectureTable;
    private ObservableList<Lecture> lectureList;
    private String professorName = "Dr. Ahmed";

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

        Button uploadBtn = new Button("Upload Lecture");
        Button deleteBtn = new Button("Delete Lecture");
        Button logoutBtn = new Button("Logout");

        VBox sideButtons = new VBox(10, uploadBtn, deleteBtn, logoutBtn);
        sideButtons.setPadding(new Insets(10));
        sideButtons.setAlignment(Pos.TOP_CENTER);
        sideButtons.setPrefWidth(150);
        sideButtons.setStyle("-fx-background-color: #34495E;");

        uploadBtn.setMaxWidth(Double.MAX_VALUE);
        deleteBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setMaxWidth(Double.MAX_VALUE);

        uploadBtn.setOnAction(e -> uploadLecture());
        deleteBtn.setOnAction(e -> deleteSelectedLecture());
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
        primaryStage.setTitle("Professor Dashboard");
        primaryStage.show();
    }

    private void loadLectures() {
        lectureList.clear();
        try (Connection conn = DatabaseConnection.connect()) {
            String sql = "SELECT * FROM lectures WHERE professor_name = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, professorName);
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

    private void uploadLecture() {
        FileChooser chooser = new FileChooser();
        File file = chooser.showOpenDialog(null);
        if (file != null) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setHeaderText("Enter Subject Name:");
            dialog.showAndWait().ifPresent(subject -> {
                try (Connection conn = DatabaseConnection.connect()) {
                    String sql = "INSERT INTO lectures (subject_name, professor_name, upload_date, file_name, file_path) VALUES (?, ?, NOW(), ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, subject);
                    ps.setString(2, professorName);
                    ps.setString(3, file.getName());
                    ps.setString(4, file.getAbsolutePath());
                    ps.executeUpdate();
                    loadLectures();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    private void deleteSelectedLecture() {
        Lecture selected = lectureTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try (Connection conn = DatabaseConnection.connect()) {
            String sql = "DELETE FROM lectures WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, selected.getId());
            ps.executeUpdate();
            loadLectures();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
