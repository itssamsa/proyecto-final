module co.edu.uniquindio.proyectofinal.plataformadeenvios {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.proyectofinal.plataformadeenvios to javafx.fxml;
    exports co.edu.uniquindio.proyectofinal.plataformadeenvios;
}