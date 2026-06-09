module es.cifpcarlos3.reservavideojuegos {
    requires javafx.controls;
    requires javafx.fxml;


    opens es.cifpcarlos3.reservavideojuegos to javafx.fxml;
    exports es.cifpcarlos3.reservavideojuegos;
}