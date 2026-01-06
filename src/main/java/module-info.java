module ec.edu.espoch.proyectojavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.proyectojavafx to javafx.fxml;
    exports ec.edu.espoch.proyectojavafx;
}
