package com.mycompany.exercisepart13r4asis;

import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class TicTacToeView {
    
    private Player currentPlayer;
    
    public TicTacToeView(){
        this.currentPlayer = Player.X;
    }        
    
    public Parent getView(){
        
        Label text = new Label("Turn: " + currentPlayer.toString());
        text.setFont(Font.font("Monospaced", 40));     
        
        HBox textBox = new HBox(5);
        textBox.getChildren().add(text);
        textBox.setAlignment(Pos.TOP_CENTER);
        textBox.setPadding(new Insets(10,20,10,20));
        
        GridPane gameContainer = new GridPane(3, 3);
        
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                Button button = new Button(" ");
                button.setFont(Font.font("Monospaced", 40));
                button.setOnAction((event) -> {
                    
                    if(event.getTarget() instanceof Button){
                        if(!((Button) event.getTarget()).getText().equals(" ")) return;
                        
                        updateGrid(event, currentPlayer);
                        boolean victory = playerHasWon(gameContainer, currentPlayer);
                        if(victory){
                            updateVictoryMessage(text);
                            disableGrid(gameContainer);
                        }else{
                            switchPlayer();
                            updateScore(text, currentPlayer);                                                    
                        }
                    }
                });
                
                gameContainer.add(button, j, i);
            }
        }
        
        HBox gameBox = new HBox(5);
        gameBox.getChildren().add(gameContainer);
        gameBox.setAlignment(Pos.TOP_CENTER);
        
        BorderPane mainContainer = new BorderPane();        
        mainContainer.setTop(textBox);
        mainContainer.setCenter(gameBox);
                
        return mainContainer;
    }
    
    private void switchPlayer(){
        if(this.currentPlayer == Player.X){
            this.currentPlayer = Player.O;
        }else{
            this.currentPlayer = Player.X;
        }
    }
    
    private boolean playerHasWon(GridPane gameGrid, Player player){
    
        if(hasColumnVictory(gameGrid, player)) return true;
        if(hasRowVictory(gameGrid, player)) return true;
        if(hasDiagonalVictory(gameGrid, player)) return true;
        
        return false;
    }
    
    private void disableGrid(GridPane gameGrid){
        
        for(Node node: gameGrid.getChildren()){
            if(node instanceof Button){
                ((Button) node).setDisable(true);
            }
        }
        
    }
    
    private void updateGrid(Event event, Player player){
        ((Button) event.getTarget()).setText(player.toString());
    }
    
    private void updateScore(Label score, Player player){
        score.setText("Turn: " + player.toString());
    }
    
    private void updateVictoryMessage(Label label){
        label.setText("The end!");
    }
    
    private boolean hasColumnVictory(GridPane gameGrid, Player player){

        int columnTotal;
        
        for(int i = 0; i < 3; i++){
            
            columnTotal = 0;
            
            for(Node node: gameGrid.getChildren()){                
                if(node instanceof Button && GridPane.getColumnIndex(node) == i) {
                    if (((Button) node).getText().equals(player.toString())){
                        columnTotal++;
                    }
                }                
            }
            
            if(columnTotal == 3) return true;            
        }
        
        return false;
    }
    
    private boolean hasRowVictory(GridPane gameGrid, Player player){
        int rowTotal;
        
        for(int i = 0; i < 3; i++){
            
            rowTotal = 0;
            
            for(Node node: gameGrid.getChildren()){                
                if(node instanceof Button && GridPane.getRowIndex(node) == i) {
                    if (((Button) node).getText().equals(player.toString())){
                        rowTotal++;
                    }
                }                
            }
            
            if(rowTotal == 3) return true;            
        }
        
        return false;
    }
    
    private boolean hasDiagonalVictory(GridPane gameGrid, Player player){
        int diagonalTotal = 0;
        
        for(int i = 0; i < 3; i++){
                        
            for(Node node: gameGrid.getChildren()){                
                if(node instanceof Button && GridPane.getColumnIndex(node) == i && GridPane.getRowIndex(node) == i) {
                    
                    if (((Button) node).getText().equals(player.toString())){
                        diagonalTotal++;
                    }
                }                
            }
            
            if(diagonalTotal == 3) return true;
        }
        
        diagonalTotal = 0;
        
        for(int i = 2; i >= 0; i--){
            int complement = 2 - i;
                        
            for(Node node: gameGrid.getChildren()){                
                if(node instanceof Button && GridPane.getColumnIndex(node) == i && GridPane.getRowIndex(node) == complement) {
                    
                    if (((Button) node).getText().equals(player.toString())){
                        diagonalTotal++;
                    }
                }                
            }
            
            if(diagonalTotal == 3) return true;
        }        
                
        return false;
    }
    
}
