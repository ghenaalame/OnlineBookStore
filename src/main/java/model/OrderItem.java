package model;

public class OrderItem {
    private int id;
    private int bookId;
    private int quantity;

    public OrderItem(){}

    public OrderItem(int bookId,int quantity){
        this.bookId=bookId;
        this.quantity=quantity;
    }

    //getters ans setters
    public int getId(){
        return  id;
    }
    public void setId(int id){
        this.id=id;
    }

    public int getBookId(){
        return bookId;
    }
    public void setBookId(int bookId){
        this.bookId=bookId;
    }

    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
}
