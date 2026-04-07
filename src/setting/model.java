/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package setting;

/**
 *
 * @author sivap
 */
public class model 
{

    public String getShop_name() {
        return shop_name;
    }

    public void setShop_name(String shop_name) {
        this.shop_name = shop_name;
    }

    public String getShop_number() {
        return shop_number;
    }

    public void setShop_number(String shop_number) {
        this.shop_number = shop_number;
    }

    public String getShop_address() {
        return shop_address;
    }

    public void setShop_address(String shop_address) {
        this.shop_address = shop_address;
    }

    public String getShop_gstno() {
        return shop_gstno;
    }

    public void setShop_gstno(String shop_gstno) {
        this.shop_gstno = shop_gstno;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public int getGst_rate() {
        return gst_rate;
    }

    public void setGst_rate(int gst_rate) {
        this.gst_rate = gst_rate;
    }
    private String shop_name;
    private String shop_number;
    private String shop_address;
    private String shop_gstno;
    
    private int discount;
    private int gst_rate;

    public model(int gst_rate,int discount) {
        this.discount = discount;
        this.gst_rate = gst_rate;
    }

    public model(String shop_name, String shop_number, String shop_address, String shop_gstno) {
        this.shop_name = shop_name;
        this.shop_number = shop_number;
        this.shop_address = shop_address;
        this.shop_gstno = shop_gstno;
       
    }
    
}
