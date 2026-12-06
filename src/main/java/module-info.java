module cl.novaplay.novaplay {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens cl.novaplay.novaplay to javafx.fxml;
    opens cl.novaplay.novaplay.controller to javafx.fxml;
    opens cl.novaplay.novaplay.model to javafx.base;
    exports cl.novaplay.novaplay;
}