/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SALESHISTORY;

import java.sql.Date;



/**
 *
 * @author sivap
 */
public class model {

   private int id;
   private Date date;
   private String cus_name;
   private int items;
   private int amount;
   private String phoneno;
   private String pay;

    public model(int id, Date date, String cus_name, int items, int amount, String phoneno, String pay) {
        this.id = id;
        this.date = date;
        this.cus_name = cus_name;
        this.items = items;
        this.amount = amount;
        this.phoneno = phoneno;
        this.pay = pay;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getCus_name() {
        return cus_name;
    }

    public void setCus_name(String cus_name) {
        this.cus_name = cus_name;
    }

    public int getItems() {
        return items;
    }

    public void setItems(int items) {
        this.items = items;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(String phoneno) {
        this.phoneno = phoneno;
    }

    public String getPay() {
        return pay;
    }

    public void setPay(String pay) {
        this.pay = pay;
    }
    
}
