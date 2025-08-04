package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class WalletGenerator extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Wallet Generator - Coming Soon!");
        Scene scene = new Scene(label, 400, 200);
        primaryStage.setTitle("Wallet Generator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    

    public static void main(String[] args) {
        launch(args);
    }
    
    
}
