module co.edu.uniquindio.proyectofinal.plataformadeenvios {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens co.edu.uniquindio.proyectofinal.plataformadeenvios to javafx.fxml;
    opens co.edu.uniquindio.proyectofinal.plataformadeenvios.viewController to javafx.fxml;

    exports co.edu.uniquindio.proyectofinal.plataformadeenvios;
}
