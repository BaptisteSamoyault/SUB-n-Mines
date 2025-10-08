package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;


//Old Main

//public class Main extends Application {
//    
//    private static final int size = 6;
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//    
//    @Override
//    public void start(Stage primaryStage) {
//        //Let's create the buttons
//        Button startButton = new Button("Start");
//        Button aboutButton = new Button("About the game");
//        
//        //HBox buttonBox = new HBox(10); // 10 pixels might not be enough
//        HBox buttonBox = new HBox(30); 
//        buttonBox.setAlignment(Pos.CENTER); 
//        buttonBox.getChildren().addAll(startButton, aboutButton);
//
//        // Pane + buttons
//        StackPane startPane = new StackPane(buttonBox);
//        Scene startScene = new Scene(startPane, 500, 500);
//        
//        // for "start""
//        startButton.setOnAction(e -> primaryStage.setScene(createGridScene(primaryStage)));
//
//        // for the button "About the game"
//        aboutButton.setOnAction(e -> showAboutPopup());
//
//        // setting of the window
//        primaryStage.setTitle("SUB'N MINES");
//        primaryStage.setScene(startScene);
//        primaryStage.show();
//    }
//
//    // we create the grid
//    private Scene createGridScene(Stage primaryStage) {
//        GridPane grid = new GridPane();
//        grid.setPadding(new Insets(10));
//        
//        for (int i = 0; i < size; i++) {
//            for (int j = 0; j < size; j++) {
//                Button btn = new Button();
//                btn.setPrefSize(40, 40);
//                // btn.setOnAction(e -> handleClick(btn));
//                grid.add(btn, i, j);
//            }
//        }
//        
//        BorderPane root = new BorderPane();
//        root.setCenter(grid);
//        
//        return new Scene(root, 500, 500);
//    }
//
//    // Méthode pour afficher le pop-up "About the game"
//    private void showAboutPopup() {
//        Alert alert = new Alert(AlertType.INFORMATION);
//        alert.setTitle("About the game");
//        alert.setHeaderText(null);
//        alert.setContentText("To be defined...");
//        alert.showAndWait();
//    }
//    
//    
//    private void handleClick(Button btn) {
//        if (btn.getText().isEmpty()) {
//            btn.setText("O");
//        }
//    }
//}


import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        GridModel model = new GridModel(6, 2);
        GridView view = new GridView(primaryStage);
        //GridController controller = new GridController(model, view);
        GridController controller = new GridController(primaryStage, model, view);

        // Afficher la scène de démarrage
        primaryStage.setTitle("SUB'N MINES");
        primaryStage.setScene(view.getStartScene());
        primaryStage.show();
    }
}
