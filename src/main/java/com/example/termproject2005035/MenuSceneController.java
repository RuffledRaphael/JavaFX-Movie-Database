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
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MenuSceneController implements Initializable {

    public static List<Movie> list;
    public static SocketWrapper server;
    public static String production;
    public static List<String> productionNameList;
    @FXML
    Label labelProduction;

//    @Override
//    public void initialize(URL location, ResourceBundle resources) {
//        labelProduction.setText(production);
//    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        labelProduction.setText(list.get(0).getProductionCompany());
    }
    @FXML
    private void onMostRecentClick(ActionEvent actionEvent) throws IOException {

        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        server.write(dw);
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("most-recent.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Most Recent Movies");
        stage.setScene(scene);
        stage.show();
    }

//    @FXML
//    private void onMaxRevClick(ActionEvent actionEvent) throws IOException {
//
//        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
//        server.write(dw);
//        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
//        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("most-revenue.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
//        stage.setTitle("Maximum Revenue Movie");
//        stage.setScene(scene);
//        stage.show();
//    }
//
//    @FXML
//    private void onTotalProfitClick(ActionEvent actionEvent) throws IOException {
//        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
//        server.write(dw);
//        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
//        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("total-profit.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
//        stage.setTitle("Total profit");
//        stage.setScene(scene);
//        stage.show();
//    }

    @FXML
    private void onBackToLoginClick(ActionEvent actionEvent) throws IOException {
        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        server.write(dw);
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("login-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    public void onAddMovieClick(ActionEvent actionEvent) throws IOException {
        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        server.write(dw);
        AddMovieController.production= production;
        AddMovieController.server=server;
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("add-movie.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Add Movie");
        stage.setScene(scene);
        stage.show();
    }

    public void onTransferClick(ActionEvent actionEvent) throws IOException {

        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        server.write(dw);
        DataWrapper sendDw = new DataWrapper(production, "productionList", "");
        server.write(sendDw);
        TransferController.productionNameList = productionNameList;
        TransferController.production=production;
        TransferController.server=server;
        TransferController.list=list;
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("transfer-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Transfer Movie");
        stage.setScene(scene);
        stage.show();

    }

    public void onShowAllClick(ActionEvent actionEvent) throws IOException {

        DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        server.write(dw);
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("all-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("All Movies");
        stage.setScene(scene);
        stage.show();


    }


    public void onAboutClick(ActionEvent actionEvent) throws IOException {
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("about-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }


}
