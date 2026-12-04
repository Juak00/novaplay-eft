module cl.novaplay.novaplay {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens cl.novaplay.novaplay to javafx.fxml;
    exports cl.novaplay.novaplay;
}