module com.messagerie {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    // Hibernate / JPA
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    // BCrypt
    requires jbcrypt;

    // SQL
    requires java.sql;

    // ✅ Opens corrigés
    opens com.messageriechat.client to javafx.graphics, javafx.fxml;
    opens com.messageriechat.ui to javafx.fxml, javafx.graphics;
    opens com.messageriechat.model to org.hibernate.orm.core, jakarta.persistence;
    opens com.messageriechat.utilitaires to org.hibernate.orm.core;
    opens com.messageriechat.dao to org.hibernate.orm.core;
    opens com.messageriechat.server to org.hibernate.orm.core;
    opens com.messageriechat.utils to org.hibernate.orm.core;
    // ✅ Exports

}