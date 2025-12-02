package mvn.jdbc.application;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class Database {
    private String db_url;
    private String db_user;
    private String db_password;
}
