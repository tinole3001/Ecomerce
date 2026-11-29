import org.json.JSONObject;

class Order{
    private String orderID;
    private String userID;
    private String proID;
    private String orderTime;

    public Order(String orderID, String userID, String proID, String orderTime){
        this.orderID = orderID;
        this.userID = userID;
        this.proID = proID;
        this.orderTime = orderTime;
    }

    public Order(){
        this("","","","");
    }
    
    @Override
    public String toString(){
        JSONObject json = new JSONObject();
        json.put("order_ID", orderID);
        json.put("user_ID", userID);
        json.put("pro_ID", proID);
        json.put("order_Time", orderTime);

        return json.toString();
    }

}