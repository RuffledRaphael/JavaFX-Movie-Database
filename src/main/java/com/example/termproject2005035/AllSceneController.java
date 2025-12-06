package com.example.termproject2005035;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AllSceneController {
    static List<Movie> list;

    @FXML
    TableView<Movie> table;
    @FXML
    TableColumn<Movie, String> colTitle;
    @FXML
    TableColumn<Movie, Integer> colYear;
    @FXML
    TableColumn<Movie, String> colGenre;
    @FXML
    TableColumn<Movie, Integer> colRunTime;
    @FXML
    TableColumn<Movie, Integer> colBudget;
    @FXML
    TableColumn<Movie, Integer> colRevenue;
    @FXML
    Label labelProduction;

    void load(){
        table.getItems().clear();

        for(Movie m : list) {
            table.getItems().add(m);
        }
    }
    @FXML
    void initialize() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("ReleaseYear"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("GenreAll"));
        colRunTime.setCellValueFactory(new PropertyValueFactory<>("RunningTime"));
        colBudget.setCellValueFactory(new PropertyValueFactory<>("Budget"));
        colRevenue.setCellValueFactory(new PropertyValueFactory<>("Revenue"));
        labelProduction.setText(list.get(0).getProductionCompany());

        new Thread( ()-> {
            while(true) {
                load();
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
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
