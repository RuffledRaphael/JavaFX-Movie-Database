package com.example.termproject2005035;

import Network.DataWrapper;
import Network.SocketWrapper;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Client extends Application {
    public static void main(String[] args) throws IOException {
        SocketWrapper server = new SocketWrapper("127.0.0.1", 33344);
        LoginSceneController.server = server;
        new Thread(() -> {
            try {
                while (true) {
                    Object data = server.read();
                    //System.out.println("received");
                    DataWrapper dw = (DataWrapper) data;

                    if (dw.command.equals("loginData")) {
                        MenuSceneController.list = (ArrayList<Movie>) dw.data;
                        MostRecent.list = (ArrayList<Movie>) dw.data;
                        MostRevenue.list = (ArrayList<Movie>) dw.data;
                        TotalProfit.list=(ArrayList<Movie>) dw.data;
                        AllSceneController.list = (ArrayList<Movie>) dw.data;
                    }
                    else if (dw.command.equals("productionList")) {
                        List<String> productionNameClient = (ArrayList) dw.data;
                        //LoginSceneController.productionNameList= productionNameClient;
                        MenuSceneController.productionNameList = productionNameClient;
                    }
                    else if (dw.command.equals("update")) {
                        DataWrapper newDw = new DataWrapper(MenuSceneController.production, "sendList", "nothing");
                        System.out.println("update came");
                        server.write(newDw);
                    }
                }

            } catch (IOException e) {
                System.out.println("Server disconnected");
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }

        }).start();

        launch();
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("login-scene.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 500);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}