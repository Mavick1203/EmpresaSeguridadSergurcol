module co.edu.uniquindio.poo.empresaseguridad {
    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.uniquindio.poo.empresaseguridad to javafx.fxml;
    exports co.edu.uniquindio.poo.empresaseguridad;
    exports co.edu.uniquindio.poo.empresaseguridad.Controller;
    opens co.edu.uniquindio.poo.empresaseguridad.Controller to javafx.fxml;
    exports co.edu.uniquindio.poo.empresaseguridad.ViewController;
    opens co.edu.uniquindio.poo.empresaseguridad.ViewController to javafx.fxml;
}