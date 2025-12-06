package com.example.termproject2005035;

import java.io.Serializable;

public class Movie implements Serializable {
    private String Name;
    private int ReleaseYear;
    private String Genre1,Genre2,Genre3;
    private int RunningTime;
    private String ProductionCompany;
    private int Budget;
    private int Revenue;

    private String GenreAll;

    public Movie(String name, int releaseYear, String genre1, String genre2, String genre3, int runningTime, String productionCompany, int budget, int revenue) {
        Name = name;
        ReleaseYear = releaseYear;
        Genre1 = genre1;
        Genre2 = genre2;
        Genre3 = genre3;
        RunningTime = runningTime;
        ProductionCompany = productionCompany;
        Budget = budget;
        Revenue = revenue;
    }

    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }

    public int getReleaseYear() {
        return ReleaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        ReleaseYear = releaseYear;
    }

    public String getGenre1() {
        return Genre1;
    }
    public void setGenre1(String genre1) {
        Genre1 = genre1;
    }

    public String getGenre2() {
        return Genre2;
    }
    public void setGenre2(String genre2) {
        Genre2 = genre2;
    }

    public String getGenre3() {
        return Genre3;
    }
    public void setGenre3(String genre3) {
        Genre3 = genre3;
    }

    public int getRunningTime() {
        return RunningTime;
    }
    public void setRunningTime(int runningTime) {
        RunningTime = runningTime;
    }

    public String getProductionCompany() {
        return ProductionCompany;
    }
    public void setProductionCompany(String productionCompany) {
        ProductionCompany = productionCompany;
    }

    public int getBudget() {
        return Budget;
    }
    public void setBudget(int budget) {
        Budget = budget;
    }

    public int getRevenue() {
        return Revenue;
    }
    public void setRevenue(int revenue) {
        Revenue = revenue;
    }

    public String getGenreAll() {
        String all;
        all=Genre1;

        if(!this.Genre2.equals("")){
            all+=", "+ this.Genre2;}

        if(!this.Genre3.equals("")){
            all+=", "+ this.Genre3;}

        return all;
    }

    /*public void displayMovie(){
        System.out.println("\nName: "+ this.Name );
        System.out.println("Released: "+this.ReleaseYear);
        System.out.print("Genres: "+ this.Genre1);

        if(this.getGenre2() != "")
            System.out.print(", "+ this.Genre2);
        if(this.getGenre3() != "")
            System.out.print(", "+ this.Genre3);

        System.out.println("\nRuntime: "+ this.RunningTime);
        System.out.println("Production Company: "+ this.ProductionCompany);
        System.out.println("Budget:  "+this.Budget);
        System.out.println("Revenue: "+this.Revenue);
    }*/

}
