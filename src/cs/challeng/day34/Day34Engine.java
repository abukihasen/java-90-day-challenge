package cs.challeng.day34;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Day34Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 34.1: Create MenuBar
        MenuBar menuBar = new MenuBar();

        // TODO 34.2: Create menus and MenuItems
        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");

        menuBar.getMenus().addAll(fileMenu,editMenu);


        MenuItem newItem = new MenuItem("New");
        MenuItem saveItem = new MenuItem("Save");
        MenuItem exitItem = new MenuItem("Exit");

        MenuItem cutItem = new MenuItem("Cut");
        MenuItem copyItem = new MenuItem("Copy");
        MenuItem pasteItem = new MenuItem("Paste");

        fileMenu.getItems().addAll(newItem, saveItem,exitItem);
        editMenu.getItems().addAll(cutItem,copyItem,pasteItem);


        // TODO 34.3: Create ContextMenu
        ContextMenu contextMenu = new ContextMenu();

        MenuItem selectAllItem = new MenuItem("Select All");
        MenuItem clearItem = new MenuItem("Clear");

        contextMenu.getItems().addAll(selectAllItem,clearItem);

        // TODO 34.4: Attach menus to the layout
        BorderPane root =new BorderPane();

        root.setTop(menuBar);

        TextArea textArea = new TextArea();
        textArea.setContextMenu(contextMenu);
        selectAllItem.setOnAction(event -> textArea.selectAll());
        clearItem.setOnAction(event -> textArea.clear());

        root.setCenter(textArea);


        // TODO 34.5: Display the application
        Scene scene = new Scene(root,700,400);
        stage.setTitle("MenuBar");
        stage.setScene(scene);
        System.out.println("=== DAY 34: NAVIGATION SYSTEMS — MENUBAR, MENU & CONTEXTMENU ===\n" +
               "Execution Completed Successfully.");
        stage.show();


    }

    public static void main(String[] args) {
        launch(args);

  }
}