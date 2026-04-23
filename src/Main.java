
package com.employeemanagement;

import com.employeemanagement.controllers.LoginController;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create and show login stage
        LoginController loginController = new LoginController();
        loginController.showLoginStage();
    }

    public static void main(String[] args) {
        launch(args);
    }
}