public class Newspaper implements LibraryItem{
    private String title;
    private int rentalPrice;

    public Newspaper(String title, int rentalPrice){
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
