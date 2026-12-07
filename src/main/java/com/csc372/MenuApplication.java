
package com.csc372;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.control.MenuBar;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class MenuApplication extends Application {

    private TextField textBox;
    private BorderPane pane;
    private Color greenColor;

    @Override
    public void start(Stage applicationStage) {

        pane = new BorderPane();
        GridPane gridPane = new GridPane();
        Scene scene = new Scene(pane, 500, 300);

        // Create the text field and label
        Label dateLabel = new Label("Date and Time:");

        textBox = new TextField();
        textBox.setPrefColumnCount(30);
        textBox.setEditable(false);

        // Position the components
        gridPane.setPadding(new Insets(20));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        gridPane.add(dateLabel, 0, 0);
        gridPane.add(textBox, 0, 1);

        // Create the menu
        MenuBar menuBar = new MenuBar();
        Menu menu = new Menu("Menu");

        MenuItem dateItem = new MenuItem("Display Date and Time");
        MenuItem saveItem = new MenuItem("Save to Log File");
        MenuItem colorItem = new MenuItem("Change Background Color");
        MenuItem exitItem = new MenuItem("Exit");

        // Generate a random green hue once
        Random random = new Random();
        int hue = 90 + random.nextInt(61);

        greenColor = Color.hsb(hue, 0.65, 0.85);

        colorItem.setText("Change Background Color (" + hue + " degrees)");

        // Display the current date and time
        dateItem.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                LocalDateTime now = LocalDateTime.now();

                DateTimeFormatter format =
                        DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

                textBox.setText(now.format(format));
            }
        });

        // Save the text field contents to log.txt
        saveItem.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                try (FileWriter writer = new FileWriter("log.txt")) {

                    writer.write(textBox.getText());

                    Alert alert = new Alert(AlertType.INFORMATION,
                            "Text saved to log.txt.");
                    alert.showAndWait();

                } catch (IOException e) {

                    Alert alert = new Alert(AlertType.ERROR,
                            "Unable to save the log file.");
                    alert.showAndWait();
                }
            }
        });

        // Apply the original random green color
        colorItem.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                pane.setBackground(new Background(
                        new BackgroundFill(greenColor,
                                CornerRadii.EMPTY, Insets.EMPTY)));
            }
        });

        // Exit the program
        exitItem.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                Platform.exit();
            }
        });

        // Add the menu items
        menu.getItems().addAll(dateItem, saveItem, colorItem, exitItem);
        menuBar.getMenus().add(menu);

        pane.setTop(menuBar);
        pane.setCenter(gridPane);

        // Display the application
        applicationStage.setScene(scene);
        applicationStage.setTitle("JavaFX Menu Application");
        applicationStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
