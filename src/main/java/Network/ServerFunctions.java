package Network;

import com.example.termproject2005035.Movie;

import java.util.ArrayList;
import java.util.List;

public class ServerFunctions {
    public static List<Movie> list;
    public static String production;
    public static List<String> productionNameList;

    public static List sendList(String productionName){
        List<Movie> productionList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (productionName.equalsIgnoreCase(list.get(i).getProductionCompany())) {
                productionList.add(list.get(i));
            }
        }
        return productionList;
    }

    public static List productionNames(){
        List<String> productionNameList= new ArrayList<>();
        productionNameList.add(list.get(0).getProductionCompany());

        for(int i=1; i<list.size();i++) {

            for(int j=0; j<productionNameList.size() ; j++) {
                if(productionNameList.get(j).equals(list.get(i).getProductionCompany()))
                    break;
                else if(j==productionNameList.size()-1)
                    productionNameList.add(list.get(i).getProductionCompany());
            }
        }
        return productionNameList;
    }


}
