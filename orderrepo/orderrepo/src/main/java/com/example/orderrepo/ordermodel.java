package com.example.orderrepo;

public class ordermodel {
    private Long id;
    private String item;

    public void setId(Long id){
        this.id=id;
    }
    public Long getId(){
        return id;
    }
    public void setItem(String item){
        this.item=item;
    }
}
