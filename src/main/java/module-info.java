module com.example.studentregistrationsystem {
    requires javafx.controls;
    requires javafx.fxml;
            
        requires org.controlsfx.controls;
                        requires org.kordamp.bootstrapfx.core;
            
    opens com.example.studentregistrationsystem to javafx.fxml;
    exports com.example.studentregistrationsystem;
}