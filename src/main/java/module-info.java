module io.jfxdevelop.lab4_hard {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.jfxdevelop.lab4_hard to javafx.fxml;
    exports io.jfxdevelop.lab4_hard;
}