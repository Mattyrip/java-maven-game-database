module java1_2023_vyp0007.archon {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.base;
    requires org.apache.logging.log4j.core;
    requires org.apache.logging.log4j;
    requires java.net.http;
    requires static lombok;
    requires com.fasterxml.jackson.databind;
    requires org.json;
    requires java.logging;

    opens java1_2023_vyp0007.archon to javafx.fxml;
    exports java1_2023_vyp0007.archon;
    exports java1_2023_vyp0007.archon.data;
}
