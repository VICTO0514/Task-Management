package queries;

public class UserQuery {

    public static final String INSERT =
        "INSERT INTO users(username,email,password_hash) VALUES(?,?,?)";

    public static final String LOGIN =
        "SELECT * FROM users WHERE email=? AND password_hash=?";

    public static final String FIND_BY_ID =
        "SELECT * FROM users WHERE user_id=?";
    
    public static final String FIND_BY_EMAIL =
    	"SELECT * FROM users WHERE email = ?";
    
    public static final String FIND_ALL = 
    	"SELECT user_id, username, email FROM users ORDER BY username";

}

