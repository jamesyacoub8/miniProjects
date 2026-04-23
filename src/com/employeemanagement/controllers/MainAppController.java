package com.employeemanagement.controllers;

import com.employeemanagement.models.Employee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class MainAppController {
    private Stage mainStage;
    private ObservableList<Employee> employees;
    private TableView<Employee> tableView;

    public void showMainStage() {
        mainStage = new Stage();
        mainStage.setTitle("Employee Management System");

        employees = FXCollections.observableArrayList();
        initializeTableView();

        // Create menu bar
        MenuBar menuBar = createMenuBar();

        // Create form
        VBox form = createEmployeeForm();

        // Layout
        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setLeft(form);
        root.setCenter(tableView);

        Scene scene = new Scene(root, 1000, 600);
        mainStage.setScene(scene);
        mainStage.show();
    }

    private MenuBar createMenuBar() {
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> mainStage.close());

        Menu viewMenu = new Menu("View");
        MenuItem refreshItem = new MenuItem("Refresh Table");
        refreshItem.setOnAction(e -> refreshTable());

        fileMenu.getItems().addAll(exitItem);
        viewMenu.getItems().addAll(refreshItem);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(fileMenu, viewMenu);
        return menuBar;
    }

    private VBox createEmployeeForm() {
        VBox form = new VBox(10);
        form.setPadding(new Insets(15));
        form.setStyle("-fx-background-color: #f0f0f0;");

        Label formTitle = new Label("Add New Employee");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField idField = new TextField();
        idField.setPromptText("Employee ID");

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField departmentField = new TextField();
        departmentField.setPromptText("Department");

        TextField salaryField = new TextField();
        salaryField.setPromptText("Salary");

        DatePicker hireDatePicker = new DatePicker();
        hireDatePicker.setPromptText("Hire Date");

        CheckBox activeCheckBox = new CheckBox("Active Employee");

        Button addButton = new Button("Add Employee");
        addButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");

        // Add button action
        addButton.setOnAction(e -> {
            try {
                Employee employee = new Employee(
                        idField.getText(),
                        firstNameField.getText(),
                        lastNameField.getText(),
                        emailField.getText(),
                        departmentField.getText(),
                        Double.parseDouble(salaryField.getText()),
                        hireDatePicker.getValue(),
                        activeCheckBox.isSelected()
                );

                employees.add(employee);
                clearForm(idField, firstNameField, lastNameField, emailField,
                        departmentField, salaryField, hireDatePicker, activeCheckBox);

            } catch (Exception ex) {
                showAlert("Error", "Please check your input values");
            }
        });

        form.getChildren().addAll(formTitle, idField, firstNameField, lastNameField,
                emailField, departmentField, salaryField, hireDatePicker, activeCheckBox, addButton);

        return form;
    }

    private void initializeTableView() {
        tableView = new TableView<>();

        // Create columns
        TableColumn<Employee, String> idCol = new TableColumn<>("Employee ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("employeeId"));

        TableColumn<Employee, String> firstNameCol = new TableColumn<>("First Name");
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Employee, String> lastNameCol = new TableColumn<>("Last Name");
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<Employee, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Employee, String> departmentCol = new TableColumn<>("Department");
        departmentCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<Employee, Double> salaryCol = new TableColumn<>("Salary");
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        TableColumn<Employee, LocalDate> hireDateCol = new TableColumn<>("Hire Date");
        hireDateCol.setCellValueFactory(new PropertyValueFactory<>("hireDate"));

        TableColumn<Employee, Boolean> activeCol = new TableColumn<>("Active");
        activeCol.setCellValueFactory(new PropertyValueFactory<>("active"));

        tableView.getColumns().addAll(idCol, firstNameCol, lastNameCol, emailCol,
                departmentCol, salaryCol, hireDateCol, activeCol);

        tableView.setItems(employees);
    }

    private void clearForm(TextField id, TextField firstName, TextField lastName,
                           TextField email, TextField department, TextField salary,
                           DatePicker hireDate, CheckBox active) {
        id.clear();
        firstName.clear();
        lastName.clear();
        email.clear();
        department.clear();
        salary.clear();
        hireDate.setValue(null);
        active.setSelected(false);
    }

    private void refreshTable() {
        tableView.refresh();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}