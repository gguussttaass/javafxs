module com.benediktas.demojavafxproject {

    requires javafx.controls;
    requires javafx.fxml;

    opens com.benediktas.demojavafxproject to javafx.fxml;
    opens com.benediktas.demojavafxproject.controllers to javafx.fxml;
    opens com.benediktas.demojavafxproject.models to javafx.base;

    exports com.benediktas.demojavafxproject;
}