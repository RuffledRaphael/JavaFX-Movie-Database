package com.example.termproject2005035;

import Network.DataWrapper;
import Network.SocketWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;


public class LoginSceneController {

    public static SocketWrapper server;
    public static List<String> productionNameList;
    @FXML
    TextField logintext;


    @FXML
    private void onLoginClick(ActionEvent actionEvent) throws IOException {

        String production = logintext.getText();
        MenuSceneController.production = production;
        DataWrapper dw = new DataWrapper(production, "sendList", "nothing");
        server.write(dw);
        System.out.println("request sent");
        DataWrapper sendDw = new DataWrapper(production, "productionList", "");
        server.write(sendDw);
        MenuSceneController.server = server;
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void onExitClick(ActionEvent actionEvent) throws IOException {
        DataWrapper sendDw = new DataWrapper("", "endClient", "");
        server.write(sendDw);
        System.exit(0);
    }



}
