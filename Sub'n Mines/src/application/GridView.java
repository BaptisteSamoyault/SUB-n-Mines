package application;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
//import javafx.event.EventHandler;
//import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;

public class GridView {
    private GridPane grid;
    private Button startButton;
    private Button aboutButton;
    private Scene startScene;
    private Scene gridScene;
    private Stage primaryStage;
    
    public GridView(Stage primaryStage) {
    	this.primaryStage = primaryStage;
        initializeStartScene();
    }
    

    // Initialize the Scene
    private void initializeStartScene() {
        startButton = new Button("Start");
        aboutButton = new Button("About the Game");

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(startButton, aboutButton);

        StackPane startPane = new StackPane(buttonBox);
        startScene = new Scene(startPane, 500, 500);
    }

    // Create the scene with the grid
    public Scene createGridScene(GridModel model) {
        grid = new GridPane();
        grid.setPadding(new Insets(10));

        for (int i = 0; i < model.getSize(); i++) {
            for (int j = 0; j < model.getSize(); j++) {
                Button btn = new Button();
                btn.setPrefSize(40, 40);
                
                final int row = i;
                final int col = j;
                
                btn.setOnAction(e->handleClick(model, btn, row, col));
                
                //well... not proud of it, since my css file isn't working
                btn.setStyle("-fx-font-size: 14px; -fx-background-color: lightblue;");
                grid.add(btn, i, j);
            }
        }

        BorderPane root = new BorderPane();
        root.setCenter(grid);
        
        gridScene = new Scene(root, 500, 500);
        
        //I 'LL TRY TO MAKE IT WORK SOON !!!
        //gridScene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());


        return gridScene;
        
    }
    
    
    private void handleClick(GridModel model, Button btn, int row, int col) {
        if (model.isMine(row, col)) {
            btn.setText("M");  //  "M" for mine
            gameOver();        // if mine then game over
        } else {
            btn.setText("");
        }
        btn.setDisable(true);  // disable the mine //useless for now 
    }
    
    private void gameOver() {
    	Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText("You clicked on a mine; too bad!");
        
        
        alert.showAndWait();
        
    	 primaryStage.setScene(startScene);
    }

    // Getters 
    public Scene getStartScene() {
        return startScene;
    }

    public Scene getGridScene() {
        return gridScene;
    }

    public Button getStartButton() {
        return startButton;
    }

    public Button getAboutButton() {
        return aboutButton;
    }
}
