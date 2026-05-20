package com.onlinecourses;

import javafx.application.Application;
import javafx.stage.Stage;
import com.onlinecourses.ui.MainWindow;
import com.onlinecourses.database.DatabaseConnection;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialize database
        DatabaseConnection.getInstance().initializeDatabase();
        
        // Load main window
        MainWindow mainWindow = new MainWindow();
        mainWindow.show(primaryStage);
    }

    @Override
    public void stop() throws Exception {
        DatabaseConnection.getInstance().close();
        super.stop();
    }

    public static void main(String[] args) {
        launch(args);
    }
}