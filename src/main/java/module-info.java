module cl.novaplay.novaplay {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.novaplay.novaplay to javafx.fxml;
    exports cl.novaplay.novaplay;
}