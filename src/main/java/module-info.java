module com.example.trabalho3b {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires org.apache.httpcomponents.httpcore;
    requires org.apache.httpcomponents.httpclient;

    opens com.example.trabalho3b to javafx.fxml;
    exports com.example.trabalho3b;

    exports com.example.trabalho3b.util;
    opens com.example.trabalho3b.util to javafx.fxml, com.google.gson;
}
