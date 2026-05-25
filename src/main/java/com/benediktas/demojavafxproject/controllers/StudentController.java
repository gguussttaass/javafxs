package com.benediktas.demojavafxproject.controllers;

import com.benediktas.demojavafxproject.models.TodoTask;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {

    @FXML
    private TextField titleField;

    @FXML
    private TextField dueDateField;

    @FXML
    private ChoiceBox<String> priorityChoice;

    @FXML
    private TableView<TodoTask> taskTable;

    @FXML
    private TableColumn<TodoTask, String> titleColumn;

    @FXML
    private TableColumn<TodoTask, String> dueDateColumn;

    @FXML
    private TableColumn<TodoTask, String> priorityColumn;

    private final ObservableList<TodoTask> tasks =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        priorityChoice.getItems().addAll(
                "Low",
                "Medium",
                "High"
        );

        priorityChoice.setValue("Medium");

        titleColumn.setCellValueFactory(
                new PropertyValueFactory<>("title"));

        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate"));

        priorityColumn.setCellValueFactory(
                new PropertyValueFactory<>("priority"));

        taskTable.setItems(tasks);
    }

    @FXML
    public void addTask() {

        TodoTask task = new TodoTask(
                titleField.getText(),
                dueDateField.getText(),
                priorityChoice.getValue()
        );

        tasks.add(task);

        titleField.clear();
        dueDateField.clear();
        priorityChoice.setValue("Medium");
    }
}