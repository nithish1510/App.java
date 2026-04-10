package com.mycompany.miniproject;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class App extends Application {
    ListView<String> teamList = new ListView<>();
    ListView<String> matchList = new ListView<>();
    @Override
    public void start(Stage stage) {
        Label title = new Label("Sports Tournament System");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        TextField teamField = new TextField();
        teamField.setPromptText("Enter Team Name");
        Button addTeamBtn = new Button("Add Team");
        addTeamBtn.setOnAction(e -> {
            String team = teamField.getText();
            if (!team.isEmpty()) {
                teamList.getItems().add(team);
                teamField.clear();
            }
        });
        VBox teamBox = new VBox(10, new Label("Register Team"), teamField, addTeamBtn, teamList);
        teamBox.setPadding(new Insets(10));
        teamBox.setStyle("-fx-border-color: black;");
        TextField team1Field = new TextField();
        team1Field.setPromptText("Team 1");
        TextField team2Field = new TextField();
        team2Field.setPromptText("Team 2");
        TextField scoreField = new TextField();
        scoreField.setPromptText("Score (e.g., 2-1)");
        Button addMatchBtn = new Button("Add Match Result");
        addMatchBtn.setOnAction(e -> {
            String t1 = team1Field.getText();
            String t2 = team2Field.getText();
            String score = scoreField.getText();
            if (!t1.isEmpty() && !t2.isEmpty() && !score.isEmpty()) {
                matchList.getItems().add(t1 + " vs " + t2 + " → " + score);
                team1Field.clear();
                team2Field.clear();
                scoreField.clear();
            }
        });
        VBox matchBox = new VBox(10,
                new Label("Add Match Result"),
                team1Field,
                team2Field,
                scoreField,
                addMatchBtn,
                matchList
        );
        matchBox.setPadding(new Insets(10));
        matchBox.setStyle("-fx-border-color: black;");
        HBox mainLayout = new HBox(20, teamBox, matchBox);
        mainLayout.setPadding(new Insets(10));
        VBox root = new VBox(10, title, mainLayout);
        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Tournament Manager");
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}