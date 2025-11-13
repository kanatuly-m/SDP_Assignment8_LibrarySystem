public class Book implements LibraryItem{
    private String title;
    private int rentalPrice;

    public Book(String title, int rentalPrice){
        this.title=title;
        this.rentalPrice=rentalPrice;
    }

    public String getTitle(){
        return title;
    }
    
    public int getRentalPrice(){
        return rentalPrice;
    }

    public void accept(LibraryVisitor visitor){
        visitor.visit(this);
    }
}
