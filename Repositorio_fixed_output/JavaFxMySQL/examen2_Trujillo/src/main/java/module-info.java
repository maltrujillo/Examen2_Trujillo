module co.edu.poli.examen2_Trujillo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;

    opens co.edu.poli.examen2_Trujillo.vista to javafx.fxml, javafx.graphics;
    opens co.edu.poli.examen2_Trujillo.controlador to javafx.fxml;
    exports co.edu.poli.examen2_Trujillo.controlador;
    exports co.edu.poli.examen2_Trujillo.modelo;
    exports co.edu.poli.examen2_Trujillo.servicios;
    exports co.edu.poli.examen2_Trujillo.vista;
}
