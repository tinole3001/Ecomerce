import org.json.JSONObject;

class Admin extends User{
    public Admin(String userID, String userName, String userPassword, String userRegisterTime, String userRole){
        this.userID = userID;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userRegisterTime = userRegisterTime;
        this.userRole = userRole;
    }
    public Admin(){
        this("", "", "", "", "admin");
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
}