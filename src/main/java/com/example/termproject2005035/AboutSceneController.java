package com.example.termproject2005035;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AboutSceneController {

    @FXML
    public void onBackMenuClick(ActionEvent actionEvent) throws IOException {
            Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 700, 500);
            stage.setTitle("Menu");
            stage.setScene(scene);
            stage.show();
    }
}

