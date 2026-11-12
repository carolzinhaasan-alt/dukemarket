module br.dev.evelyn.dukemarket.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.mysql.j;
    

    opens br.dev.evelyn.dukemarket.javafx to javafx.fxml;
    opens controller to javafx.fxml;
    
    exports br.dev.evelyn.dukemarket.javafx;
    exports controller;
    exports bean;
    exports dao;
    exports connection;
   
    requires java.base;
}





  
