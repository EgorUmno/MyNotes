package com.example.project01;

import com.example.project01.storage.DiaryStorage;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ResourceBundle;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

public class HelloController {
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button calendarButton;

    @FXML
    private Button diaryButton;

    @FXML
    private Button menuButton;

    @FXML
    private Button notesButton;

    @FXML
    private Label panelTextLabel;

    @FXML
    private Button tasksButton;

    @FXML
    private AnchorPane menuPane;

    @FXML
    private AnchorPane diaryPane;

    @FXML
    private AnchorPane notesPane;

    @FXML
    private AnchorPane calendarPane;

    @FXML
    private AnchorPane tasksPane;

    @FXML
    private ListView<String> diaryFoldersView;

    @FXML
    private TreeView<String> diaryTreeView;

    @FXML
    void initialize() throws IOException {
        System.out.println(diaryStorage);
        storage.ensureRootExists();
        List<Path> folders = storage.getFiles(diaryStorage);
    }

    @FXML
    private DiaryStorage storage = new DiaryStorage();

    @FXML
    private ObservableList<String> foldersListString = FXCollections.observableArrayList();

    private Path diaryStorage = Path.of("S:/MyNotes/DiaryStorage");

    private TreeItem<String> treeRoot = new TreeItem<>(diaryStorage.getFileName().toString());

    @FXML
    private void clickedButton(ActionEvent event) {
        Button button = (Button) event.getSource();
        if(button.getId().equals("menuButton")) {
            turnOn(menuPane);
            panelTextLabel.setText("Menu");
            turnOff(diaryPane);
            turnOff(notesPane);
            turnOff(calendarPane);
            turnOff(tasksPane);

            foldersListString.clear();
            for (Path folder : storage.getFiles(diaryStorage)) {
                foldersListString.add(folder.getFileName().toString());
                System.out.println(foldersListString);
            }
            diaryFoldersView.setItems(foldersListString);

        } else if(button.getId().equals("diaryButton")) {
            turnOn(diaryPane);
            panelTextLabel.setText("Diary");
            turnOff(menuPane);
            turnOff(notesPane);
            turnOff(calendarPane);
            turnOff(tasksPane);

            treeRoot.getChildren().clear();
            for(Path file0 : storage.getFiles(diaryStorage)) {
                TreeItem<String> fileTree0 = new TreeItem<>(file0.getFileName().toString());
                treeRoot.getChildren().add(fileTree0);
                for(Path file1 : storage.getFiles(file0)) {
                    TreeItem<String> fileTree1 = new TreeItem<>(file1.getFileName().toString());
                    fileTree0.getChildren().add(fileTree1);
                    for(Path file2 : storage.getFiles(file1)) {
                        TreeItem<String> fileTree2 = new TreeItem<>(file2.getFileName().toString());
                        fileTree1.getChildren().add(fileTree2);
                    }
                }
            }
            diaryTreeView.setRoot(treeRoot);

        } else if(button.getId().equals("notesButton")) {
            turnOn(notesPane);
            panelTextLabel.setText("Notes");
            turnOff(menuPane);
            turnOff(diaryPane);
            turnOff(calendarPane);
            turnOff(tasksPane);

        } else if(button.getId().equals("calendarButton")) {
            turnOn(calendarPane);
            panelTextLabel.setText("Calendar");
            turnOff(menuPane);
            turnOff(diaryPane);
            turnOff(notesPane);
            turnOff(tasksPane);

        } else if(button.getId().equals("tasksButton")) {
            turnOn(tasksPane);
            panelTextLabel.setText("Tasks");
            turnOff(menuPane);
            turnOff(diaryPane);
            turnOff(notesPane);
            turnOff(calendarPane);
        }
    }

    @FXML
    private void turnOff(AnchorPane pane) {
        pane.setOpacity(0);
        pane.setDisable(true);
    }

    @FXML
    private void turnOn(AnchorPane pane) {
        pane.setOpacity(1);
        pane.setDisable(false);
    }
}
