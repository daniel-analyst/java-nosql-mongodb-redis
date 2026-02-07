module br.com.programmerhacker {
    requires javafx.controls;
    requires org.mongodb.bson;
    requires javafx.fxml;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.driver.core;
    requires redis.clients.jedis;
    requires com.google.gson;
    requires javafx.graphics;
    exports br.com.programmerhacker;
    opens br.com.programmerhacker.model to com.google.gson;
    opens br.com.programmerhacker.controller to javafx.fxml;
    opens br.com.programmerhacker to javafx.fxml;
    opens br.com.programmerhacker.viewmodel to javafx.base, javafx.fxml;
}
