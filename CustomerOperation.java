import org.json.JSONObject;
import java.util.List;
import java.util.ArrayList;

class CustomerListResult {
    private final int totalPages;
    private final List<Customer> customerList;

    CustomerListResult(int totalPages, List<Customer> customerList) {
        this.totalPages = totalPages;
        this.customerList = customerList;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }
}

class CustomerOperation{
    static final JSONObject customer = new JSONObject();
    public static final CustomerOperation instance = new CustomerOperation();
    private CustomerOperation(){}
    public static CustomerOperation getInstance(){
        return instance;
    }
    public boolean validateEmail(String userEmail){
        if (userEmail == null || userEmail.isBlank()){
            return false;
        }
        return userEmail.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}");
    }
    public boolean validateMobile(String userMobile){
        if (userMobile == null || userMobile.isBlank()){
            return false;
        }
        return userMobile.matches("0[34][0-9]{8}");
    }
    public boolean registerCustomer(String userName, String userPassword, String userEmail, String userMobile){
        UserOperation userOperation = UserOperation.getInstance();

        if (!userOperation.validateUserName(userName)
            || !userOperation.validatePassword(userPassword)
            || !validateEmail(userEmail)
            || !validateMobile(userMobile)) {
        return false;
        }
        customer.put("user_name", userName);
        customer.put("user_password", UserOperation.getInstance().encryptPassword(userPassword));
        customer.put("user_email", userEmail);
        customer.put("user_mobile", userMobile);
        return true;
    }
    public boolean updateProfile(String attributeName, String value,
                             Customer customerObject) {
        if (attributeName == null || value == null || customerObject == null) {
            return false;
        }

        UserOperation userOperation = UserOperation.getInstance();

        switch (attributeName) {
            case "user_name":
                if (!userOperation.validateUserName(value)) {
                    return false;
                }

                if (!value.equals(customerObject.getUserName())
                        && userOperation.validateUserName(value)) {
                    return false;
                }

                customerObject.setUserName(value);
                return true;

            case "user_password":
                if (!userOperation.validatePassword(value)) {
                    return false;
                }

                String encryptedPassword = userOperation.encryptPassword(value);
                customerObject.setUserPassword(encryptedPassword);
                return true;

            case "user_email":
                if (!validateEmail(value)) {
                    return false;
                }

                customerObject.setUserEmail(value);
                return true;

            case "user_mobile":
                if (!validateMobile(value)) {
                return false;
                }

                customerObject.setUserMobile(value);
                return true;

            default:
                return false;
        }
    }
    public boolean deleteCustomer(String customerID){
        if (customerID == null || customerID.isBlank()) {
            return false;
        }
        if (customerID.equals(customer.optString("user_id"))) {
            customer.remove("user_id");
            customer.remove("user_name");
            customer.remove("user_password");
            customer.remove("user_register_time");
            customer.remove("user_role");
            customer.remove("user_email");
            customer.remove("user_mobile");
            return true;
        }
        return false;
    }
    public CustomerListResult getCUstomerList(int pageNumber){
        int pageSize = 10;
        int totalCustomers = customer.length() / 7;
        int totalPages = (int) Math.ceil((double) totalCustomers / pageSize);

        if (pageNumber < 1 || pageNumber > totalPages) {
            return new CustomerListResult(totalPages, List.of());
        }

        int startIndex = (pageNumber - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, totalCustomers);

        List<Customer> customerList = new ArrayList<>();
        for (int i = startIndex; i < endIndex; i++) {
            String userID = customer.optString("user_id_" + i);
            String userName = customer.optString("user_name_" + i);
            String userPassword = customer.optString("user_password_" + i);
            String userRegisterTime = customer.optString("user_register_time_" + i);
            String userRole = customer.optString("user_role_" + i);
            String userEmail = customer.optString("user_email_" + i);
            String userMobile = customer.optString("user_mobile_" + i);

            Customer cust = new Customer(userID, userName, userPassword, userRegisterTime, userRole, userEmail, userMobile);
            customerList.add(cust);
        }
        return new CustomerListResult(totalPages, customerList);
    }
    public void deleteAllCustomers() {
        customer.clear();
    }
}