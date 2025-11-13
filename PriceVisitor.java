public class PriceVisitor implements LibraryVisitor{
    private int totalCost=0;

    public int getTotalCost(){
        return totalCost;
    }

    public void visit(Book book){
        totalCost = totalCost + book.getRentalPrice();
    }

    public void visit(Magazine magazine){
        totalCost= totalCost + magazine.getRentalPrice();
    }

    public void visit(Newspaper newspaper){
        totalCost=totalCost + newspaper.getRentalPrice();
    }
}
