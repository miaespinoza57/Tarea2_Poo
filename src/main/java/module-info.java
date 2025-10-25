module com.example.collectionmelodias {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.collectionmelodias to javafx.fxml;
    exports com.example.collectionmelodias;
}