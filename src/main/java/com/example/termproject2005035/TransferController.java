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
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;


public class TransferController implements Initializable {
    public static List<String> productionNameList;
    public static List<Movie> list;
    public static String production;
    public static SocketWrapper server;
    @FXML
    ChoiceBox<String> choiceProduction;
    @FXML
    ChoiceBox<String> choiceMovie;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        productionNameList.remove(production);
        choiceProduction.getItems().addAll(productionNameList);
        for(Movie m : list )
            choiceMovie.getItems().add(m.getName());
    }


    public void onBackMenuClick(ActionEvent actionEvent) throws IOException {
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }

    public void onTransferClick(ActionEvent actionEvent) throws IOException {
        String title = choiceMovie.getValue();
        String toProduction= choiceProduction.getValue();
        int i=0;
        Movie transferMovie = null;
        for(i=0; i<list.size(); i++)
        {
            if(list.get(i).getName().equalsIgnoreCase(title)) {
                transferMovie = list.get(i);
                break;
            }
        }

        transferMovie.setProductionCompany(toProduction);
        DataWrapper dw= new DataWrapper(production, "transfer", transferMovie);
        server.write(dw);
        System.out.println("transfer request sent");
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }
}
