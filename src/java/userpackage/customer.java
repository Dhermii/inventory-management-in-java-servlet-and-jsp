/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package userpackage;

/**
 *
 * @author herme
 */
public class customer {
   private int id;
   private String name;
   private String mobile;
   private String email;
   
   public int getid(){
   return id;
   }
   public void setid(int id){
   this.id=id;
   }
   
   
   public String getname(){
   return name;
   }
   public void setname(String name){
       this.name=name;
   }
   public String getmobile(){
   return mobile;
   }
   public void setmobile(String mobile){
       this.mobile=mobile;
   }
   
   public String getemail(){
   return email;
   }
   public void setemail(String email){
       this.email=email;
   }
}
