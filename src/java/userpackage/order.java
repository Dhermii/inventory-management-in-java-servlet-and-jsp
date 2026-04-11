/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package userpackage;

/**
 *
 * @author herme
 */
public class order {
     private String orderid;
    private String customer;
    private String date;
    private int total;
    private int cid;
    private int id;
    private String cname;
    
     public int getid(){
    return id;
    }
    public void setid(int id){
    this.id=id;
    }
    
    public String getorderid(){
    return orderid;
    }
    public void setorderid(String orderid){
    this.orderid=orderid;
    }
    
    
     public String getcustomer(){
    return customer;
    }
    public void setcustomer(String customer){
    this.customer=customer;
    }
    
     public String getdate(){
    return date;
    }
    public void setdate(String date){
    this.date=date;
    }
    
     
     public int gettotal(){
    return total;
    }
    public void settotal(int total){
    this.total=total;
    }
    
     public int getcid(){
    return cid;
    }
    public void setcid(int cid){
    this.cid=cid;
    }
    public String getcname(){
    return cname;
    }
    public void setcname(String cname){
    this.cname=cname;
    }
}
