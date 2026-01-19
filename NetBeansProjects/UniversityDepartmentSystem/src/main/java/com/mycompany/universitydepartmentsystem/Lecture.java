package com.mycompany.universitydepartmentsystem;

import javafx.beans.property.*;

public class Lecture {
    private IntegerProperty id;
    private StringProperty subject;
    private StringProperty professor;
    private StringProperty date;
    private StringProperty fileName;
    private StringProperty filePath;

    public Lecture(int id, String subject, String professor, String date, String fileName, String filePath) {
        this.id = new SimpleIntegerProperty(id);
        this.subject = new SimpleStringProperty(subject);
        this.professor = new SimpleStringProperty(professor);
        this.date = new SimpleStringProperty(date);
        this.fileName = new SimpleStringProperty(fileName);
        this.filePath = new SimpleStringProperty(filePath);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }

    public String getSubject() { return subject.get(); }
    public StringProperty subjectProperty() { return subject; }

    public String getProfessor() { return professor.get(); }
    public StringProperty professorProperty() { return professor; }

    public String getDate() { return date.get(); }
    public StringProperty dateProperty() { return date; }

    public String getFileName() { return fileName.get(); }
    public StringProperty fileNameProperty() { return fileName; }

    public String getFilePath() { return filePath.get(); }
    public StringProperty filePathProperty() { return filePath; }
}
