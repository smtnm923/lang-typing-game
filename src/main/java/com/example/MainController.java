package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainController {
    @FXML 
    private StackPane rootPane;
    @FXML 
    private VBox titlePane;
    @FXML 
    private VBox gamePane;
    @FXML 
    private VBox resultPane;

    @FXML 
    private Button startButton;
    @FXML 
    private Button goResultButton;//仮のボタン
    @FXML 
    private Button backToTitleButton;

    @FXML 
    private Label wordLabel;
    @FXML 
    private Label strokeLabel;
    @FXML 
    private Label missLabel;

    private List<HangulUtils.KeyStroke> strokes = new ArrayList<>();
    private int currentStrokeIndex = 0;

    @FXML
    private void initialize() {
        showTitlePane();

        startButton.setOnAction(e -> {
            startGame();
        });
        goResultButton.setOnAction(e -> {
            showResultPane();
        });
        backToTitleButton.setOnAction(e -> {
            showTitlePane();
        });

        Platform.runLater(() -> {
            rootPane.getScene().setOnKeyPressed(e -> handleKeyPressed(e));
        });
    }

    private void startGame(){
        showGamePane();
        loadWord("감사합니다");
        rootPane.requestFocus();
    }

    private void loadWord(String word){
        wordLabel.setText(word);
        missLabel.setText("");
        strokes = HangulUtils.decompose(word);
        currentStrokeIndex = 0;
        updateStrokeLabel();
    }

    private void updateStrokeLabel(){
        StringBuilder sb = new StringBuilder();
        for(int i = currentStrokeIndex; i < strokes.size(); i++){
            sb.append(strokes.get(i).displayJamo());
        }
        strokeLabel.setText(sb.toString()); 
    }

    private void handleKeyPressed(KeyEvent event){
        if(!gamePane.isVisible()){
            return;
        }

        String typed = event.getText();
        if(typed == null || typed.isEmpty()){
            return;
        }

        HangulUtils.KeyStroke expected = strokes.get(currentStrokeIndex);
        if(expected.keyChar().equals(typed)){
            missLabel.setText("");
            currentStrokeIndex++;

            if(currentStrokeIndex >= strokes.size()){
                showResultPane();
            } else{
                updateStrokeLabel();
            }
        } else {
            missLabel.setText("ミス！[ " + expected.displayJamo() + " ] を入力してください");
        }
    }


    private void showTitlePane() {
        titlePane.setVisible(true);
        gamePane.setVisible(false);
        resultPane.setVisible(false);
    }

    private void showGamePane() {
        titlePane.setVisible(false);
        gamePane.setVisible(true);
        resultPane.setVisible(false);
    }

    private void showResultPane() {
        titlePane.setVisible(false);
        gamePane.setVisible(false);
        resultPane.setVisible(true);
    }
}
