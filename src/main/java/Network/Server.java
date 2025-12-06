package Network;

import com.example.termproject2005035.Movie;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Server {
    public static void main(String[] args) throws IOException {
        List<Movie> movieList = new ArrayList<Movie>();

        BufferedReader br = new BufferedReader(new FileReader("movies.txt"));
        while (true) {
            String line = br.readLine();
            if (line == null) break;
            String[] values = line.split(",");
            Movie newMovie = new Movie(values[0], Integer.parseInt(values[1]), values[2], values[3], values[4], Integer.parseInt(values[5]), values[6], Integer.parseInt(values[7]), Integer.parseInt(values[8]));
            movieList.add(newMovie);
        }
        br.close();

        ServerSocket server = new ServerSocket(33344);
        System.out.println("Server started");
        HashMap<String, SocketWrapper> clientMap = new HashMap<>();

        while (true) {
            Socket clientSocket = server.accept();
            System.out.println("client joined");
            SocketWrapper client = new SocketWrapper(clientSocket);
            new Thread(() -> {
                try {
                    while (true) {
                        DataWrapper dw = (DataWrapper) client.read();
                        //System.out.println("request received");
                        String production = dw.production;
                        clientMap.put(production, client);
                        ServerFunctions.list = movieList;

                        if (dw.command.equals("sendList")) {
                            List<Movie> productionList = ServerFunctions.sendList(production);
                            DataWrapper sendDw = new DataWrapper(production, "loginData", productionList);
                            client.write(sendDw);
                            //System.out.println("list sent");

                        } else if (dw.command.equals("addmovie")) {
                            Movie newMovie = (Movie) dw.data;
                            movieList.add(newMovie);
                            ServerFunctions.list = movieList;
                            List<Movie> productionList = new ArrayList<>();

                            for (int i = 0; i < movieList.size(); i++) {
                                if (production.equalsIgnoreCase(movieList.get(i).getProductionCompany())) {
                                    productionList.add(movieList.get(i));
                                }
                            }

                            DataWrapper sendDw = new DataWrapper(production, "loginData", productionList);
                            client.write(sendDw);
                            //System.out.println("list sent");

                        } else if (dw.command.equals("productionList")) {
                            List<String> productionNameList = ServerFunctions.productionNames();
                            DataWrapper sendDw = new DataWrapper(production, "productionList", productionNameList);
                            client.write(sendDw);
                            //System.out.println("list sent");

                        } else if (dw.command.equals("transfer")) {
                            Movie transferMovie = (Movie) dw.data;
                            String Title = transferMovie.getName();

                            for (int i = 0; i < movieList.size(); i++) {
                                if (movieList.get(i).getName().equalsIgnoreCase(Title)) {
                                    movieList.remove(i);
                                    break;
                                }
                            }

                            movieList.add(transferMovie);
                            List<Movie> productionList = new ArrayList<>();
                            int status = 0;
                            for (int i = 0; i < movieList.size(); i++) {
                                if (production.equalsIgnoreCase(movieList.get(i).getProductionCompany())) {
                                    productionList.add(movieList.get(i));
                                }
                            }

                            for (String x : clientMap.keySet()) {
                                DataWrapper sendDw = new DataWrapper(production, "update", "");
                                clientMap.get(x).write(sendDw);
                            }
                            //System.out.println("list sent");

                        } else if (dw.command.equals("endClient")) {
                            BufferedWriter bw = new BufferedWriter(new FileWriter("movies.txt"));
                            for (int i = 0; i < movieList.size(); i++) {
                                String detail = movieList.get(i).getName() + "," + movieList.get(i).getReleaseYear() + "," + movieList.get(i).getGenre1() + "," + movieList.get(i).getGenre2() + "," + movieList.get(i).getGenre3() + "," + movieList.get(i).getRunningTime() + "," + movieList.get(i).getProductionCompany() + "," + movieList.get(i).getBudget() + "," + movieList.get(i).getRevenue();
                                bw.write(detail);
                                bw.write(System.lineSeparator());
                            }
                            bw.close();
                        }

                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }

            }).start();

        }

    }
}
