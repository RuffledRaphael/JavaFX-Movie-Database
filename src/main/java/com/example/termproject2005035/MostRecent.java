package com.example.termproject2005035;

import Network.DataWrapper;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MostRecent {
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
    Label label;

    @FXML
    Label labelProduction;

    @FXML
    private void onMostRecentClick(ActionEvent actionEvent) throws IOException {

        //DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        //server.write(dw);

        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("most-recent.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Most Recent Movies");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void onMaxRevClick(ActionEvent actionEvent) throws IOException {

        //DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        //server.write(dw);
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("most-revenue.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Maximum Revenue Movie");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void onTotalProfitClick(ActionEvent actionEvent) throws IOException {
        //DataWrapper dw = new DataWrapper(production,"sendList", "nothing");
        //server.write(dw);
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("total-profit.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Total profit");
        stage.setScene(scene);
        stage.show();
    }

    static class sortByYear implements Comparator<Movie> {
        public int compare(Movie a, Movie b)
        {
            return ( a.getReleaseYear()  - b.getReleaseYear() );
        }
    }

    static List loadList(){
        Collections.sort(list, new sortByYear() );
        Collections.reverse(list);
        int recentYear = list.get(0).getReleaseYear();
        List<Movie> recentList= new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (recentYear == list.get(i).getReleaseYear())
                recentList.add(list.get(i));
        }
        return recentList;
    }
    @FXML
    void initialize(){
        colTitle.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("ReleaseYear"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("GenreAll"));
        colRunTime.setCellValueFactory(new PropertyValueFactory<>("RunningTime"));
        colBudget.setCellValueFactory(new PropertyValueFactory<>("Budget"));
        colRevenue.setCellValueFactory(new PropertyValueFactory<>("Revenue"));

        List<Movie> showList=loadList();
        label.setText("Most Recent Movies");
        labelProduction.setText(showList.get(0).getProductionCompany());

        for(Movie m : showList)
            table.getItems().add(m);
    }


    @FXML
    private void onBackMenuClick(ActionEvent actionEvent) throws IOException {
        Stage stage= (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("menu-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Menu");
        stage.setScene(scene);
        stage.show();
    }
}
