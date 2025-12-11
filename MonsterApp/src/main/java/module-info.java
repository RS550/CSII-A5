module com.monsters.monsterapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;

    opens com.monsters.monsterapp to javafx.fxml;
    exports com.monsters.monsterapp;
}