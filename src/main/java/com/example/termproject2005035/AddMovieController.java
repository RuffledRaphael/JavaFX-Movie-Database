package com.example.termproject2005035;

import Network.DataWrapper;
import Network.SocketWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AddMovieController implements Initializable {
    public static SocketWrapper server;

    public static String production;
    @FXML
    TextField movieTitle;
    @FXML
    TextField movieYear;
    @FXML
    TextField movieGenre1;
    @FXML
    TextField movieGenre2;
    @FXML
    TextField movieGenre3;
    @FXML
    TextField movieRunTime;
    @FXML
    TextField movieBudget;
    @FXML
    TextField movieRevenue;
    @FXML
    Label labelProduction;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        labelProduction.setText(production);
    }

    public void onAddClick(ActionEvent actionEvent) throws IOException {
        Movie newMovie = new Movie(movieTitle.getText(), Integer.parseInt(movieYear.getText()),movieGenre1.getText(),movieGenre2.getText(),movieGenre3.getText(),Integer.parseInt(movieRunTime.getText()), production,Integer.parseInt(movieBudget.getText()),Integer.parseInt(movieRevenue.getText()));

        DataWrapper dw = new DataWrapper(production,"addmovie", newMovie);
        server.write(dw);
        System.out.println("request sent");

        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }

    public void onBackMenuClick(ActionEvent actionEvent) throws IOException {
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }

}
