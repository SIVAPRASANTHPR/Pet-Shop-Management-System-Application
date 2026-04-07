/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inventory;

/**
 *
 * @author sivap
 */
public class model {
    
   
    private int id;
    private String name;
    private String scat_name;
    private int quantity;
    private String cerificate;

    public model(int id,int quantity, String Stock) {
        this.id=id;
        this.quantity = quantity;
        this.Stock = Stock;
    }
    private String details;
    private Double price;
    private String Stock;

    public model(int id, String name, String scat_name, int quantity, String cerificate, String details, Double price, String Stock) {
        this.id = id;
        this.name = name;
        this.scat_name = scat_name;
        this.quantity = quantity;
        this.cerificate = cerificate;
        this.details = details;
        this.price = price;
        this.Stock = Stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getStock() {
        return Stock;
    }

    public void setStock(String Stock) {
        this.Stock = Stock;
    }
}
