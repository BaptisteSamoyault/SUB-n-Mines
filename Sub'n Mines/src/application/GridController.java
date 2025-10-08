package application;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class GridController {
    private GridModel model;
    private GridView view;
    private Stage primaryStage;

    //public GridController(GridModel model, GridView view, GridView gridView) {
    public GridController(Stage primaryStage, GridModel model, GridView view) {
//    	model = new GridModel(6, 2);
//    	view = new GridView(primaryStage);
//    	
    	this.primaryStage = primaryStage;
    	this.model = model;
        this.view = view;

        // Settings of the butons 
        view.getStartButton().setOnAction(e -> startGame());
        view.getAboutButton().setOnAction(e -> showAboutPopup());
        
    }
    
    
    public void startGame() {
        Scene scene = view.createGridScene(model);  // Create the game's scene
//        Stage stage = (Stage) view.getStartButton().getScene().getWindow();
//        stage.setScene(scene);  // Remplace la scène actuelle par la scène de jeu
        primaryStage.setScene(scene);
    }
    

    // "Start"
//    private void startGame() {
//    	//Scene scene = gridView.createGridScene();
//    	// create the grid
//    	view.createGridScene(model);  
//        
//     // I get the info of the main window
//        Stage primaryStage = (Stage) view.getStartScene().getWindow();  
//     // Change la scène pour afficher la grille
//     //
//        primaryStage.setScene(view.getGridScene());  
//    }

    //pop-up "About the game"
    private void showAboutPopup() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("About the game");
        alert.setHeaderText(null);
        alert.setContentText("working on it, stay tunned");
        alert.showAndWait();
    }
}

