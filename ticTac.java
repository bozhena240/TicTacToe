package com.example.tictactoe;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ticTac extends Application{
    private boolean isXTurn = true;
    private Button[][] buttons = new Button[3][3];
    private Label statusLabel = new Label("Turn: X");

    @Override
    public void start(Stage primaryStage){
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);

        for(int row = 0; row < 3; row++){
            for(int col = 0; col < 3; col++){
                Button btn = new Button();
                btn.setPrefSize(100,100);
                btn.setStyle("fx-font-size: 36");
                final int r = row;
                final int c = col;
                btn.setOnAction(e-> handleMove(btn,r,c));
                buttons[row][col]=btn;
                grid.add(btn, col, row);
            }
        }
        Button restartBtn = new Button("restart");
        restartBtn.setOnAction(e-> resetGame());

        VBox root = new VBox(10,statusLabel,grid,restartBtn);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 350, 450);
        primaryStage.setTitle("Tic Tac Toe");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    private void handleMove(Button btn, int row, int col){
        if(btn.getText().isEmpty()){
            String symbol = isXTurn ? "X" : "O";
            btn.setText(symbol);

            if(checkWin(symbol)){
                statusLabel.setText("winner: " + symbol);
                disableAllButtons();
            }else if (checkDraw()){
                statusLabel.setText("It's a Draw");
            }else{
                isXTurn = !isXTurn;
                statusLabel.setText("Turn. " + (isXTurn ? "X" : "O"));
            }
        }
    }
    private boolean checkWin(String symbol){
    for(int i = 0; i < 3; i++){
        if(     symbol.equals(buttons[i][0].getText()) &&
                symbol.equals(buttons[i][1].getText()) &&
                symbol.equals(buttons[i][2].getText())){
            highLightWinningCells(new int[][]{{i,0},{i,1},{i,2}});
            return true;
        }
        if( symbol.equals(buttons[0][i].getText()) &&
            symbol.equals(buttons[1][i].getText()) &&
            symbol.equals(buttons[2][i].getText())){
            highLightWinningCells(new int[][]{{0,i}, {1,i}, {2,i}});
            return true;
        }
    }
    if(symbol.equals(buttons[0][0].getText()) &&
       symbol.equals(buttons[1][1].getText()) &&
       symbol.equals(buttons[2][2].getText())){
        highLightWinningCells(new int[][]{{0,0},{1,1},{2,2}});
        return true;
    }
    if(symbol.equals(buttons[0][2].getText()) &&
       symbol.equals(buttons[1][1].getText()) &&
       symbol.equals(buttons[2][0].getText())){
        highLightWinningCells(new int[][]{{0,2},{1,1},{2,0}});
        return true;
    }
    return false;
}
private void highLightWinningCells(int[][] cells){
        for(int[] cell : cells){
            int row = cell[0];
            int col = cell[1];
            buttons[row][col].setStyle("-fx-background-color: lightgreen; -fx-font-size: 36;");
        }
}

private boolean checkDraw(){
    for(Button[] row : buttons){
        for(Button btn : row){
            if(btn.getText().isEmpty()){
                return false;
            }
        }
    }
    return true;
}
    private void disableAllButtons(){
    for(Button[] row : buttons){
        for(Button btn : row){
            btn.setDisable(true);
        }
    }
}
private void resetGame(){
    isXTurn = true;
    statusLabel.setText("Turn: X");
    for(Button[] row : buttons){
        for(Button btn : row){
            btn.setText("");
            btn.setDisable(false);
            btn.setStyle("");
        }
    }
}
public static void main(String[] args){
    launch(args);
    }
}