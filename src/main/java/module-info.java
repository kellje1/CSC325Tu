module com.chap5tipcalculator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.chap5tipcalculator to javafx.fxml;
    exports com.chap5tipcalculator;
}