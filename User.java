import org.json.JSONObject;

abstract class User {
    protected String userID;
    protected String userName;
    protected String userPassword;
    protected String userRegisterTime;
    protected String userRole;

    public User(String userID, String userName, String userPassword, String userRegisterTime, String userRole) {
        this.userID = userID;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userRegisterTime = userRegisterTime;
        this.userRole = userRole;
    }

    public User() {
        this("", "", "", "", "customer");
    }

    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("user_id", userID);
        json.put("user_name", userName);
        json.put("user_password", userPassword);
        json.put("user_register_time", userRegisterTime);
        json.put("user_role", userRole);

        return json.toString();
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }
}