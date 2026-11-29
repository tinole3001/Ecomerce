import org.json.JSONObject;

class Product {
    protected String proID;
    protected String proModel;
    protected String proCategory;
    protected String proName;
    protected String proCurrentPrice;
    protected String proRawPrice;
    protected String proDiscount;
    protected String proLikesCount;

    public Product(String proID, String proModel, String proCategory, String proName, String proCurrentPrice, String proRawPrice, String proDiscount, String proLikesCount){
        this.proID = proID;
        this.proModel = proModel;
        this.proCategory = proCategory;
        this.proName = proName;
        this.proCurrentPrice = proCurrentPrice;
        this.proRawPrice = proRawPrice;
        this.proLikesCount = proLikesCount;
        this.proDiscount = proDiscount;
    }
    public Product(){
        this("","","","","","","","");
    }

    @Override
    public String toString(){
        JSONObject json = new JSONObject();
        json.put("pro_id",proID);
        json.put("pro_model",proModel);
        json.put("pro_category",proCategory);
        json.put("pro_name",proName);
        json.put("pro_current_price",proCurrentPrice);
        json.put("pro_raw_price",proRawPrice);
        json.put("pro_discount",proDiscount);
        json.put("pro_likes_count",proLikesCount);
        return json.toString();
    }
}