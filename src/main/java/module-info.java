
module br.dev.evelyn.dukemarket.javafx {
    
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.logging;
    requires java.base;
    

    opens br.dev.evelyn.dukemarket.javafx to javafx.fxml;
    opens br.dev.evelyn.dukemarket.javafx.controller to javafx.fxml;
    
    exports br.dev.evelyn.dukemarket.javafx.controller;
    exports br.dev.evelyn.dukemarket.javafx;
    exports br.dev.evelyn.dukemarket.javafx.ClientesDAO;
    exports br.dev.evelyn.dukemarket.javafx.model;
    exports connection;
    
    requires mysql.connector.j;
   

}





  
