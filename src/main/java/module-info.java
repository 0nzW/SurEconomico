module cl.duoc.sureconomico {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.sureconomico to javafx.fxml;
    exports cl.duoc.sureconomico;
}