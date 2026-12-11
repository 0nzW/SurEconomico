module cl.duoc.sureconomico {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.sureconomico to javafx.fxml;
    exports cl.duoc.sureconomico;
    exports cl.duoc.sureconomico.controlador;
    opens cl.duoc.sureconomico.controlador to javafx.fxml;
}