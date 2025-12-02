package mvn.jdbc.application;

import lombok.Builder;
import lombok.ToString;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Application {

    /**
     * Create new Logger instance with name "db.database"
     */
    private static final Logger log = LogManager.getLogger("db.database");

    public static void main(String[] args) {
        // Nie System.out.println in Produktivcode verwenden!
        // System.out.println("Hello Database!");

        // Logger statt println:
        log.info("Hello Database!");

        log.fatal("log-message at level: fatal");
        log.error("log-message at level: error");
        log.warn("log-message at level: warning");
        log.debug("log-message at level: debug");
        log.trace("log-message at level: trace");

        Database db = Database.builder()
            .db_url("jdbc:h2:mem:freerider")
            .db_user("sa")
            .db_password("")
            .build();

        if (db == null) {
            log.error("error building database, db==null");
        } else {
            // System.out.println(db.toString());
            log.info(String.format("Database built with attributes: %s", db.toString()));
        }
    }
}
