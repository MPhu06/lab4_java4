package poly.utils;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.Objects;

public class XJPA {
    public static final EntityManagerFactory factory;

    static {
        try {
            factory = Persistence.createEntityManagerFactory("PolyOE",
                    Collections.<String, Object>singletonMap("javax.persistence.jdbc.password",
                            Objects.requireNonNull(System.getenv("POLYOE_DB_PASSWORD"),
                                    "Set the POLYOE_DB_PASSWORD environment variable")));
        } catch (RuntimeException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }
}
