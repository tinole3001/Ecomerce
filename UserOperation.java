import java.util.Random;
import org.json.JSONObject;

class UserOperation{
    static final JSONObject user = new JSONObject();
    private static final Random random = new Random();
    private static final UserOperation instance = new UserOperation();
    private UserOperation(){}
    public static UserOperation getInstance(){
        return instance;
    }
    public String generateUniqueUserID(){
        return "u_" + random.nextInt(10);
    }
    public String encryptPassword(String password){
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder result = new StringBuilder("^^");

        for (int i = 0; i < password.length(); i++) {
            result.append(characters.charAt(random.nextInt(characters.length())));
            result.append(characters.charAt(random.nextInt(characters.length())));
            result.append(password.charAt(i));
        }
            result.append("$$");
        return result.toString();
    }
    public String decryptPassword(String encryptedPassword){
        StringBuilder result = new StringBuilder();
        for (int i = 4; i < encryptedPassword.length() - 2; i += 3) {
            result.append(encryptedPassword.charAt(i));
        }
        return result.toString();
    }
    public boolean validateUserName(String userName){
        if (userName == null || userName.isBlank()) {
            return false;
        }
        if (userName.equals(user.optString("user_name"))) {
            return true;
        }
        return false;
    }
    public boolean validatePassword(String userPassword){
        if (userPassword == null || userPassword.isBlank()) {
            return false;
        }
        if (userPassword.length() < 5) {
            return false;
        }
        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        for (int i = 0; i < userPassword.length(); i++) {
            char c = userPassword.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        return hasUppercase && hasLowercase && hasDigit;
    }
    public User login(String userName, String userPassword){
        if (userName.equals(user.getString("user_name")) && userPassword.equals(user.getString("user_password"))) {
            return new User(user.getString("user_id"), user.getString("user_name"), user.getString("user_password"), user.getString("user_register_time"), user.getString("user_role")) {};
        }
        return null;
    }
}