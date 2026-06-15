package com.example.coffeebruh;

public class coffeemodel {

    private String cust_name;
    private String coff_type;

    public void setCust_name(String cust_name){
        this.cust_name=cust_name;
    }
    public String getCust_name(){
        return cust_name;
    }
    public void setCoff_type(String coff_type){
        this.coff_type=coff_type;
    }
    public String getCoff_type(){
        return coff_type;
    }
    private String id;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
