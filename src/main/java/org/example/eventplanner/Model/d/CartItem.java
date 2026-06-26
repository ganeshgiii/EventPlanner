package org.example.eventplanner.Model.d;

public class CartItem {
    private  Item item;
    private int qnty;

    public CartItem(Item item,int qnty){
        this.item=item;
        this.qnty=qnty;
    }

    public Item getItem(){
        return item;
    }
    public int getQnty(){
        return qnty;
    }
    public void setQnty(int qnty){
        this.qnty=qnty;

    }


}