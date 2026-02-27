package com.mycompany.exercisepart13r4asis;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {        
        
        TicTacToeView game = new TicTacToeView();
        Parent gameView = game.getView();
        
        Scene scene = new Scene(gameView, 320, 320);
        stage.setTitle("Tic Tac Toe");        
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}