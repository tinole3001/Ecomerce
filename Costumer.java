import org.json.JSONObject;

class Customer extends User{
    protected String userEmail;
    protected String userMobile;

    public Customer(String userID, String userName, String userPassword, String userRegisterTime, String userRole, String userEmail, String userMobile){
        this.userID = userID;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userRegisterTime = userRegisterTime;
        this.userRole = userRole;
        this.userEmail = userEmail;
        this.userMobile = userMobile;
    }
    public Customer(){
        this("", "", "", "", "customer", "", "");
    }

    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("user_id", userID);
        json.put("user_name", userName);
        json.put("user_password", userPassword);
        json.put("user_register_time", userRegisterTime);
        json.put("user_role", userRole);
        json.put("user_email", userEmail);
        json.put("user_mobile", userMobile);

        return json.toString();
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
    public void setUserMobile(String userMobile) {
        this.userMobile = userMobile;
    }
}