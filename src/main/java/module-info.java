module com.example.termproject2005035 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.termproject2005035 to javafx.fxml;
    exports com.example.termproject2005035;
}