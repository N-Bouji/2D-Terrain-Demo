module test {
    
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires transitive javafx.controls;


    opens test to javafx.fxml;
    exports test;
}
