package Project;

class Book implements Borrowable{
    private int id;
    private String title;
    private int quantity;
    private String author;

    Book(int id, String title,  String author, int quantity){
        this.id=id;
        this.title=title;
        this.quantity=quantity;
        this.author=author;
    }

    void display(){
        System.out.println("Id: "+id+"  |   Title: "+title+"    |   Author: "+author+"  |   Quantity: "+quantity);
    }

    int getId(){    return id;  }
    String getTitle(){  return title;   }
    String getAuthor(){ return author;}
    int getQuantity(){    return quantity;    }
    

    @Override
    public void issueBook(){
        if(quantity>0)  quantity--;
    }
    @Override
    public void returnBook(){
        quantity++;
    }
}