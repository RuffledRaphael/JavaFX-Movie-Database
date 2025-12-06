package Network;

import java.io.Serializable;

public class DataWrapper implements Serializable {

    public String production;
    public String command;
    public Object data;

    public DataWrapper( String production ,String command, Object data) {
        this.production = production;
        this.command = command;
        this.data = data;
    }

}
