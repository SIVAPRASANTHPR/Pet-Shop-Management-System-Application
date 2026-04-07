/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package billingscreen;

/**
 *
 * @author sivap
 */
public class model 
{
    public model(String name) {
        this.name = name;
    }
   
   public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    private int id;
    private String name;
    private String scat_name;
    private int quantity;
    private String cerificate;
    private String details;
    private Double price;
    private String stock;

    public int getGst() {
        return gst;
    }

    public void setGst(int gst) {
        this.gst = gst;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }
   
    private int gst;
    private int discount;

    public model(int gst, int discount) {
        this.gst = gst;
        this.discount = discount;
    }
    


    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public model(int id, String name, String scat_name, int quantity, String cerificate, String details, Double price,String stock) {
        this.id = id;
        this.name = name;
        this.scat_name = scat_name;
        this.quantity = quantity;
        this.cerificate = cerificate;
        this.details = details;
        this.price = price;
        this.stock=stock;
    }

    public model(String name, String scat_name, int quantity, String cerificate, String details, Double price, String stock) {
        this.name = name;
        this.scat_name = scat_name;
        this.quantity = quantity;
        this.cerificate = cerificate;
        this.details = details;
        this.price = price;
        this.stock=stock;
    }

    public String getScat_name() {
        return scat_name;
    }

    public void setScat_name(String scat_name) {
        this.scat_name = scat_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCerificate() {
        return cerificate;
    }

    public void setCerificate(String cerificate) {
        this.cerificate = cerificate;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    

   

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name;   // ComboBox-ல show ஆக வேண்டிய value
    }

    public int getItems() {
        return items;
    }

    public void setItems(int items) {
        this.items = items;
    }
    
    private int items;
    
}

    

