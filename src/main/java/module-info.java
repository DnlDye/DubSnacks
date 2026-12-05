module com.mycompany.ultimo_projecto {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.ultimo_projecto to javafx.fxml;
    opens com.mycompany.ultimo_projecto.controller to javafx.fxml;
    exports com.mycompany.ultimo_projecto;
}
