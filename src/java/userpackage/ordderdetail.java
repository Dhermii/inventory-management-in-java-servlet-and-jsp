/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package userpackage;

/**
 *
 * @author herme
 */
public class ordderdetail {
    private int id;
    private int orderid;
    private int productid;
    private String productn;
    private int quantity;
    private int price;
    private int subtotal;
    public int getid(){
    return id;
    }
    public void setid(int id){
    this.id=id;
    }
    
     public int getorderid(){
    return orderid;
    }
    public void setorderid(int orderid){
    this.orderid=orderid;
    }
    
     public int getproductid(){
    return productid;
    }
    public void setproductid(int productid){
    this.productid=productid;
    }
    
     public String  getproductn(){
    return productn;
    }
    public void setproductn(String  productn){
    this.productn=productn;
    }
    
     public int getquantity(){
    return quantity;
    }
    public void setquantity(int quantity){
    this.quantity=quantity;
    }
    
     public int getprice(){
    return price;
    }
    public void setprice(int price){
    this.price=price;
    }
     public int getsubtotal(){
    return subtotal;
    }
    public void setsubtotal(int subtotal){
    this.subtotal=subtotal;
    }
}
